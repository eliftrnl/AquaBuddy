# 💧 AquaBuddy

AquaBuddy, günlük su tüketimini izlemek, hatırlatıcılar ayarlamak ve analiz etmek için tasarlanmış bir Android uygulamasıdır. Firebase Authentication ve Realtime Database kullanarak kullanıcıların su tüketim verilerini güvenle saklayabilir.

## ✨ Özellikler

- **🔐 Kullanıcı Kimlik Doğrulaması**: Firebase Authentication ile güvenli giriş/kayıt
- **💾 Gerçek Zamanlı Veri Senkronizasyonu**: Firebase Realtime Database ile anlık veri güncellemeleri
- **📊 İlerleme Takibi**: Günlük su tüketim hedefi (2000 ml) ile ilerleme çubuğu
- **⏰ Özelleştirilmiş Hatırlatıcılar**: Başlangıç ve bitiş saatleri ile hatırlatıcı ayarları
- **📋 Su Tüketim Kayıtları**: RecyclerView ile görsel liste gösterimi
- **ℹ️ Bilgi Ekranı**: Uygulama hakkında bilgi sayfası

## 🏗️ Proje Mimarisi

```
AquaBuddy/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/bilgi/aquabuddy/
│   │       │   ├── MainActivity.java          # Giriş/Kayıt ekranı
│   │       │   ├── AnalysisActivity.java      # Ana ekran - su kaydı ve ilerleme
│   │       │   ├── ReminderActivity.java      # Hatırlatıcı ayarları
│   │       │   ├── InfoActivity.java          # Bilgi ekranı
│   │       │   └── SuKaydi.java               # Su kaydı modeli
│   │       └── res/
│   │           ├── layout/                    # UI bileşenleri
│   │           ├── drawable/                  # İkonlar ve görseller
│   │           └── values/                    # Renk, string kaynakları
│   └── build.gradle.kts                       # Gradle yapılandırması
├── gradle/
│   └── libs.versions.toml                     # Bağımlılık versiyonları
└── build.gradle.kts                           # Top-level gradle
```

### Veri Akışı

1. **MainActivity**: Kullanıcı Firebase Authentication ile giriş yapar
2. **InfoActivity**: Bilgi sayfasından ReminderActivity'ye geçiş
3. **ReminderActivity**: Hatırlatıcı ayarları (saat, mesaj) yapılır
4. **AnalysisActivity**: 
   - Su kaydı eklenir → Firebase'e `WaterRecords` node'una yazılır
   - `ValueEventListener` ile gerçek zamanlı veri dinlenir
   - RecyclerView`WaterAdapter` ile kayıtlar gösterilir
   - İlerleme çubuğu güncellenebilir

## 🔧 Teknoloji Stack

| Bileşen | Sürüm | Kullanım |
|---------|-------|---------|
| Android AGP | 8.13.2 | Gradle eklentisi |
| Java | 11 | Yazılım dili |
| Kotlin | - | (Gradle DSL) |
| Firebase Auth | 33.7.0 (BoM) | Kimlik doğrulama |
| Firebase Realtime DB | 33.7.0 (BoM) | Veri depolama |
| AndroidX AppCompat | 1.7.1 | UI bileşenleri |
| RecyclerView | 1.3.2 | Liste gösterimi |
| Material Design | 1.13.0 | Tasarım sistemi |

## 📋 Gereksinimler

- Android SDK: API 24 (Android 7.0) ve üstü
- Min SDK: 24
- Target SDK: 36
- Java: JDK 11+

## 🚀 Kurulum ve Çalıştırma

### 1. Projeyi Klonla
```bash
git clone https://github.com/username/AquaBuddy.git
cd AquaBuddy
```

### 2. Android Studio'da Aç
```bash
# Veya terminal üzerinden
open -a "Android Studio" .
```

### 3. Firebase Yapılandırması
- Firebase Console'dan proje oluştur
- `google-services.json` dosyasını `/app` dizinine kaydet
- Database URL'sini [AnalysisActivity.java](app/src/main/java/com/bilgi/aquabuddy/AnalysisActivity.java#L43) içinde güncelle

### 4. Derle ve Çalıştır
```bash
./gradlew build
./gradlew installDebug  # Emülatöre yükle
```

## 📱 Ekran Akışı

```
MainActivity (Giriş)
    ↓
    ├─→ Başarılı Giriş
    │   ↓
    │   InfoActivity (Bilgi)
    │   ↓
    │   ReminderActivity (Hatırlatıcılar)
    │   ↓
    │   AnalysisActivity (Ana Ekran)
    │
    └─→ Başarısız / Yeni Kullanıcı
        ↓
        Kayıt Yap
        ↓
        InfoActivity...
```

## 🔑 Önemli Dosyalar

| Dosya | Amaç |
|-------|------|
| [app/build.gradle.kts](app/build.gradle.kts) | Firebase bağımlılıkları, com.google.gms eklentisi |
| [AnalysisActivity.java](app/src/main/java/com/bilgi/aquabuddy/AnalysisActivity.java) | Firebase Realtime DB iletişimi, RecyclerView yönetimi |
| [SuKaydi.java](app/src/main/java/com/bilgi/aquabuddy/SuKaydi.java) | Firebase POJO modeli (boş constructor gerekli) |
| [google-services.json](app/google-services.json) | Firebase bağlantı yapılandırması (gitignore'da) |

## 🎯 Önemli Geliştirme Notları

### Firebase Integration
- **BoM Kullanımı**: Versiyon çakışmalarını önlemek için Firebase BoM (33.7.0) kullanılır
- **Database Reference**: `WaterRecords` node'u tüm su kayıtlarını saklar
- **POJO Modeli**: `SuKaydi` sınıfı Firebase POJO olarak kullanılır (parametre olmayan constructor şart)

### RecyclerView Adapter
- `WaterAdapter` inner class olarak `AnalysisActivity` içinde tanımlanır
- [item_water.xml](app/src/main/res/layout/item_water.xml) layoutu `tvAmountText` TextView'ı içerir

### Veri Dinleme Patterni
```java
mDatabase.addValueEventListener(new ValueEventListener() {
    @Override
    public void onDataChange(@NonNull DataSnapshot snapshot) {
        // Veri değişirse çağrılır
    }
});
```

## 🧪 Test Etme

### Yerel Test
```bash
./gradlew test          # Unit testler
./gradlew connectedAndroidTest  # Instrumented testler
```

### Firebase Emulator (İsteğe Bağlı)
```bash
firebase emulators:start
```

## 🔐 Güvenlik Notları

- `google-services.json` asla commit edilmemeli (`.gitignore`'da)
- Firebase Realtime Database kuralları güvenlik için yapılandırılmalı
- Authentication token'ları cihazda güvenli şekilde saklanır

## 📦 Build ve Dağıtım

### Debug Build
```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

### Release Build
```bash
./gradlew assembleRelease
# İmzalama için keystore gerekli
```

## 📄 Lisans

Bu proje MIT License altında lisanslanmıştır. Detaylar için [LICENSE](LICENSE) dosyasına bakın.

## 👤 Yazar

**Elif Turanli**
- GitHub: [@elifturanli](https://github.com/elifturanli)

## 🤝 Katkıda Bulunma

Katkılar hoş karşılanır! Pull request göndermeden önce lütfen:

1. Projeyi fork edin
2. Özellik dalını oluşturun (`git checkout -b feature/AmazingFeature`)
3. Değişiklikleri commit edin (`git commit -m 'Add some AmazingFeature'`)
4. Dalı push edin (`git push origin feature/AmazingFeature`)
5. Pull Request açın

## ❓ İletişim ve Destek

Sorularınız için [GitHub Issues](https://github.com/elifturanli/AquaBuddy/issues) açabilirsiniz.

---

**Son Güncelleme**: 28 Ocak 2026
