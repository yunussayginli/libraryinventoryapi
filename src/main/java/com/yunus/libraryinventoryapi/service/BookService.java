package com.yunus.libraryinventoryapi.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yunus.libraryinventoryapi.dto.BookRequest;
import com.yunus.libraryinventoryapi.dto.BookResponse;
import com.yunus.libraryinventoryapi.dto.StockUpdateRequest;
import com.yunus.libraryinventoryapi.exception.ResourceNotFoundException;
import com.yunus.libraryinventoryapi.model.Author;
import com.yunus.libraryinventoryapi.model.Book;
import com.yunus.libraryinventoryapi.repository.AuthorRepository;
import com.yunus.libraryinventoryapi.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Transactional
    public BookResponse createBook(BookRequest bookRequest) {
        if (bookRepository.existsByIsbn(bookRequest.isbn().trim())) {
            throw new IllegalArgumentException("Bu ISBN numarasi zaten kayitli: " + bookRequest.isbn().trim());
        }

        Author author = authorRepository.findById(bookRequest.authorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Belirtilen Yazar ID değerine ait yazar bulunamadı! Hatalı ID:" + bookRequest.authorId()));

        Book book = new Book(
                bookRequest.title().trim(),
                bookRequest.isbn().trim(),
                bookRequest.stockQuantity(),
                author);

        Book savedBook = bookRepository.save(book);

        return mapToResponse(savedBook);
    }

    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks() {

        return bookRepository.findAll().stream()
                .map(this::mapToResponse).toList();

    }

    @Transactional(readOnly = true)
    public List<BookResponse> getBooksByAuthorId(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Belirtilen ID değerinde bir yazar bulunamadı! ID: " + id);
        }

        return bookRepository.findByAuthorId(id).stream()
                .map(this::mapToResponse).toList();

    }

    private BookResponse mapToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getStockQuantity(),
                book.getAuthor().getId(),
                book.getAuthor().getName());
    }

    public BookResponse updateBookStock(Long bookId, StockUpdateRequest request){
        
        Book book = bookRepository.findById(bookId).orElseThrow(
            () -> new ResourceNotFoundException("Belirtilen ID değerine ait kitap bulunamadı! Girilen ID:" + bookId)
        );
        
        book.setStockQuantity(request.stockQuantity());
        return mapToResponse(book);
    }

    public void deleteBook(Long bookId){

        if(bookId == null){
            throw new IllegalArgumentException("Kitap ID alanı boş bırakılamaz!");
        }
        if(!bookRepository.existsById(bookId)){
            throw new ResourceNotFoundException("Girilen ID değerinde kitap bulunamadı! Girilen ID: " + bookId);
        }

        bookRepository.deleteById(bookId);

    }

}
