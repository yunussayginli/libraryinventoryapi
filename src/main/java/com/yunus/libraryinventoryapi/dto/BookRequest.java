package com.yunus.libraryinventoryapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank(message = "Kitap adı boş bırakılamaz!") String title,
        @NotBlank(message = "ISBN numarası boş bırakılamaz!") String isbn,
        @NotNull(message = "Stok adedi belirtilmelidir!") @Min(value = 0, message = "Stok adedi 0'dan az olamaz!") Integer stockQuantity,
        @NotNull(message = "Yazar ID boş bırakılamaz!") Long authorId

) {

}
