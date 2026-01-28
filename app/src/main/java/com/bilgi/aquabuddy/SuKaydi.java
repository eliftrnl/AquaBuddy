package com.bilgi.aquabuddy;

public class SuKaydi {
    private String miktar;

    // 1. KRİTİK EKSİK: Boş constructor (Firebase bunu mutlaka ister)
    public SuKaydi() {
    }

    public SuKaydi(String miktar) {
        this.miktar = miktar;
    }

    // 2. SADECE VERİ: Metni burada değil, ekranda (Adapter içinde) ekleyeceğiz
    public String getMiktar() {
        return miktar;
    }

    public void setMiktar(String miktar) {
        this.miktar = miktar;
    }
}