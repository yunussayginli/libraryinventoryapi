package com.yunus.libraryinventoryapi.dto;

/**
 * Yazar bilgilerini API yanıtı olarak istemciye döndüren değişmez (immutable) veri transfer nesnesidir (DTO).
 * <p>
 * Veritabanı varlık katmanını ({@code Author}) doğrudan dış dünyaya açmadan yalnızca
 * istemcinin ihtiyaç duyduğu yazar kimliği, adı ve ülke bilgilerini JSON formatında taşır.
 * </p>
 *
 * @param id      yazarın veritabanındaki benzersiz kimliği (ID)
 * @param name    yazarın adı
 * @param country yazarın ülkesi (belirtilmemişse {@code "BELİRTİLMEMİŞ"})
 * @author Yunus SAYGINLI
 * @since 1.0
 */
public record AuthorResponse(
        Long id,
        String name,
        String country) {

}
