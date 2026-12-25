# AquaBuddy

[English](README.md)

[![Android CI](https://github.com/eliftrnl/AquaBuddy/actions/workflows/android.yml/badge.svg)](https://github.com/eliftrnl/AquaBuddy/actions/workflows/android.yml)

Günlük su tüketimini kaydeden ve 2000 ml hedefe ne kadar yaklaşıldığını gösteren Android uygulaması. Giriş ve veri saklama için Firebase kullanır.

## Ekran görüntüleri

![AquaBuddy ekranları](docs/images/screens.png)

## Özellikler

- E-posta ve şifreyle kayıt ve giriş (Firebase Authentication)
- Su kaydı ekleme ve o günün kayıtlarını listeleme
- Günlük hedef için ilerleme çubuğu
- Firebase Realtime Database ile anlık güncelleme
- Her kullanıcının kendi kayıtlarını görmesi

## Teknolojiler

- Java 11, Android SDK (en az API 24 / Android 7.0, hedef API 36)
- Firebase Authentication, Firebase Realtime Database
- Material Design, RecyclerView
- Gradle (Kotlin DSL), GitHub Actions

## Çalıştırma

```bash
git clone https://github.com/eliftrnl/AquaBuddy.git
cd AquaBuddy
```

1. [Firebase Console](https://console.firebase.google.com)'da bir proje aç ve `com.bilgi.aquabuddy` paket adıyla Android uygulaması ekle.
2. E-posta/şifre ile girişi ve Realtime Database'i etkinleştir.
3. `google-services.json` dosyasını `app/` klasörüne koy. Bu dosya repoya eklenmez.
4. `AnalysisActivity.java` içindeki veritabanı adresini kendi adresinle değiştir.
5. `database.rules.json` içindeki kuralları Realtime Database kurallarına yapıştır.
6. Uygulamayı yükle:

```bash
./gradlew installDebug
```

## Kod yapısı

| Sınıf | Görev |
|---|---|
| `MainActivity` | Kayıt ve giriş |
| `InfoActivity` | Bilgi ekranı |
| `ReminderActivity` | Hatırlatıcı ayar ekranı |
| `AnalysisActivity` | Su kaydı, liste ve ilerleme çubuğu |
| `SuKaydi` | Firebase veri modeli |

Kayıtlar `WaterRecords/{kullanıcı}/{tarih}` altında tutulur.

## Geliştirilecekler

- Hatırlatıcı ekranında saat ve sıklık seçilebiliyor, ama bildirim gönderimi henüz eklenmedi.

## Lisans

[MIT](LICENSE)
