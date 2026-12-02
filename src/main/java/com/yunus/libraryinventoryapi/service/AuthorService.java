package com.yunus.libraryinventoryapi.service;

import com.yunus.libraryinventoryapi.model.Author;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yunus.libraryinventoryapi.dto.AuthorRequest;
import com.yunus.libraryinventoryapi.dto.AuthorResponse;
import com.yunus.libraryinventoryapi.repository.AuthorRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 * Yazar varlıklarına ({@link Author}) yönelik iş mantığını, veri normalleştirmeyi,
 * işlem (transaction) yönetimini ve DTO-varlık dönüşümlerini koordine eden servis sınıfıdır.
 * <p>
 * Başlıca sorumlulukları şunlardır:
 * </p>
 * <ul>
 *   <li>{@link AuthorRequest} üzerinden gelen yazar adını temizlemek ({@code trim}) ve
 *       boş bırakılan ülke alanı için {@code "BELİRTİLMEMİŞ"} varsayılanını atamak.</li>
 *   <li>{@link AuthorRepository} aracılığıyla yeni yazar kayıtlarını işlem bütünlüğü
 *       ({@link Transactional}) içinde kalıcı hale getirmek.</li>
 *   <li>Kayıtlı yazarları {@link AuthorResponse} DTO projeksiyonlarına dönüştürerek sunmak.</li>
 * </ul>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see Author
 * @see AuthorRepository
 * @see AuthorRequest
 * @see AuthorResponse
 */
@Service
public class AuthorService {

    /**
     * Yazar veritabanı işlemlerini yürüten depo bileşeni.
     */
    private final AuthorRepository authorRepository;

    /**
     * Gerekli {@link AuthorRepository} bağımlılığını enjekte ederek {@link AuthorService} örneği oluşturur.
     *
     * @param authorRepository yazar veritabanı deposu
     */
    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    /**
     * Yeni bir yazar kaydı oluşturur ve veritabanına kaydeder.
     * <p>
     * Yazar adının başındaki ve sonundaki boşluklar temizlenir. Ülke bilgisi {@code null} veya
     * yalnızca boşluklardan oluşuyorsa varsayılan olarak {@code "BELİRTİLMEMİŞ"} atanır.
     * </p>
     *
     * @param request oluşturulacak yazara ait bilgileri içeren {@link AuthorRequest} nesnesi
     * @return kaydedilen yazara ait bilgileri içeren {@link AuthorResponse} nesnesi
     */
    @Transactional
    public AuthorResponse createAuthor(AuthorRequest request) {
        String name = request.name().trim();
        String country = (request.country() != null && !request.country().isBlank()) ? request.country().trim()
                : "BELİRTİLMEMİŞ";

        Author author = authorRepository.save(new Author(name, country));
        return new AuthorResponse(author.getId(), author.getName(), author.getCountry());
    }

    /**
     * Sistemde kayıtlı tüm yazarları getirir ve {@link AuthorResponse} listesine dönüştürür.
     *
     * @return tüm yazarları temsil eden {@link AuthorResponse} listesi
     */
    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(this::mapToResponse).toList();
    }

    /**
     * Bir {@link Author} varlığını {@link AuthorResponse} DTO nesnesine dönüştürür.
     *
     * @param author dönüştürülecek {@link Author} varlığı
     * @return dönüştürülmüş {@link AuthorResponse} nesnesi
     */
    private AuthorResponse mapToResponse(Author author) {
        return new AuthorResponse(
                author.getId(),
                author.getName(),
                author.getCountry());
    }

}
