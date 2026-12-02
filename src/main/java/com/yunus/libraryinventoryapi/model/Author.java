package com.yunus.libraryinventoryapi.model;

import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;

/**
 * Veritabanındaki {@code authors} tablosuna karşılık gelen yazar JPA varlık (entity) sınıfıdır.
 * <p>
 * Kütüphane envanterindeki kitapların bağlı olduğu yazar kayıtlarını temsil eder.
 * Her yazar kaydı veritabanı tarafından otomatik üretilen birincil anahtar ({@code id}),
 * boş bırakılamayan bir yazar adı ({@code name}) ve isteğe bağlı ülke bilgisinden ({@code country})
 * oluşur.
 * </p>
 * <p>
 * Mimari sınırları korumak amacıyla bu sınıf doğrudan API katmanında dışarıya açılmaz;
 * istemci ile veri alışverişi DTO kayıtları üzerinden gerçekleştirilir.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 */
@Entity
@Table(name = "authors")
public class Author {

    /**
     * Yazarın veritabanı tarafından otomatik üretilen benzersiz kimliği.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Yazarın adı. Boş ({@code null}) olamaz.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Yazarın ülkesi. Belirtilmediğinde varsayılan değer atanabilir.
     */
    @Column
    private String country;

    /**
     * JPA tarafından varlık örneklemesi için kullanılan parametresiz korunan yapıcı metot.
     */
    protected Author() {
    }

    /**
     * Belirtilen ad ve ülke bilgisiyle yeni bir {@link Author} nesnesi oluşturur.
     *
     * @param name    yazarın adı
     * @param country yazarın ülkesi
     */
    public Author(String name, String country) {
        setName(name);
        setCountry(country);
    }

    /**
     * Yazarın benzersiz kimliğini döndürür.
     *
     * @return yazar kimliği (ID)
     */
    public Long getId() {
        return id;
    }

    /**
     * Yazarın adını döndürür.
     *
     * @return yazar adı
     */
    public String getName() {
        return name;
    }

    /**
     * Yazarın ülkesini döndürür.
     *
     * @return yazarın ülkesi
     */
    public String getCountry() {
        return country;
    }

    /**
     * Yazarın benzersiz kimliğini ayarlar.
     *
     * @param id atanacak yazar kimliği (ID)
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Yazarın adını ayarlar.
     *
     * @param name atanacak yazar adı
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Yazarın ülkesini ayarlar.
     *
     * @param country atanacak ülke bilgisi
     */
    public void setCountry(String country) {
        this.country = country;
    }
}
