package onlinebookshop.service;

import onlinebookshop.model.*;
import onlinebookshop.repository.*;
import onlinebookshop.dto.OrderRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private BookService bookService;
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
    
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserUserId(userId);
    }
    
    @Transactional
    public Order createOrder(OrderRequest orderRequest) {
        User user = userRepository.findById(orderRequest.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Order order = new Order();
        order.setUser(user);
        order.setStatus("Pending");
        
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        
        for (var itemRequest : orderRequest.getItems()) {
            Book book = bookRepository.findById(itemRequest.getBookId())
                .orElseThrow(() -> new RuntimeException("Book not found"));
            
            if (book.getStockQuantity() < itemRequest.getQuantity()) {
                throw new RuntimeException("Insufficient stock for book: " + book.getTitle());
            }
            
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(book);
            orderItem.setQuantity(itemRequest.getQuantity());
            
            BigDecimal subtotal = book.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            orderItem.setSubtotal(subtotal);
            
            orderItems.add(orderItem);
            totalAmount = totalAmount.add(subtotal);
            
            // Update stock
            bookService.updateStock(book.getBookId(), itemRequest.getQuantity());
        }
        
        order.setTotalAmount(totalAmount);
        order.setOrderItems(orderItems);
        order.setStatus("Completed");
        
        Order savedOrder = orderRepository.save(order);
        
        // Save order items
        for (OrderItem orderItem : orderItems) {
            orderItem.setOrder(savedOrder);
            orderItemRepository.save(orderItem);
        }
        
        return savedOrder;
    }
    
    // Constructor for dependency injection
    public OrderService(OrderRepository orderRepository, UserRepository userRepository, 
                       BookRepository bookRepository, OrderItemRepository orderItemRepository,
                       BookService bookService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.orderItemRepository = orderItemRepository;
        this.bookService = bookService;
    }
    
    // Default constructor
    public OrderService() {}
}