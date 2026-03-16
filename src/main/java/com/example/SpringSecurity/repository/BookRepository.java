package com.example.SpringSecurity.repository;

import com.example.SpringSecurity.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
