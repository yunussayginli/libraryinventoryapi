package com.yunus.libraryinventoryapi.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.yunus.libraryinventoryapi.dto.BookRequest;
import com.yunus.libraryinventoryapi.dto.BookResponse;
import com.yunus.libraryinventoryapi.dto.StockUpdateRequest;
import com.yunus.libraryinventoryapi.exception.ResourceNotFoundException;
import com.yunus.libraryinventoryapi.model.Author;
import com.yunus.libraryinventoryapi.model.Book;
import com.yunus.libraryinventoryapi.repository.AuthorRepository;
import com.yunus.libraryinventoryapi.repository.BookRepository;

/**
 * Kitap envanterine ({@link Book}) yönelik tüm iş kurallarını, ilişkisel bütünlük kontrollerini,
 * stok güncellemelerini ve DTO dönüşümlerini yöneten servis sınıfıdır.
 * <p>
 * Denetleyici katmanı ile kalıcılık katmanı ({@link BookRepository}, {@link AuthorRepository})
 * arasında köprü görevi görerek şu iş kurallarını uygular:
 * </p>
 * <ul>
 *   <li>Kitap ekleme sırasında ISBN benzersizliğini doğrulama (tekrarlı ISBN durumunda
 *       {@link IllegalArgumentException} fırlatma).</li>
 *   <li>Kitap ile ilişkilendirilecek yazarın sistemde mevcut olduğunu doğrulama (bulunamazsa
 *       {@link ResourceNotFoundException} fırlatma).</li>
 *   <li>Metinsel alanlardaki ({@code title}, {@code isbn}) baştaki/sondaki boşlukları temizleme.</li>
 *   <li>Yazara göre filtreleme, stok güncelleme ve silme işlemlerinde kimlik (ID) ve kaynak
 *       varlık kontrollerini gerçekleştirme.</li>
 *   <li>Okuma işlemlerini {@code @Transactional(readOnly = true)} kapsamında optimize etme.</li>
 * </ul>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see Book
 * @see BookRepository
 * @see AuthorRepository
 * @see ResourceNotFoundException
 */
@Service
public class BookService {

    /**
     * Kitap veritabanı işlemlerini yürüten depo bileşeni.
     */
    private final BookRepository bookRepository;

    /**
     * Yazar varlığı doğrulamaları için kullanılan depo bileşeni.
     */
    private final AuthorRepository authorRepository;

    /**
     * Gerekli depo bağımlılıklarını enjekte ederek {@link BookService} örneği oluşturur.
     *
     * @param bookRepository   kitap veritabanı deposu
     * @param authorRepository yazar veritabanı deposu
     */
    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    /**
     * Mevcut bir yazara bağlı yeni bir kitap kaydı oluşturur.
     * <p>
     * Kayıt öncesinde ISBN benzersizliğini ve belirtilen yazarın varlığını doğrular;
     * kitap başlığı ile ISBN değerlerinin başındaki ve sonundaki boşlukları temizler.
     * </p>
     *
     * @param bookRequest oluşturulacak kitabın bilgilerini içeren {@link BookRequest} nesnesi
     * @return kaydedilen kitaba ait bilgileri içeren {@link BookResponse} nesnesi
     * @throws IllegalArgumentException  belirtilen ISBN numarası sistemde zaten kayıtlıysa
     * @throws ResourceNotFoundException belirtilen {@code authorId} değerine sahip yazar bulunamazsa
     */
    @Transactional
    public BookResponse createBook(BookRequest bookRequest) {
        if (bookRepository.existsByIsbn(bookRequest.isbn().trim())) {
            throw new IllegalArgumentException("Bu ISBN numarasi zaten kayitli: " + bookRequest.isbn().trim());
        }

        Author author = authorRepository.findById(bookRequest.authorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Belirtilen Yazar ID değerine ait yazar bulunamadı! Hatalı ID:" + bookRequest.authorId()));

        Book book = new Book(
                bookRequest.title().trim(),
                bookRequest.isbn().trim(),
                bookRequest.stockQuantity(),
                author);

        Book savedBook = bookRepository.save(book);

        return mapToResponse(savedBook);
    }

    /**
     * Sistemde kayıtlı tüm kitapları salt okunur bir işlem içinde getirir.
     *
     * @return tüm kitapları ve yazar bilgilerini içeren {@link BookResponse} listesi
     */
    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks() {

        return bookRepository.findAll().stream()
                .map(this::mapToResponse).toList();

    }

    /**
     * Belirtilen yazara ait tüm kitapları salt okunur bir işlem içinde listeler.
     *
     * @param id kitapları sorgulanacak yazarın kimliği (ID)
     * @return ilgili yazara ait {@link BookResponse} listesi
     * @throws ResourceNotFoundException belirtilen {@code id} değerine sahip bir yazar bulunamazsa
     */
    @Transactional(readOnly = true)
    public List<BookResponse> getBooksByAuthorId(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Belirtilen ID değerinde bir yazar bulunamadı! ID: " + id);
        }

        return bookRepository.findByAuthorId(id).stream()
                .map(this::mapToResponse).toList();

    }

    /**
     * Bir {@link Book} varlığını {@link BookResponse} DTO nesnesine dönüştürür.
     *
     * @param book dönüştürülecek {@link Book} varlığı
     * @return kitap ve yazar özet bilgilerini içeren {@link BookResponse} nesnesi
     */
    private BookResponse mapToResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getStockQuantity(),
                book.getAuthor().getId(),
                book.getAuthor().getName());
    }

    /**
     * Belirtilen kimliğe sahip kitabın stok adedini günceller.
     *
     * @param bookId  stoğu güncellenecek kitabın kimliği (ID)
     * @param request yeni stok adedini içeren {@link StockUpdateRequest} nesnesi
     * @return güncellenmiş stok bilgisiyle {@link BookResponse} nesnesi
     * @throws ResourceNotFoundException belirtilen {@code bookId} değerine ait kitap bulunamazsa
     */
    public BookResponse updateBookStock(Long bookId, StockUpdateRequest request){
        
        Book book = bookRepository.findById(bookId).orElseThrow(
            () -> new ResourceNotFoundException("Belirtilen ID değerine ait kitap bulunamadı! Girilen ID:" + bookId)
        );
        
        book.setStockQuantity(request.stockQuantity());
        return mapToResponse(book);
    }

    /**
     * Belirtilen kimliğe sahip kitabı sistemden kalıcı olarak siler.
     *
     * @param bookId silinecek kitabın kimliği (ID)
     * @throws IllegalArgumentException  {@code bookId} değeri {@code null} ise
     * @throws ResourceNotFoundException belirtilen {@code bookId} değerinde bir kitap bulunamazsa
     */
    public void deleteBook(Long bookId){

        if(bookId == null){
            throw new IllegalArgumentException("Kitap ID alanı boş bırakılamaz!");
        }
        if(!bookRepository.existsById(bookId)){
            throw new ResourceNotFoundException("Girilen ID değerinde kitap bulunamadı! Girilen ID: " + bookId);
        }

        bookRepository.deleteById(bookId);

    }

}
