package com.bickynani.bookstall.repository;
import com.bickynani.bookstall.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookRepository extends JpaRepository<Book,Long>{}
