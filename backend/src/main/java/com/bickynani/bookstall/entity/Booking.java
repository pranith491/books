package com.bickynani.bookstall.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User user;
 @ManyToOne(optional=false) private Book book;
 private Integer quantity;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal totalPrice;
 private LocalDateTime bookedAt;
 @PrePersist public void onCreate(){bookedAt=LocalDateTime.now();}
 public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;}
 public Book getBook(){return book;} public void setBook(Book v){book=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
 public BigDecimal getTotalPrice(){return totalPrice;} public void setTotalPrice(BigDecimal v){totalPrice=v;}
 public LocalDateTime getBookedAt(){return bookedAt;}
}
