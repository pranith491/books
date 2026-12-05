package com.bickynani.bookstall.controller;
import com.bickynani.bookstall.dto.BookingRequest;
import com.bickynani.bookstall.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service; public BookingController(BookingService s){service=s;}
 @PostMapping public Map<String,Object> create(@Valid @RequestBody BookingRequest r){return service.create(r);}
 @GetMapping("/user/{userId}") public List<Map<String,Object>> byUser(@PathVariable Long userId){return service.byUser(userId);}
}
