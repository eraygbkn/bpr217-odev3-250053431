package cihaz;

import hata.AsiriYukException;
import java.util.Arrays;

public class EvYoneticisi {
    private Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        this.cihazlar = new Cihaz[20];
        this.cihazSayisi = 0;
    }

    public void cihazEkle(Cihaz eklenecekCihaz) {
        if (eklenecekCihaz == null) {
            throw new IllegalArgumentException("Eklenecek cihaz boş (null) olamaz.");
        }
        if (cihazSayisi >= cihazlar.length) {
            throw new IllegalArgumentException("Cihaz listesi dolu; en fazla 20 cihaz eklenebilir.");
        }
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].equals(eklenecekCihaz)) {
                throw new IllegalArgumentException(
                        "Aynı seri numaralı cihaz zaten ekli: " + eklenecekCihaz.getSeriNo()
                );
            }
        }
        cihazlar[cihazSayisi] = eklenecekCihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz bulunanCihaz = cihazBul(seriNo);
        if (bulunanCihaz == null) {
            throw new IllegalArgumentException("Cihaz bulunamadı: " + seriNo);
        }
        if (bulunanCihaz.acikMi()) {
            return;
        }
        int yeniToplamGuc = acikCihazlarinToplamGucu() + bulunanCihaz.getGucWatt();
        if (yeniToplamGuc > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(
                    bulunanCihaz.getSeriNo() + " " + bulunanCihaz.getAd()
                            + " açılamadı: Toplam güç " + yeniToplamGuc + " W olacak, sınır "
                            + Cihaz.AZAMI_TOPLAM_GUC + " W."
            );
        }
        bulunanCihaz.ac();
    }

    private Cihaz cihazBul(String seriNo) {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].getSeriNo().equals(seriNo)) {
                return cihazlar[indeks];
            }
        }
        return null;
    }

    public int acikCihazlarinToplamGucu() {
        int toplamGuc = 0;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].acikMi()) {
                toplamGuc += cihazlar[indeks].getGucWatt();
            }
        }
        return toplamGuc;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] kopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(kopya);
        for (Cihaz cihaz : kopya) {
            System.out.println(cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks] instanceof SicaklikAyarlanabilir) {
                System.out.println(cihazlar[indeks]);
            }
        }
    }
}
