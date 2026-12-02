package com.yunus.libraryinventoryapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Uygulama genelindeki tüm REST denetleyicilerinden fırlatılan istisnaları merkezi olarak
 * yakalayan ve standart {@link ErrorResponse} JSON yanıtlarına dönüştüren tavsiye sınıfıdır.
 * <p>
 * {@link RestControllerAdvice} ile tüm denetleyicilere kesitsel (cross-cutting) hata yönetimi sağlar:
 * </p>
 * <ul>
 *   <li>{@link ResourceNotFoundException} &rarr; {@code 404 Not Found}</li>
 *   <li>{@link IllegalArgumentException} &rarr; {@code 400 Bad Request}</li>
 *   <li>{@link MethodArgumentNotValidException} &rarr; {@code 400 Bad Request} (alan bazlı doğrulama hatalarıyla)</li>
 * </ul>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see ErrorResponse
 * @see ResourceNotFoundException
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Kaynak bulunamadığında fırlatılan {@link ResourceNotFoundException} istisnasını yakalar
     * ve HTTP {@code 404 Not Found} yanıtı döndürür.
     *
     * @param ex yakalanan {@link ResourceNotFoundException} istisnası
     * @return {@code 404 Not Found} durum kodu ve hata detaylarını içeren {@link ResponseEntity}
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        ErrorResponse response = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                "Not Found",
                ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    /**
     * İş kuralı ihlali veya geçersiz argüman durumlarında fırlatılan {@link IllegalArgumentException}
     * istisnasını yakalar ve HTTP {@code 400 Bad Request} yanıtı döndürür.
     *
     * @param ex yakalanan {@link IllegalArgumentException} istisnası
     * @return {@code 400 Bad Request} durum kodu ve hata detaylarını içeren {@link ResponseEntity}
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(IllegalArgumentException ex) {
        ErrorResponse response = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * Bean Validation doğrulaması başarısız olduğunda fırlatılan {@link MethodArgumentNotValidException}
     * istisnasını yakalar, alan bazlı hata mesajlarını toplar ve HTTP {@code 400 Bad Request} yanıtı döndürür.
     *
     * @param ex yakalanan {@link MethodArgumentNotValidException} istisnası
     * @return {@code 400 Bad Request} durum kodu ile alan hatalarını içeren {@link ResponseEntity}
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField(), err.getDefaultMessage()));

        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Validation Failed",
                "Gonderilen verilerde dogrulama hatalari var",
                errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}