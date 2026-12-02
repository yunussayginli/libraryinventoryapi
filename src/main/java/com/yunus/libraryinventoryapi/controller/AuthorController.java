package com.yunus.libraryinventoryapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yunus.libraryinventoryapi.dto.AuthorRequest;
import com.yunus.libraryinventoryapi.dto.AuthorResponse;
import com.yunus.libraryinventoryapi.service.AuthorService;

import jakarta.validation.Valid;

/**
 * Yazar kaynaklarının yönetimini sağlayan {@code /api/authors} tabanlı REST denetleyici (controller) sınıfıdır.
 * <p>
 * Gelen HTTP isteklerini karşılar, {@link Valid} ile istek gövdesi doğrulamasını tetikler,
 * iş mantığını {@link AuthorService} katmanına devreder ve uygun HTTP durum kodlarıyla
 * {@link ResponseEntity} yanıtları üretir.
 * </p>
 * <p>
 * Desteklenen uç noktalar:
 * </p>
 * <ul>
 *   <li>{@code POST /api/authors}: Yeni yazar oluşturur ve {@code 201 Created} döner.</li>
 *   <li>{@code GET /api/authors}: Kayıtlı tüm yazarları listeler ve {@code 200 OK} döner.</li>
 * </ul>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see AuthorService
 * @see AuthorRequest
 * @see AuthorResponse
 */
@RestController
@RequestMapping("api/authors")
public class AuthorController {

    /**
     * Yazar iş mantığını yürüten servis bileşeni.
     */
    private final AuthorService authorService;

    /**
     * Gerekli {@link AuthorService} bağımlılığını enjekte ederek {@link AuthorController} örneği oluşturur.
     *
     * @param authorService yazar servisi
     */
    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    /**
     * İstek gövdesinden alınan bilgilerle yeni bir yazar oluşturur.
     * <p>
     * {@code POST /api/authors} isteğini karşılar ve doğrulamadan geçen yazarı kaydeder.
     * </p>
     *
     * @param request doğrulamaya tabi {@link AuthorRequest} gövdesi
     * @return {@code 201 Created} durum kodu ve oluşturulan yazarı içeren {@link ResponseEntity}
     */
    @PostMapping
    public ResponseEntity<AuthorResponse> addAuthor(@Valid @RequestBody AuthorRequest request) {
        AuthorResponse response = authorService.createAuthor(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Sistemde kayıtlı tüm yazarları listeler.
     * <p>
     * {@code GET /api/authors} isteğini karşılar.
     * </p>
     *
     * @return {@code 200 OK} durum kodu ve {@link AuthorResponse} listesini içeren {@link ResponseEntity}
     */
    @GetMapping
    public ResponseEntity<List<AuthorResponse>> getAuthors() {
        return ResponseEntity.ok(authorService.getAllAuthors());
    }
}
