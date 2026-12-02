package com.yunus.libraryinventoryapi.exception;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * API genelinde oluşan tüm istisnalar ve doğrulama hataları için istemciye döndürülen
 * standart ve değişmez (immutable) JSON hata yanıtı şablonudur.
 * <p>
 * {@link GlobalExceptionHandler} tarafından yakalanan hatalar bu kayıt yapısına dönüştürülerek
 * tutarlı bir hata sözleşmesi sunulur. Alan bazlı doğrulama hataları mevcutsa
 * {@code validationErrors} haritasında alan adı-hata mesajı çiftleri olarak yer alır;
 * diğer hata türlerinde bu alan {@code null} olarak bırakılır.
 * </p>
 *
 * @param timestamp        hatanın meydana geldiği tarih ve saat bilgisi
 * @param status           HTTP durum kodu (örneğin {@code 400}, {@code 404})
 * @param error            HTTP hata başlığı (örneğin {@code "Not Found"}, {@code "Bad Request"}, {@code "Validation Failed"})
 * @param message          hatanın nedenini açıklayan özet mesaj
 * @param validationErrors alan bazlı doğrulama hatalarını içeren anahtar-değer eşlemesi; doğrulama hatası yoksa {@code null}
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see GlobalExceptionHandler
 */
public record ErrorResponse(

        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        Map<String, String> validationErrors

) {

    /**
     * Zaman damgasını otomatik olarak şu anki zaman ({@link LocalDateTime#now()}) ve
     * {@code validationErrors} alanını {@code null} olarak ayarlayan yardımcı yapıcı metottur.
     *
     * @param status  HTTP durum kodu
     * @param error   HTTP hata başlığı
     * @param message hata mesajı
     */
    public ErrorResponse(int status, String error, String message) {
        this(LocalDateTime.now(), status, error, message, null);
    }

}
