package com.example.SpringSecurity.repository;

import com.example.SpringSecurity.entity.Bookshelf;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookshelfRepository extends JpaRepository<Bookshelf, Long> {
}
