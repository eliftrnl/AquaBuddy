# Katkı Rehberi

AquaBuddy projesine katkı sağladığınız için teşekkürler! Bu rehber, projeye nasıl katkıda bulunabileceğinizi açıklamaktadır.

## 🚀 Başlarken

### 1. Projeyi Fork Edin
GitHub'da proje sayfasında "Fork" butonuna tıklayın.

### 2. Klonlayın
```bash
git clone https://github.com/YOUR_USERNAME/AquaBuddy.git
cd AquaBuddy
```

### 3. Upstream Ekleyin
```bash
git remote add upstream https://github.com/elifturanli/AquaBuddy.git
```

## 📝 Kod Standartları

### Java Kodlama Kuralları
- **Adlandırma**: camelCase kullan (örn: `onDataChange`, `etWaterAmount`)
- **Sınıf Adları**: PascalCase (örn: `MainActivity`, `SuKaydi`)
- **Sabitler**: UPPER_SNAKE_CASE (örn: `DAILY_GOAL = 2000`)
- **4 Boşluk indenttation** kullan

### Örnek:
```java
public class ExampleActivity extends AppCompatActivity {
    private static final int DEFAULT_GOAL = 2000;
    
    private EditText etInputField;
    private Button btnSubmit;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_example);
    }
}
```

## 🔧 Geliştirme Akışı

### Yeni Özellik Geliştirme

1. **Güncel Branch Oluşturun**
```bash
git checkout upstream/main
git checkout -b feature/YourFeatureName
```

2. **Değişiklikleri Yapın**
   - Mantıklı commit'ler atın
   - Commit mesajı açıklayıcı olsun

3. **Push Edin**
```bash
git push origin feature/YourFeatureName
```

4. **Pull Request Açın**
   - Başlık açıklayıcı olmalı (örn: "Add water reminder feature")
   - Açıklama alanında ne yaptığınızı detaylı yazın
   - Kapalı Issue varsa referans verin (#123)

### Bug Fix
```bash
git checkout -b fix/BugDescription
# Fix yapın
git commit -m "Fix: Detailed bug description"
```

## ✅ Pull Request Kuralları

### PR Açmadan Önce Kontrol Listesi
- [ ] Kodu test ettim (emülatör veya cihazda)
- [ ] Yeni bağımlılık eklediyse `gradle.properties` güncelledim
- [ ] Firebase konfigürasyonlarını hatırlatıcı ekledim
- [ ] Kodda yorum (comment) ekledim (karmaşık mantıklar)
- [ ] Eski test'leri bozup bozmadığını kontrol ettim

### PR Başlık Formatı
```
[Type]: Brief Description

Örn: [Feature]: Add water intake notification system
Örn: [Fix]: Resolve Firebase sync delay in AnalysisActivity
Örn: [Docs]: Update README with Firebase setup guide
```

### PR Açıklaması Şablonu
```markdown
## Açıklama
Bu PR'nin amacını kısaca açıklayın.

## Değişiklikler
- Yapılan değişiklikleri listeleyin
- Her önemli dosyayı belirtin

## İlgili Issue
Closes #123

## Test Edildi
- [ ] Debug build'de test edildi
- [ ] Emülatör/gerçek cihazda test edildi
- [ ] RecyclerView güncellemeleri test edildi
- [ ] Firebase iletişimi test edildi

## Ekran Görüntüleri (İsteğe Bağlı)
UI değişiği yaptıysanız ekran görüntüsü ekleyin.
```

## 🏗️ Proje Yapısında Değişiklik

Eğer yeni Activity, Class veya Layout ekliyorsanız:

1. **Activity Ekleme**
```java
// 1. Sınıf oluştur
public class NewActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new);
    }
}

// 2. AndroidManifest.xml'e ekle
<activity
    android:name=".NewActivity"
    android:exported="false" />

// 3. Navigasyon ekle
Intent intent = new Intent(CurrentActivity.this, NewActivity.class);
startActivity(intent);
```

2. **Model Class Ekleme (Firebase)**
```java
// Firebase POJO kuralları:
public class DataModel {
    // 1. ZORUNLU: Boş constructor
    public DataModel() {}
    
    // 2. Private alanlar ve getter/setter
    private String field1;
    private int field2;
    
    public String getField1() { return field1; }
    public void setField1(String field1) { this.field1 = field1; }
}
```

3. **Layout XML Ekleme**
   - Açıklayıcı ID'ler kullan: `btnSubmit`, `etInput`, `tvTitle`
   - CardView veya ConstraintLayout tercih et
   - Responsive tasarım yap (dp kullan, piksel değil)

## 🧪 Test Etme

### Yerel Test
```bash
# Build kontrol et
./gradlew build

# Unit testler
./gradlew test

# Instrumented testler
./gradlew connectedAndroidTest
```

### Firebase Test
- Emulator Database'yi test et
- Gerçek Firebase ile Production test'ini yap
- Offline mod test et (Firebase'i simulate et)

## 📚 Dokümantasyon

- README.md güncellemesi gerekiyorsa güncelleyin
- Karmaşık fonksiyonlara JavaDoc ekleyin
- Yeni bir feature varsa [ARCHITECTURE.md](ARCHITECTURE.md) güncelle

## 🐛 Bug Raporlama

GitHub Issues'de rapor edin:

```markdown
## Bug Açıklaması
Neler oldu?

## Tekrarlanabilir Adımlar
1. Adım 1
2. Adım 2
3. Hata oluştu

## Beklenen Davranış
Ne olması gerekiyordu?

## Ekran Görüntüsü
[Varsa ekleyin]

## Cihaz Bilgisi
- Android Versiyonu: 
- Cihaz Modeli:
```

## 💬 Kod İnceleme

PR'niz öğretici amaçlı incelenecektir. Eleştirel yorumlar geliştirme için, kötü niyet için değildir.

- Soruları cevaplamaya açık olun
- Gereken değişiklikleri yapın
- Anlaşmazlık varsa tartışın

## 🎯 İyi Katkı Örnekleri

1. ✅ **Hata Fix**: ReminderActivity'de saatlerin kaydedilmemesi
2. ✅ **Küçük Feature**: Su kaydında not ekleme
3. ✅ **Dokümantasyon**: Firebase setup rehberi
4. ✅ **UI/UX**: Material Design 3'e güncelleme

## ❌ Kaçınılması Gerekenler

1. ❌ Büyük refactor (önce Issue açın)
2. ❌ Harici bağımlılık eklemek (Maintainer'la konuşun)
3. ❌ `google-services.json` commit'lemek
4. ❌ Test olmadan kod submit etmek
5. ❌ Yazım hatası ve eksik dokümantasyon

## 📞 Sorular?

- GitHub Discussions'da soru sorun
- Issue açıp `question` etiketi ekleyin
- Email: [maintainer email]

---

Katkı sağladığınız için teşekkürler! 🎉
