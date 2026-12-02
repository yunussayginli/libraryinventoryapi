package com.yunus.libraryinventoryapi.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthorRequest(
        @NotBlank(message = "Yazar Adı boş bırakılamaz!") String name,
        String country) {

}
