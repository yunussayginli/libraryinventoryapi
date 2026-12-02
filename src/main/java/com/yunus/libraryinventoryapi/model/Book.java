package com.yunus.libraryinventoryapi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, unique = true)
    private String isbn;

    @Column(nullable = false)
    private Integer stockQuantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    protected Book() {
    }

    public Book(String title, String isbn, Integer stockQuantity, Author author) {
        this.title = title;
        this.isbn = isbn;
        this.stockQuantity = stockQuantity;
        this.author = author;
    }

    // ------------------------------- GETTER -------------------------------
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public Author getAuthor() {
        return author;
    }

    // ------------------------------- SETTER -------------------------------

    public void setTitle(String title) {
        this.title = title;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
