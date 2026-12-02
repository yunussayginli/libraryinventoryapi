package com.yunus.libraryinventoryapi.dto;

/**
 * Kitap bilgilerini ilişkili yazar özetiyle birlikte API yanıtı olarak döndüren değişmez (immutable)
 * veri transfer nesnesidir (DTO).
 * <p>
 * {@code Book} varlığı üzerindeki tembel yüklenen (lazy) yazar ilişkisinin güvenli şekilde
 * düzleştirilmiş (flattened) bir projeksiyonunu sunar; böylece JSON serileştirme sırasında
 * döngüsel bağımlılık veya tembel yükleme sorunları yaşanmadan hem kitap hem de yazar özet
 * bilgileri tek yanıtta iletilir.
 * </p>
 *
 * @param id            kitabın benzersiz kimliği (ID)
 * @param title         kitabın başlığı
 * @param isbn          kitabın benzersiz ISBN numarası
 * @param stockQuantity kitabın envanterdeki mevcut stok adedi
 * @param authorId      kitabın yazarının benzersiz kimliği (ID)
 * @param authorName    kitabın yazarının adı
 * @author Yunus SAYGINLI
 * @since 1.0
 */
public record BookResponse(
                Long id,
                String title,
                String isbn,
                Integer stockQuantity,
                Long authorId,
                String authorName

) {

}
