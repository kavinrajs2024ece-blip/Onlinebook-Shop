package onlinebookshop.service;

import onlinebookshop.model.Book;
import onlinebookshop.repository.BookRepository;
import onlinebookshop.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ReportService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private OrderRepository orderRepository;
    
    public List<Book> getLowStockBooks() {
        return bookRepository.findLowStockBooks(10);
    }
    
    public BigDecimal getTotalSales() {
        BigDecimal total = orderRepository.getTotalSales();
        return total != null ? total : BigDecimal.ZERO;
    }
    
    // Constructor for dependency injection
    public ReportService(BookRepository bookRepository, OrderRepository orderRepository) {
        this.bookRepository = bookRepository;
        this.orderRepository = orderRepository;
    }
    
    // Default constructor
    public ReportService() {}
}