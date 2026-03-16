package com.example.SpringSecurity.controller;

import com.example.SpringSecurity.dto.BookDTO;
import com.example.SpringSecurity.entity.Book;
import com.example.SpringSecurity.entity.Bookshelf;
import com.example.SpringSecurity.repository.BookRepository;
import com.example.SpringSecurity.repository.BookshelfRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookRepository bookRepository;
    private final BookshelfRepository shelfRepository;

    public BookController(BookRepository bookRepository, BookshelfRepository shelfRepository) {
        this.bookRepository = bookRepository;
        this.shelfRepository = shelfRepository;
    }

    @GetMapping
    public String basicdisplay() {
        return "Books API is running!";
    }

    @PostMapping("/create")
    public Book create(@RequestBody BookDTO dto) {
        Bookshelf shelf = shelfRepository.findById(dto.getBookshelfId()).orElseThrow();
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setBookshelf(shelf);
        return bookRepository.save(book);
    }

    @GetMapping("/all")
    public List<Book> getAll() {
        return bookRepository.findAll();
    }
}
