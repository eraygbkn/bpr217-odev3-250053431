import cihaz.*;
import hata.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 3 | Eray Göğebakan | 250053431");
        System.out.println();

        EvYoneticisi evYoneticisi = new EvYoneticisi();

        // 2. Her türden en az bir, toplam 6 cihaz (güç toplamı 5505 W > 3500 W)
        AkilliLamba salonLambasi = new AkilliLamba("AE-0001", "Salon Lambası", 60); // Kısa yapıcı
        AkilliLamba mutfakLambasi = new AkilliLamba("AE-0002", "Mutfak Lambası", "Mutfak", 45);
        Klima salonKlimasi = new Klima("AE-0010", "Klima", "Salon", 1500);
        CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-0020", "Çamaşır Makinesi", "Banyo", 1200);
        Firin firin = new Firin("AE-0030", "Fırın", "Mutfak", 1800);
        Klima yatakOdasiKlimasi = new Klima("AE-0040", "Yatak Odası Kliması", "Yatak Odası", 900);

        Cihaz[] eklenecekCihazlar = {
                salonLambasi,
                mutfakLambasi,
                salonKlimasi,
                camasirMakinesi,
                firin,
                yatakOdasiKlimasi
        };

        for (Cihaz cihaz : eklenecekCihazlar) {
            try {
                evYoneticisi.cihazEkle(cihaz);
            } catch (IllegalArgumentException hata) {
                System.out.println("Ekleme hatası: " + hata.getMessage());
            }
        }
        System.out.println("Oluşturulan toplam cihaz sayısı: " + Cihaz.getOlusturulanCihazSayisi());

        // Zamanlayıcı varsayılan metot kontrolü
        System.out.println("Çamaşır makinesi zamanlayıcı: " + camasirMakinesi.zamanlayiciDurumu());
        try {
            camasirMakinesi.zamanla(45);
            System.out.println("Çamaşır makinesi zamanlayıcı (güncel): " + camasirMakinesi.zamanlayiciDurumu());
        } catch (GecersizDegerException hata) {
            System.out.println("Zamanlama hatası: " + hata.getMessage());
        }
        System.out.println();

        // 3. Aynı seri numaralı ikinci cihazı ekleme, == ve equals testi
        AkilliLamba kopyaLamba = new AkilliLamba("AE-0001", "Yedek Lamba", "Koridor", 30);
        System.out.println("Aynı seri numaralı iki nesne için == sonucu: " + (salonLambasi == kopyaLamba));
        System.out.println("Aynı seri numaralı iki nesne için equals sonucu: " + salonLambasi.equals(kopyaLamba));
        try {
            evYoneticisi.cihazEkle(kopyaLamba);
        } catch (IllegalArgumentException hata) {
            System.out.println("Yakalanan ekleme hatası: " + hata.getMessage());
        }
        System.out.println();

        // 4. Cihazları sırayla açma ve aşırı yük kontrolü
        System.out.println("--- Cihazları Açma ---");
        String[] seriNumaralari = {"AE-0001", "AE-0002", "AE-0010", "AE-0020", "AE-0030", "AE-0040"};
        for (String seriNo : seriNumaralari) {
            try {
                evYoneticisi.cihazAc(seriNo);
                System.out.println(seriNo + " açıldı. Toplam açık güç: "
                        + evYoneticisi.acikCihazlarinToplamGucu() + " W");
            } catch (AsiriYukException hata) {
                System.out.println("Aşırı yük hatası: " + hata.getMessage());
            } catch (IllegalArgumentException hata) {
                System.out.println("Cihaz açma hatası: " + hata.getMessage());
            }
        }
        System.out.println();

        // 5. Klimayı kapatıp sıcaklık ayarlama (try-catch-finally), ardından açıp tekrar deneme
        System.out.println("--- Klima Sıcaklık Testi (Kapalı) ---");
        salonKlimasi.kapat();
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " °C");
        } catch (CihazKapaliException hata) {
            System.out.println("Kapalı cihaz hatası: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }

        System.out.println("--- Klima Sıcaklık Testi (Açık) ---");
        salonKlimasi.ac();
        try {
            salonKlimasi.sicaklikAyarla(22);
            System.out.println("Klima sıcaklığı ayarlandı: " + salonKlimasi.getSicaklik() + " °C");
        } catch (CihazKapaliException hata) {
            System.out.println("Kapalı cihaz hatası: " + hata.getMessage());
        } finally {
            System.out.println("İşlem günlüğe yazıldı.");
        }
        System.out.println();

        // 6. Geçersiz parlaklık değeri verme
        System.out.println("--- Geçersiz Parlaklık Testi ---");
        try {
            salonLambasi.setParlaklik(150);
        } catch (GecersizDegerException hata) {
            System.out.println("Geçersiz değer hatası: " + hata.getMessage());
        }
        System.out.println();

        // 7. SicaklikAyarlanabilir dizisiyle tek döngüde sıcaklık ayarlama
        System.out.println("--- SicaklikAyarlanabilir Dizi Testi ---");
        SicaklikAyarlanabilir[] sicaklikCihazlari = {salonKlimasi, firin};
        int[] hedefSicakliklar = {21, 200};
        for (int indeks = 0; indeks < sicaklikCihazlari.length; indeks++) {
            SicaklikAyarlanabilir sicaklikCihazi = sicaklikCihazlari[indeks];
            int hedefDerece = hedefSicakliklar[indeks];
            try {
                sicaklikCihazi.sicaklikAyarla(hedefDerece);
                System.out.println(sicaklikCihazi + " -> Yeni sıcaklık: " + sicaklikCihazi.getSicaklik() + " °C");
            } catch (CihazKapaliException hata) {
                System.out.println("Döngü içinde yakalanan hata: " + hata.getMessage());
            } catch (GecersizDegerException hata) {
                System.out.println("Döngü içinde geçersiz değer: " + hata.getMessage());
            }
        }
        System.out.println();

        // 8. Cihazları güce göre sıralı yazdırma
        System.out.println("--- Güce Göre Sıralı Cihazlar ---");
        evYoneticisi.gucuneGoreSiraliYazdir();

        System.out.println();
        System.out.println("--- Sıcaklığı Ayarlanabilen Cihazlar ---");
        evYoneticisi.sicaklikAyarlanabilenleriYazdir();
    }
}
