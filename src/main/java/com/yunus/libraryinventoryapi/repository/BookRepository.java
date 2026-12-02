package com.yunus.libraryinventoryapi.repository;

import com.yunus.libraryinventoryapi.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * {@link Book} varlığı için veritabanı erişim ve kalıcılık (persistence) işlemlerini yöneten
 * Spring Data JPA depo (repository) arayüzüdür.
 * <p>
 * {@link JpaRepository} arayüzünün sağladığı standart CRUD operasyonlarına ek olarak;
 * ISBN tekilliğinin doğrulanması ve belirli bir yazara ait kitapların filtrelenmesi için
 * Spring Data JPA türetilmiş sorgu (derived query) metotlarını tanımlar.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see Book
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Belirtilen ISBN numarasına sahip bir kitabın sistemde kayıtlı olup olmadığını kontrol eder.
     *
     * @param isbn kontrol edilecek ISBN numarası
     * @return ISBN kayıtlıysa {@code true}, aksi halde {@code false}
     */
    boolean existsByIsbn(String isbn);

    /**
     * Belirtilen yazar kimliğine ait tüm kitapları listeler.
     *
     * @param authorId kitapları sorgulanacak yazarın kimliği (ID)
     * @return ilgili yazara ait {@link Book} varlıklarının listesi
     */
    List<Book> findByAuthorId(Long authorId);
}
