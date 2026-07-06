package onlinebookshop.controller;

import onlinebookshop.dto.OrderRequest;
import onlinebookshop.model.Order;
import onlinebookshop.service.OrderService;
import onlinebookshop.service.BookService;
import onlinebookshop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private BookService bookService;
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String getAllOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "orders/list";
    }
    
    @GetMapping("/create")
    public String showCreateOrderForm(Model model) {
        model.addAttribute("orderRequest", new OrderRequest());
        model.addAttribute("books", bookService.getAllBooks());
        model.addAttribute("users", userService.getAllUsers());
        return "orders/create";
    }
    
    @PostMapping("/create")
    public String createOrder(@ModelAttribute OrderRequest orderRequest) {
        try {
            orderService.createOrder(orderRequest);
            return "redirect:/orders";
        } catch (Exception e) {
            return "redirect:/orders/create?error=" + e.getMessage();
        }
    }
    
    @GetMapping("/user/{userId}")
    public String getOrdersByUser(@PathVariable Long userId, Model model) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        model.addAttribute("orders", orders);
        return "orders/list";
    }
    
    @GetMapping("/{id}")
    public String getOrderDetails(@PathVariable Long id, Model model) {
        var order = orderService.getOrderById(id);
        if (order.isPresent()) {
            model.addAttribute("order", order.get());
            return "orders/details";
        }
        return "redirect:/orders";
    }
    
    // Constructor for dependency injection
    public OrderController(OrderService orderService, BookService bookService, UserService userService) {
        this.orderService = orderService;
        this.bookService = bookService;
        this.userService = userService;
    }
    
    // Default constructor
    public OrderController() {}
}