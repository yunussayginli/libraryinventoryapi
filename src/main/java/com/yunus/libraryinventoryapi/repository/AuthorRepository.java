package com.yunus.libraryinventoryapi.repository;

import com.yunus.libraryinventoryapi.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * {@link Author} varlığı için veritabanı erişim ve kalıcılık (persistence) işlemlerini yöneten
 * Spring Data JPA depo (repository) arayüzüdür.
 * <p>
 * {@link JpaRepository} arayüzünden kalıtım alarak temel CRUD, sayfalama ve sıralama
 * işlemlerini hazır olarak sunar; ek olarak yazar adına göre büyük/küçük harf duyarsız
 * varlık kontrolü için türetilmiş sorgu metodu içerir.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see Author
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Verilen yazar adının büyük/küçük harf duyarsız olarak veritabanında kayıtlı olup olmadığını kontrol eder.
     *
     * @param name kontrol edilecek yazar adı
     * @return eşleşen bir yazar kaydı varsa {@code true}, aksi halde {@code false}
     */
    boolean existsByNameIgnoreCase(String name);
}
