package com.yunus.libraryinventoryapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yunus.libraryinventoryapi.dto.BookRequest;
import com.yunus.libraryinventoryapi.dto.BookResponse;
import com.yunus.libraryinventoryapi.dto.StockUpdateRequest;
import com.yunus.libraryinventoryapi.service.BookService;

import jakarta.validation.Valid;

/**
 * Kitap envanteri işlemleri için {@code /api/books} tabanlı REST uç noktalarını sunan
 * denetleyici (controller) sınıfıdır.
 * <p>
 * İstemciden gelen HTTP isteklerini doğrular ({@link Valid}), ilgili iş akışını
 * {@link BookService} üzerinden yürütür ve REST standartlarına uygun HTTP durum kodlarıyla
 * {@link ResponseEntity} yanıtları döndürür.
 * </p>
 * <p>
 * Desteklenen uç noktalar:
 * </p>
 * <ul>
 *   <li>{@code POST /api/books}: Mevcut bir yazara bağlı yeni kitap ekler ({@code 201 Created}).</li>
 *   <li>{@code GET /api/books}: Tüm kitapları yazar özet bilgileriyle listeler ({@code 200 OK}).</li>
 *   <li>{@code GET /api/books/author/{authorId}}: Belirtilen yazara ait kitapları getirir ({@code 200 OK}).</li>
 *   <li>{@code PATCH /api/books/{bookId}/stock}: Kitabın stok adedini kısmi günceller ({@code 200 OK}).</li>
 *   <li>{@code DELETE /api/books/{bookId}}: Kitabı envanterden siler ({@code 204 No Content}).</li>
 * </ul>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see BookService
 * @see BookRequest
 * @see BookResponse
 * @see StockUpdateRequest
 */
@RestController
@RequestMapping("api/books")
public class BookController {

    /**
     * Kitap iş mantığını yürüten servis bileşeni.
     */
    private final BookService bookService;

    /**
     * Gerekli {@link BookService} bağımlılığını enjekte ederek {@link BookController} örneği oluşturur.
     *
     * @param bookService kitap servisi
     */
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Yeni bir kitap kaydı oluşturur.
     * <p>
     * {@code POST /api/books} isteğini karşılar.
     * </p>
     *
     * @param request doğrulamaya tabi {@link BookRequest} gövdesi
     * @return {@code 201 Created} durum kodu ve oluşturulan kitabı içeren {@link ResponseEntity}
     */
    @PostMapping
    public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest request) {
        BookResponse createdBook = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBook);
    }

    /**
     * Envanterdeki tüm kitapları listeler.
     * <p>
     * {@code GET /api/books} isteğini karşılar.
     * </p>
     *
     * @return {@code 200 OK} durum kodu ve {@link BookResponse} listesini içeren {@link ResponseEntity}
     */
    @GetMapping
    public ResponseEntity<List<BookResponse>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    /**
     * Belirli bir yazara ait kitapları listeler.
     * <p>
     * {@code GET /api/books/author/{authorId}} isteğini karşılar.
     * </p>
     *
     * @param authorId kitapları sorgulanacak yazarın kimliği (ID)
     * @return {@code 200 OK} durum kodu ve yazara ait {@link BookResponse} listesini içeren {@link ResponseEntity}
     */
    @GetMapping("/author/{authorId}")
    public ResponseEntity<List<BookResponse>> getBooksByAuthor(@PathVariable Long authorId) {
        return ResponseEntity.ok(bookService.getBooksByAuthorId(authorId));
    }

    /**
     * Belirtilen kitabın stok adedini kısmi olarak günceller.
     * <p>
     * {@code PATCH /api/books/{bookId}/stock} isteğini karşılar.
     * </p>
     *
     * @param bookId  stoğu güncellenecek kitabın kimliği (ID)
     * @param request yeni stok değerini taşıyan ve doğrulamaya tabi {@link StockUpdateRequest} gövdesi
     * @return {@code 200 OK} durum kodu ve güncellenmiş {@link BookResponse} nesnesini içeren {@link ResponseEntity}
     */
    @PatchMapping("/{bookId}/stock")
    public ResponseEntity<BookResponse> updateStock(
        @PathVariable Long bookId,
        @Valid @RequestBody StockUpdateRequest request
    ){
        
        return ResponseEntity.ok(bookService.updateBookStock(bookId, request));
    }

    /**
     * Belirtilen kimliğe sahip kitabı envanterden siler.
     * <p>
     * {@code DELETE /api/books/{bookId}} isteğini karşılar.
     * </p>
     *
     * @param bookId silinecek kitabın kimliği (ID)
     * @return {@code 204 No Content} durum kodunu içeren boş {@link ResponseEntity}
     */
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId){

        bookService.deleteBook(bookId);
        return ResponseEntity.noContent().build();

    }

}
