package onlinebookshop.repository;

import onlinebookshop.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserUserId(Long userId);
    
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.status = 'Completed'")
    BigDecimal getTotalSales();
}