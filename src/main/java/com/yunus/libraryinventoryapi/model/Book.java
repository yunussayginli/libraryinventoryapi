package com.yunus.libraryinventoryapi.model;

import jakarta.persistence.*;

/**
 * Veritabanındaki {@code books} tablosuna karşılık gelen kitap JPA varlık (entity) sınıfıdır.
 * <p>
 * Envanterde tutulan her kitabın temel bilgilerini ve yazar ilişkisini modeller:
 * </p>
 * <ul>
 *   <li>{@code id}: Veritabanı tarafından otomatik üretilen benzersiz birincil anahtar.</li>
 *   <li>{@code title}: Kitabın boş bırakılamayan başlığı.</li>
 *   <li>{@code isbn}: Sistem genelinde tekil (unique) ve zorunlu ISBN numarası.</li>
 *   <li>{@code stockQuantity}: Kitabın envanterdeki mevcut stok adedi.</li>
 *   <li>{@code author}: {@link Author} varlığı ile kurulan çoktan-bire ({@link ManyToOne}) ilişki;
 *       performans amacıyla {@link FetchType#LAZY} yükleme stratejisi ve {@code author_id}
 *       yabancı anahtarı ile yönetilir.</li>
 * </ul>
 * <p>
 * Dış dünya ile veri transferi katman izolasyonunu sağlamak adına DTO nesneleri üzerinden yapılır.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see Author
 */
@Entity
@Table(name = "books")
public class Book {

    /**
     * Kitabın veritabanı tarafından otomatik üretilen benzersiz kimliği.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Kitabın adı/başlığı. Boş ({@code null}) olamaz.
     */
    @Column(nullable = false)
    private String title;

    /**
     * Kitabın uluslararası standart kitap numarası (ISBN). Boş olamaz ve benzersizdir.
     */
    @Column(nullable = false, unique = true)
    private String isbn;

    /**
     * Kitabın envanterdeki mevcut stok adedi. Boş ({@code null}) olamaz.
     */
    @Column(nullable = false)
    private Integer stockQuantity;

    /**
     * Kitabın ait olduğu yazar varlığı. {@code author_id} yabancı anahtarı ile bağlanır.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    /**
     * JPA tarafından varlık örneklemesi için kullanılan parametresiz korunan yapıcı metot.
     */
    protected Book() {
    }

    /**
     * Belirtilen başlık, ISBN, stok adedi ve yazar ile yeni bir {@link Book} nesnesi oluşturur.
     *
     * @param title         kitap başlığı
     * @param isbn          benzersiz ISBN numarası
     * @param stockQuantity başlangıç stok adedi
     * @param author        kitabın yazarı
     */
    public Book(String title, String isbn, Integer stockQuantity, Author author) {
        this.title = title;
        this.isbn = isbn;
        this.stockQuantity = stockQuantity;
        this.author = author;
    }

    // ------------------------------- GETTER -------------------------------

    /**
     * Kitabın benzersiz kimliğini döndürür.
     *
     * @return kitap kimliği (ID)
     */
    public Long getId() {
        return id;
    }

    /**
     * Kitabın başlığını döndürür.
     *
     * @return kitap başlığı
     */
    public String getTitle() {
        return title;
    }

    /**
     * Kitabın ISBN numarasını döndürür.
     *
     * @return ISBN numarası
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Kitabın mevcut stok adedini döndürür.
     *
     * @return stok adedi
     */
    public Integer getStockQuantity() {
        return stockQuantity;
    }

    /**
     * Kitabın yazar varlığını döndürür.
     *
     * @return kitabın {@link Author} nesnesi
     */
    public Author getAuthor() {
        return author;
    }

    // ------------------------------- SETTER -------------------------------

    /**
     * Kitabın başlığını günceller.
     *
     * @param title atanacak kitap başlığı
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Kitabın ISBN numarasını günceller.
     *
     * @param isbn atanacak ISBN numarası
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    /**
     * Kitabın stok adedini günceller.
     *
     * @param stockQuantity atanacak yeni stok adedi
     */
    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    /**
     * Kitabın yazarını günceller.
     *
     * @param author atanacak {@link Author} nesnesi
     */
    public void setAuthor(Author author) {
        this.author = author;
    }
}
