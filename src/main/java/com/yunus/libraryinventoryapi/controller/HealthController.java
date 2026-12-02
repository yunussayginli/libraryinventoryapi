package com.yunus.libraryinventoryapi.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Uygulamanın çalışma ve erişilebilirlik durumunu izlemek için {@code /api/health} uç noktasını
 * sunan hafif sıklet (lightweight) sağlık kontrolü REST denetleyicisidir.
 * <p>
 * Veritabanı veya servis katmanı bağımlılığı olmaksızın uygulamanın HTTP isteklerine yanıt
 * verebilir durumda olduğunu hızlıca doğrulamak amacıyla kullanılır.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 */
@RestController
@RequestMapping("/api/health")
public class HealthController {

    /**
     * Uygulamanın ayakta ve erişilebilir olduğunu doğrulayan sağlık kontrolü uç noktasıdır.
     * <p>
     * {@code GET /api/health} isteğini karşılar.
     * </p>
     *
     * @return uygulamanın çalıştığını belirten durum metni ({@code "Kitaplık çalışıyor"})
     */
    @GetMapping
    public String chechkHealth() {
        return "Kitaplık çalışıyor";
    }

}
