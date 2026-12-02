package com.yunus.libraryinventoryapi.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Yeni bir yazar oluşturma isteğinde istemciden alınan değişmez (immutable) veri transfer nesnesidir (DTO).
 * <p>
 * Java 21 {@code record} yapısı kullanılarak tanımlanmıştır ve gelen JSON gövdesinin
 * Jakarta Bean Validation kurallarıyla doğrulanmasını sağlar. Yazar adı zorunludur;
 * ülke alanı boş veya {@code null} gönderildiğinde servis katmanı tarafından varsayılan
 * değer olarak {@code "BELİRTİLMEMİŞ"} atanır.
 * </p>
 *
 * @param name    yazarın adı; boş veya yalnızca boşluk karakterlerinden oluşamaz ({@link NotBlank})
 * @param country yazarın ülkesi; isteğe bağlıdır, belirtilmezse servis katmanında varsayılan değer kullanılır
 * @author Yunus SAYGINLI
 * @since 1.0
 */
public record AuthorRequest(
        @NotBlank(message = "Yazar Adı boş bırakılamaz!") String name,
        String country) {

}
