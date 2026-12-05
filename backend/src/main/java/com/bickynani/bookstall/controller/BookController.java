package com.bickynani.bookstall.controller;
import com.bickynani.bookstall.entity.Book;
import com.bickynani.bookstall.repository.BookRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/books")
public class BookController {
 private final BookRepository books; public BookController(BookRepository b){books=b;}
 @GetMapping public List<Book> all(){return books.findAll();}
}
