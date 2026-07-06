package onlinebookshop.repository;

import onlinebookshop.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleContainingIgnoreCase(String title);
    List<Book> findByAuthorContainingIgnoreCase(String author);
    List<Book> findByGenreContainingIgnoreCase(String genre);
    
    @Query("SELECT b FROM Book b WHERE b.stockQuantity < :threshold")
    List<Book> findLowStockBooks(int threshold);
}