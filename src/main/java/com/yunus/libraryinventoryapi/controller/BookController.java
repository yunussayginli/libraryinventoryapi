package com.yunus.libraryinventoryapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yunus.libraryinventoryapi.dto.BookRequest;
import com.yunus.libraryinventoryapi.dto.BookResponse;
import com.yunus.libraryinventoryapi.dto.StockUpdateRequest;
import com.yunus.libraryinventoryapi.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest request) {
        BookResponse createdBook = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }

    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(bookService.getBooksByAuthorId(authorId));
    }

    @PatchMapping("/{bookId}/stock")
    public ResponseEntity<BookResponse> updateStock(
        @PathVariable Long bookId,
        @Valid @RequestBody StockUpdateRequest request
    ){
        
        return ResponseEntity.ok(bookService.updateBookStock(bookId, request));
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId){

        bookService.deleteBook(bookId);
        return ResponseEntity.noContent().build();

    }

}
