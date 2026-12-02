package com.yunus.libraryinventoryapi.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Yeni bir kitap oluşturma isteğinde istemciden alınan değişmez (immutable) veri transfer nesnesidir (DTO).
 * <p>
 * İstek gövdesindeki alanların Jakarta Bean Validation anotasyonları ({@link NotBlank},
 * {@link NotNull}, {@link Min}) aracılığıyla denetleyici seviyesinde doğrulanmasını sağlar.
 * Doğrulama hataları merkezi istisna yöneticisi tarafından alan bazlı olarak istemciye bildirilir.
 * </p>
 *
 * @param title         kitabın adı; boş veya yalnızca boşluk karakterlerinden oluşamaz ({@link NotBlank})
 * @param isbn          kitabın benzersiz ISBN numarası; boş bırakılamaz ({@link NotBlank})
 * @param stockQuantity kitabın başlangıç stok adedi; {@code null} olamaz ({@link NotNull}) ve en az {@code 0} olmalıdır ({@link Min})
 * @param authorId      kitabın ilişkilendirileceği mevcut yazarın kimliği; {@code null} olamaz ({@link NotNull})
 * @author Yunus SAYGINLI
 * @since 1.0
 */
public record BookRequest(
        @NotBlank(message = "Kitap adı boş bırakılamaz!") String title,
        @NotBlank(message = "ISBN numarası boş bırakılamaz!") String isbn,
        @NotNull(message = "Stok adedi belirtilmelidir!") @Min(value = 0, message = "Stok adedi 0'dan az olamaz!") Integer stockQuantity,
        @NotNull(message = "Yazar ID boş bırakılamaz!") Long authorId

) {

}
