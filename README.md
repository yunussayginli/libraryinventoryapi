# 📚 Library Inventory Management REST API

Java 21, Spring Boot ve PostgreSQL kullanılarak katmanlı mimari (Layered Architecture) prensiplerine uygun olarak geliştirilmiş Kütüphane Envanter Yönetim REST API'si.

Bu proje; ilişkisel veritabanı modellemesi (`@ManyToOne`), DTO (Data Transfer Object) sınırları, Bean Validation ve merkezi hata yönetimi (`@RestControllerAdvice`) gibi modern backend geliştirme standartlarını uygular.

---

## 🛠️ Kullanılan Teknolojiler

* **Dil:** Java 21 (Records, Stream API)
* **Framework:** Spring Boot (Spring Web, Spring Data JPA)
* **Veritabanı:** PostgreSQL
* **ORM:** Hibernate
* **Validasyon:** Jakarta Bean Validation (`@NotBlank`, `@NotNull`, `@Min`)
* **Build Aracı:** Maven

---

## 🏗️ Proje Mimarisi

Proje, sorumlulukların ayrılması (Separation of Concerns) ilkesine göre 6 ana katmandan oluşmaktadır:

```text
com.yunus.libraryinventoryapi
├── controller   # HTTP isteklerini karşılayan ve ResponseEntity dönen REST uç noktaları
├── service      # İş kuralları, DTO-Entity dönüşümleri ve @Transactional yönetimi
├── repository   # Spring Data JPA arayüzleri ve türetilmiş sorgular (Derived Queries)
├── model        # PostgreSQL tablolarına karşılık gelen JPA Entity sınıfları (@ManyToOne)
├── dto          # Dış dünya ile veri alışverişini sağlayan immutable Java 21 Record sınıfları
└── exception    # @RestControllerAdvice ile merkezi hata yakalama ve standart JSON hata şablonları
```

---

## ⚙️ Kurulum ve Çalıştırma

### 1. Gereksinimler
* Java 21 JDK
* Maven 3.8+
* PostgreSQL 15+

### 2. Veritabanı Yapılandırması
PostgreSQL üzerinde `library_db` adında bir veritabanı oluşturun:
```sql
CREATE DATABASE library_db;
```

`src/main/resources/application.properties.example` dosyasını kopyalayarak `src/main/resources/application.properties` dosyasını oluşturun ve kendi PostgreSQL şifrenizi girin:

```properties
spring.application.name=library-inventory-api
server.port=8080

spring.datasource.url=jdbc:postgresql://localhost:5432/library_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 3. Uygulamayı Başlatma
Proje kök dizininde aşağıdaki komutu çalıştırın:
```bash
./mvnw spring-boot:run
```
Uygulama varsayılan olarak `http://localhost:8080` adresinde ayağa kalkacaktır.

---

## 🔌 API Uç Noktaları (Endpoints)

### 👤 Yazar İşlemleri (`/api/authors`)

| Metot | Uç Nokta | Açıklama | Başarılı Durum Kodu |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/authors` | Yeni bir yazar kaydeder | `201 Created` |
| `GET` | `/api/authors` | Tüm yazarları listeler | `200 OK` |

**Örnek Yazar Ekleme İsteği (`POST /api/authors`):**
```json
{
  "name": "Sabahattin Ali",
  "country": "Türkiye"
}
```
*(Not: `country` alanı boş veya null gönderilirse sistem otomatik olarak `"BELİRTİLMEMİŞ"` atar).*

---

### 📖 Kitap İşlemleri (`/api/books`)

| Metot | Uç Nokta | Açıklama | Başarılı Durum Kodu |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/books` | Mevcut bir yazara bağlı yeni kitap ekler | `201 Created` |
| `GET` | `/api/books` | Tüm kitapları yazar bilgileriyle listeler | `200 OK` |
| `GET` | `/api/books/author/{authorId}` | Belirli bir yazara ait kitapları getirir | `200 OK` |
| `PATCH` | `/api/books/{id}/stock` | Kitabın stok adedini kısmi olarak günceller | `200 OK` |
| `DELETE` | `/api/books/{id}` | ID'si verilen kitabı sistemden siler | `204 No Content` |

**Örnek Kitap Ekleme İsteği (`POST /api/books`):**
```json
{
  "title": "Kürk Mantolu Madonna",
  "isbn": "9789753638029",
  "stockQuantity": 15,
  "authorId": 1
}
```

**Örnek Kitap Cevabı (`201 Created`):**
```json
{
  "id": 1,
  "title": "Kürk Mantolu Madonna",
  "isbn": "9789753638029",
  "stockQuantity": 15,
  "authorId": 1,
  "authorName": "Sabahattin Ali"
}
```

**Örnek Stok Güncelleme İsteği (`PATCH /api/books/1/stock`):**
```json
{
  "stockQuantity": 50
}
```

---

## 🛡️ Hata Yönetimi ve Doğrulama Kuralları

API, geçersiz istekleri ve iş kuralı ihlallerini `GlobalExceptionHandler` üzerinden yakalayarak standart bir JSON formatında döner:

* **`400 Bad Request` (Validasyon ve İş Kuralı Hataları):** Boş bırakılan zorunlu alanlar, 0'dan küçük stok değerleri veya sistemde zaten kayıtlı olan tekrarlı `ISBN` girişleri.
* **`404 Not Found` (Kayıt Bulunamadı):** Sistemde olmayan bir `authorId` veya `bookId` ile işlem yapılmaya çalışıldığında.

**Örnek Hata Cevabı (`404 Not Found`):**
```json
{
  "timestamp": "2026-12-02T21:00:00.123456",
  "status": 404,
  "error": "Not Found",
  "message": "Yazar bulunamadi. ID: 999",
  "validationErrors": null
}
```