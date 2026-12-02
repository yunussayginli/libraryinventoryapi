package com.yunus.libraryinventoryapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Kütüphane Envanter Yönetim REST API uygulamasının ana giriş ve önyükleme (bootstrap) sınıfıdır.
 * <p>
 * {@link SpringBootApplication} anotasyonu aracılığıyla otomatik yapılandırmayı
 * ({@code @EnableAutoConfiguration}), yapılandırma sınıfı tanımını ({@code @Configuration}) ve
 * {@code com.yunus.libraryinventoryapi} kök paketi altındaki tüm Spring bileşenlerinin
 * (denetleyiciler, servisler, depolar ve istisna yöneticileri) taranmasını ({@code @ComponentScan})
 * tek noktadan başlatır.
 * </p>
 * <p>
 * Uygulama başlatıldığında gömülü web sunucusunu ayağa kaldırır, PostgreSQL veri kaynağı
 * bağlantısını kurar ve JPA/Hibernate varlık eşlemelerini devreye alır.
 * </p>
 *
 * @author Yunus SAYGINLI
 * @since 1.0
 */
@SpringBootApplication
public class LibraryInventoryApiApplication {

	/**
	 * Uygulamayı başlatan ana metottur.
	 *
	 * @param args komut satırı argümanları
	 */
	public static void main(String[] args) {
		SpringApplication.run(LibraryInventoryApiApplication.class, args);
	}

}
