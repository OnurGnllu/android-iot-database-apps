# Android IoT & Database Apps

Android (Java) ile yazdığım veritabanı ve IoT uygulamaları. Mobil cihazdan MySQL veritabanına erişim ve MQTT üzerinden sensör ve cihaz haberleşmesi üzerine çalışmalar.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white)
![MQTT](https://img.shields.io/badge/MQTT-660066?style=flat-square&logo=mqtt&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat-square&logo=gradle&logoColor=white)

## Projeler

| Proje | Ne yapıyor | Teknoloji |
|---|---|---|
| [`mysql-query-app`](mysql-query-app) | Yerel ağdaki MySQL veritabanına JDBC ile bağlanır, `kisiler` tablosunda isme göre kayıt arar ve sonucu ekranda gösterir | Java, JDBC, MySQL Connector 8.0.30, AsyncTask |
| [`mqtt-iot-client`](mqtt-iot-client) | MQTT broker'a bağlanıp konulara abone olan ve mesaj yayınlayan IoT istemcisi | Java, MQTT |
| [`android-mysql-activity`](android-mysql-activity) | MySQL veritabanıyla çalışan Android ekranı | Java, MySQL |
| [`android-database-sample`](android-database-sample) | Android'de veritabanı işlemleri örneği | Java |

<!-- Son üç satırın açıklamalarını projelerin içeriğine göre netleştir: hangi broker, hangi ekranlar, SQLite mi MySQL mi -->

## Mimari

```
 ESP8266 / sensör ──MQTT──►  Broker  ◄──MQTT── mqtt-iot-client (Android)

 Android uygulaması ──JDBC──► MySQL (yerel ağ)
```

## Kurulum

1. İlgili proje klasörünü Android Studio'da **File → Open** ile açın. Her klasör bağımsız bir Gradle projesi.
2. Veritabanı kullanan projelerde bağlantı bilgilerini proje kökündeki `local.properties` dosyasına yazın. Bu dosya Git'e gönderilmez:
   ```properties
   db.url=jdbc:mysql://10.0.2.2:3306/giris_sistemi
   db.user=kullanici_adi
   db.password=sifre
   ```
   `10.0.2.2` emülatörden bilgisayarın localhost'una erişir; gerçek cihazda bilgisayarın yerel IP adresini yazın.
3. Gradle senkronizasyonundan sonra uygulamayı çalıştırın.

## Not

Bunlar öğrenme projeleri; üretim mimarisi değil. Gerçek bir uygulamada mobil cihaz veritabanına doğrudan bağlanmaz, arada bir REST API bulunur. `AsyncTask` kullanılan yerler de bugün `ExecutorService` veya Kotlin coroutines ile yazılmalı.
