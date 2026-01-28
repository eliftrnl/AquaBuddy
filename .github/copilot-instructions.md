# AquaBuddy Copilot Instructions

Bu dosya AI kodlama asistanlarının AquaBuddy projesinde verimli çalışabilmesi için gerekli temel bilgileri içerir.

## 🏗️ Proje Mimarisi Özeti

**AquaBuddy** - Android'de su tüketim takip uygulaması. Firebase Authentication + Realtime Database kullanan 5 Activity (MainActivity, InfoActivity, ReminderActivity, AnalysisActivity) ve 1 model sınıfından oluşur.

### Aktivite Akışı
```
MainActivity (Auth) → InfoActivity → ReminderActivity → AnalysisActivity (Main)
```

## 🔑 Kritik Bileşenler ve Dosyalar

### 1. **AnalysisActivity** (`app/src/main/java/com/bilgi/aquabuddy/AnalysisActivity.java`)
**Amaç**: Ana uygulama ekranı - su kaydı ekleme, gerçek zamanlı liste gösterimi, ilerleme takibi

**Temel Yapı**:
```java
mDatabase = FirebaseDatabase.getInstance("https://aquabuddy-7c1df-default-rtdb.europe-west1.firebasedatabase.app")
    .getReference("WaterRecords");
```
- `WaterRecords` node'u tüm kayıtları saklar
- `ValueEventListener` ile gerçek zamanlı veri dinlenir
- Inner class `WaterAdapter(extends RecyclerView.Adapter)` eklenen kayıtları liste olarak gösterir

**Veri Akışı**:
1. Kullanıcı `etWaterAmount` (EditText) alanına ml değeri girer
2. `btnAddWater` tıklama → `SuKaydi` nesnesi oluştur → Firebase'e `push().setValue()`
3. Firebase `onDataChange()` tetiklenir → `suListesi` ArrayList güncellenebilir
4. `adapter.notifyDataSetChanged()` → RecyclerView yenilenir

### 2. **SuKaydi.java** (`app/src/main/java/com/bilgi/aquabuddy/SuKaydi.java`)
**Amaç**: Firebase POJO modeli

**Kritik Kurallar**:
- ✅ Boş constructor (Firebase bunu mutlaka ister)
- ✅ Private alanlar + public getter/setter
- ❌ Hiçbir iş mantığı (sadece veri)

```java
public class SuKaydi {
    public SuKaydi() {}  // ZORUNLU
    private String miktar;
    public String getMiktar() { return miktar; }
    public void setMiktar(String miktar) { this.miktar = miktar; }
}
```

### 3. **MainActivity.java** (`app/src/main/java/com/bilgi/aquabuddy/MainActivity.java`)
**Amaç**: Giriş/Kayıt ekranı

**Firebase Integration**:
```java
mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(...);
mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(...);
```
- Başarılı → `navigateToNext()` (InfoActivity'ye geç)
- Hata → Toast göster

### 4. **ReminderActivity & InfoActivity**
**Amaç**: Navigasyon ve ayarlar
- Zaman seçici, mesaj ayarları → AnalysisActivity'ye geç
- Sadece UI + Intent basitliği

## 🔧 Önemli Teknik Detaylar

### Firebase Bağımlılıkları
```gradle
// app/build.gradle.kts
implementation(platform("com.google.firebase:firebase-bom:33.7.0"))
implementation("com.google.firebase:firebase-auth")
implementation("com.google.firebase:firebase-database")
```
- **BoM**: Versiyon çakışmalarını önler

### RecyclerView Pattern
```java
// Inner class olarak tanımlanır
private class WaterAdapter extends RecyclerView.Adapter<WaterAdapter.ViewHolder> {
    private ArrayList<SuKaydi> localDataSet;
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvAmountText.setText(localDataSet.get(position).getMiktar() + " ml consumed");
    }
}
```
- Layout: `R.layout.item_water` (CardView içinde `tvAmountText`)
- Update: Dosya listener'dan `adapter.notifyDataSetChanged()`

### Veri Dinleme (ValueEventListener)
```java
mDatabase.addValueEventListener(new ValueEventListener() {
    @Override
    public void onDataChange(@NonNull DataSnapshot snapshot) {
        for (DataSnapshot postSnapshot : snapshot.getChildren()) {
            SuKaydi record = postSnapshot.getValue(SuKaydi.class);
            // Kayıtları işle
        }
    }
    @Override
    public void onCancelled(@NonNull DatabaseError error) {
        Toast.makeText(..., "Sync Error", ...).show();
    }
});
```

## 📋 Yaygın Görevler & Çözümler

### Yeni Activity Eklemek
1. Sınıf oluştur (`extends AppCompatActivity`)
2. Layout XML (`res/layout/activity_*.xml`) oluştur
3. **AndroidManifest.xml'e ekle**:
```xml
<activity
    android:name=".NewActivity"
    android:exported="false" />
```
4. Navigasyon ekle: `Intent intent = new Intent(...); startActivity(intent);`

### Firebase'den Belirli Kayıtları Sorgula
```java
mDatabase.orderByChild("miktar").startAt("1000").endAt("2000")
    .addValueEventListener(new ValueEventListener() {
        // ...
    });
```

### İlerleme Çubuğunu Güncelle
```java
private void updateProgress(int currentAmount) {
    waterProgressBar.setProgress(currentAmount);
    if (currentAmount >= dailyGoal) {
        tvDailyGoal.setText("Goal Achieved! 🎉 (" + currentAmount + "/" + dailyGoal + " ml)");
    } else {
        tvDailyGoal.setText("Daily Goal: " + currentAmount + "/" + dailyGoal + " ml");
    }
}
```

### Klavyeyi Gizle
```java
InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
```

## 🚀 Build & Test Komutları

```bash
# Build
./gradlew build

# Run
./gradlew installDebug  # Emülatöre yükle

# Test
./gradlew test                  # Unit testler
./gradlew connectedAndroidTest  # Instrumented testler
```

## ⚠️ Sık Hatalar ve Çözümleri

| Problem | Sebep | Çözüm |
|---------|-------|-------|
| Firebase sync'i çalışmıyor | Bağlantı URL'si yanlış | `AnalysisActivity#onCreate`'da URL kontrol et |
| RecyclerView boş | `adapter.notifyDataSetChanged()` çağrılmadı | Listener'da `notifyDataSetChanged()` ekle |
| SuKaydi null döndürüyor | Boş constructor yok | Constructor ekle: `public SuKaydi() {}` |
| APK'da XML inflate hatası | Layout dosyası eksik | `res/layout/` kontrol et, `setContentView(R.layout.*)` |
| Giriş başarısız | Email/şifre yanlış | Toast hatasını kontrol et |

## 🎯 Kod Stili

- **Adlandırma**: `camelCase` (değişken), `PascalCase` (sınıf)
- **Constants**: `UPPER_SNAKE_CASE` (örn: `DAILY_GOAL`)
- **Indentation**: 4 boşluk
- **Imports**: Organize (Android → AndroidX → Firebase → Util)
- **Comments**: Türkçe veya İngilizce, açık olmalı

**Örnek**:
```java
public class WaterAdapter extends RecyclerView.Adapter<WaterAdapter.ViewHolder> {
    private static final String TAG = "WaterAdapter";
    private ArrayList<SuKaydi> dataSet;
    
    public WaterAdapter(ArrayList<SuKaydi> data) {
        this.dataSet = data;
    }
}
```

## 🔐 Güvenlik & Best Practices

1. **google-services.json**: Hiçbir zaman commit'leme (`.gitignore`'da)
2. **API Keys**: Hardcode'lanmamış, Firebase Console'dan al
3. **UI Thread**: Firebase callbacks'i UI thread'de çalışır (güvenli)
4. **Error Handling**: `onCancelled()` hep implement et

## 📚 Referans Dosyalar

- [MainActivity.java](app/src/main/java/com/bilgi/aquabuddy/MainActivity.java) - Firebase Auth örneği
- [AnalysisActivity.java](app/src/main/java/com/bilgi/aquabuddy/AnalysisActivity.java) - Firebase DB + RecyclerView örneği
- [SuKaydi.java](app/src/main/java/com/bilgi/aquabuddy/SuKaydi.java) - POJO modeli örneği
- [build.gradle.kts](app/build.gradle.kts) - Bağımlılık yönetimi
- [AndroidManifest.xml](app/src/main/AndroidManifest.xml) - Activity deklarasyonu

---

**Son Güncellenme**: 28 Ocak 2026
