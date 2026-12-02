package com.yunus.libraryinventoryapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record StockUpdateRequest(

    @NotNull(message="Stok kısmı boş bırakılamaz!")
    @Min(value=0, message="Stok adedi sıfırdan küçük olamaz!")
    Integer stockQuantity

) {

}
