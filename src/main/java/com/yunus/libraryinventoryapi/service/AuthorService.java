package com.yunus.libraryinventoryapi.service;

import com.yunus.libraryinventoryapi.model.Author;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yunus.libraryinventoryapi.dto.AuthorRequest;
import com.yunus.libraryinventoryapi.dto.AuthorResponse;
import com.yunus.libraryinventoryapi.repository.AuthorRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Transactional
    public AuthorResponse createAuthor(AuthorRequest request) {
        String name = request.name().trim();
        String country = (request.country() != null && !request.country().isBlank()) ? request.country().trim()
                : "BELİRTİLMEMİŞ";

        Author author = authorRepository.save(new Author(name, country));
        return new AuthorResponse(author.getId(), author.getName(), author.getCountry());
    }

    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(this::mapToResponse).toList();
    }

    private AuthorResponse mapToResponse(Author author) {
        return new AuthorResponse(
                author.getId(),
                author.getName(),
                author.getCountry());
    }

}
