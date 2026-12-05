package com.bickynani.bookstall.dto;
import jakarta.validation.constraints.*;
public class BookingRequest {
 @NotNull private Long userId; @NotNull private Long bookId;
 @NotNull @Min(1) @Max(10) private Integer quantity;
 public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
 public Long getBookId(){return bookId;} public void setBookId(Long v){bookId=v;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
}
