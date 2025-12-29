package com.example.bookmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.repository.BookRepository;

@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // ===============================
    // ADD BOOK (FORM DATA)
    // ===============================
    @PostMapping
    public Book addBook(
            @RequestParam String title,
            @RequestParam String author) {

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);

        return bookRepository.save(book);
    }

    // ===============================
    // GET ALL BOOKS
    // ===============================
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // ===============================
    // UPDATE BOOK
    // ===============================
    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String author) {

        Book book = bookRepository.findById(id).orElseThrow();
        book.setTitle(title);
        book.setAuthor(author);

        return bookRepository.save(book);
    }

    // ===============================
    // DELETE BOOK
    // ===============================
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "Book deleted successfully";
    }
}
