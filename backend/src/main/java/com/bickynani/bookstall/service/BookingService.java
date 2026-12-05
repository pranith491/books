package com.bickynani.bookstall.service;
import com.bickynani.bookstall.dto.BookingRequest;
import com.bickynani.bookstall.entity.*;
import com.bickynani.bookstall.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
import java.util.stream.Collectors;
@Service
public class BookingService {
 private final BookingRepository bookings; private final UserRepository users; private final BookRepository books;
 public BookingService(BookingRepository b,UserRepository u,BookRepository r){bookings=b;users=u;books=r;}
 public Map<String,Object> create(BookingRequest r){
  User user=users.findById(r.getUserId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found"));
  Book book=books.findById(r.getBookId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Book not found"));
  Booking b=new Booking();b.setUser(user);b.setBook(book);b.setQuantity(r.getQuantity());b.setTotalPrice(book.getPrice().multiply(java.math.BigDecimal.valueOf(r.getQuantity())));
  return view(bookings.save(b));
 }
 public List<Map<String,Object>> byUser(Long userId){
  if(!users.existsById(userId)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User not found");
  return bookings.findByUserIdOrderByBookedAtDesc(userId).stream().map(this::view).collect(Collectors.toList());
 }
 private Map<String,Object> view(Booking b){return Map.of("id",b.getId(),"bookTitle",b.getBook().getTitle(),"quantity",b.getQuantity(),"totalPrice",b.getTotalPrice(),"bookedAt",b.getBookedAt());}
}
