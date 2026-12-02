package com.yunus.libraryinventoryapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Mevcut bir kitabın stok adedini kısmi güncelleme ({@code PATCH}) isteğiyle değiştirmek için
 * kullanılan değişmez (immutable) veri transfer nesnesidir (DTO).
 * <p>
 * Gönderilen stok miktarının boş olmamasını ve negatif değer almamasını Jakarta Bean Validation
 * kısıtlamaları ({@link NotNull}, {@link Min}) ile garanti altına alır.
 * </p>
 *
 * @param stockQuantity atanacak yeni stok adedi; {@code null} olamaz ({@link NotNull}) ve en az {@code 0} olmalıdır ({@link Min})
 * @author Yunus SAYGINLI
 * @since 1.0
 */
public record StockUpdateRequest(

    @NotNull(message="Stok kısmı boş bırakılamaz!")
    @Min(value=0, message="Stok adedi sıfırdan küçük olamaz!")
    Integer stockQuantity

) {

}
