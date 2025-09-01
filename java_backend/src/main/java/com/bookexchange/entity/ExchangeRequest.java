package com.bookexchange.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exchange_requests")
public class ExchangeRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "requester_id", nullable = false)
    @JsonIgnoreProperties({"password", "books"})
    private User requester;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id", nullable = false)
    @JsonIgnoreProperties({"password", "books"})
    private User owner;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "requested_book_id", nullable = false)
    @JsonIgnoreProperties({"seller"})
    private Book requestedBook;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "offered_book_id", nullable = false)
    @JsonIgnoreProperties({"seller"})
    private Book offeredBook;
    
    @Column(columnDefinition = "TEXT")
    private String message;
    
    @Enumerated(EnumType.STRING)
    private ExchangeStatus status = ExchangeStatus.PENDING;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    public enum ExchangeStatus {
        PENDING, ACCEPTED, DECLINED, CANCELLED
    }
    
    // Constructors
    public ExchangeRequest() {}
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getRequester() { return requester; }
    public void setRequester(User requester) { this.requester = requester; }
    
    public User getOwner() { return owner; }
    public void setOwner(User owner) { this.owner = owner; }
    
    public Book getRequestedBook() { return requestedBook; }
    public void setRequestedBook(Book requestedBook) { this.requestedBook = requestedBook; }
    
    public Book getOfferedBook() { return offeredBook; }
    public void setOfferedBook(Book offeredBook) { this.offeredBook = offeredBook; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public ExchangeStatus getStatus() { return status; }
    public void setStatus(ExchangeStatus status) { this.status = status; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}