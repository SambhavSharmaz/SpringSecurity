package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.entity.Bookshelf;
import com.example.SpringSecurity.repository.BookshelfRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookshelves")
public class BookshelfController {

    private final BookshelfRepository repository;

    public BookshelfController(BookshelfRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Bookshelf create(@RequestBody Bookshelf shelf) {
        return repository.save(shelf);
    }

    @GetMapping
    public List<Bookshelf> getAll() {
        return repository.findAll();
    }
}
