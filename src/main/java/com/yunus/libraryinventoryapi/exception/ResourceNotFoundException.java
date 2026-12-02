package com.yunus.libraryinventoryapi.exception;

/**
 * İstenen alan varlığının (örneğin belirli bir ID değerine sahip yazar veya kitabın)
 * veritabanında bulunamadığı durumlarda fırlatılan kontrolsüz (unchecked) iş istisnasıdır.
 * <p>
 * Servis katmanında kaynak doğrulamaları başarısız olduğunda fırlatılır ve
 * {@link GlobalExceptionHandler} tarafından yakalanarak standart {@link ErrorResponse}
 * gövdesiyle birlikte HTTP {@code 404 Not Found} yanıtına dönüştürülür.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 * @see GlobalExceptionHandler#handleNotFound(ResourceNotFoundException)
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Belirtilen hata mesajıyla yeni bir {@link ResourceNotFoundException} örneği oluşturur.
     *
     * @param message bulunamayan kaynağa ilişkin açıklayıcı hata mesajı
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }

}
