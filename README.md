# Restaurant Management API

Restoran menüsünü ve siparişleri yöneten bir REST API'si. Java 21, Spring Boot, Spring Data JPA ve PostgreSQL kullanır. Kimlik doğrulama Spring Security ve JWT ile yapılır.

## Kurulum

1. JDK 21 ve PostgreSQL kurun. Depoyu klonlayın.

   ```sh
   git clone https://github.com/muhsinlight/restaurant-management-api.git
   cd restaurant-management-api
   ```

2. `src/main/resources/application.properties` dosyasındaki veritabanı ve şemayı PostgreSQL'de oluşturun. Yerel kullanıcıya bu şemada tablo oluşturma izni verin.
3. Uygulamayı çalıştıracağınız ortamda `DB_PASSWORD` değişkenini PostgreSQL kullanıcısının parolasına ayarlayın. Farklı bir veritabanı veya kullanıcı için `SPRING_DATASOURCE_URL` ve `SPRING_DATASOURCE_USERNAME` değişkenlerini kullanabilirsiniz.
4. Windows PowerShell'de `.\mvnw.cmd spring-boot:run`, Linux ve macOS'ta `sh mvnw spring-boot:run` komutunu çalıştırın.

## Örnek uç noktalar

Varsayılan sunucu adresi `http://localhost:8080`.

| İşlem | Yöntem | Yol |
| --- | --- | --- |
| Kayıt | POST | `/auth/register` |
| Giriş | POST | `/auth/login` |
| Menü listesi | GET | `/rest/api/food/list` |
| Yemek güncelleme | PUT | `/rest/api/food/update/{id}` |
| Sipariş oluşturma | POST | `/rest/api/res/save` |
| Masanın siparişini bulma | GET | `/rest/api/res/tableNo/{tableNo}` |

## 🤝 Katkıda Bulunma
Katkılarınızı bekliyoruz! Lütfen önce bir issue açın ve ardından pull request gönderin.

## 📜 Lisans
Bu proje MIT lisansı altında lisanslanmıştır.
