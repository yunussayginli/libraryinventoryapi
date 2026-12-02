package com.yunus.libraryinventoryapi.dto;

public record BookResponse(
                Long id,
                String title,
                String isbn,
                Integer stockQuantity,
                Long authorId,
                String authorName

) {

}
