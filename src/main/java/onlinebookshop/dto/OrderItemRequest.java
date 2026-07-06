package onlinebookshop.dto;

public class OrderItemRequest {
    private Long bookId;
    private Integer quantity;
    
    // Constructors
    public OrderItemRequest() {}
    
    public OrderItemRequest(Long bookId, Integer quantity) {
        this.bookId = bookId;
        this.quantity = quantity;
    }
    
    // Getters and Setters
    public Long getBookId() {
        return bookId;
    }
    
    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}