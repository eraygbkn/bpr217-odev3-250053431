package cihaz;

import hata.GecersizDegerException;
import java.util.Objects;

public abstract class Cihaz implements Comparable<Cihaz> {
    public static final int AZAMI_TOPLAM_GUC = 3500;
    private static int olusturulanCihazSayisi = 0;

    private final String seriNo;
    private String ad;
    private String oda;
    private int gucWatt;
    private boolean acik;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(seriNo)) {
            throw new GecersizDegerException(
                    seriNo + " " + ad + ": Seri numarası AE-XXXX biçiminde olmalıdır."
            );
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(
                    seriNo + " " + ad + ": " + gucWatt + " W geçersiz, aralık 1-3000 W."
            );
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false;
        olusturulanCihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private boolean seriNoGecerliMi(String kontrolEdilecekSeriNo) {
        if (kontrolEdilecekSeriNo == null || kontrolEdilecekSeriNo.length() != 7) {
            return false;
        }
        if (!kontrolEdilecekSeriNo.startsWith("AE-")) {
            return false;
        }
        for (int indeks = 3; indeks < 7; indeks++) {
            if (!Character.isDigit(kontrolEdilecekSeriNo.charAt(indeks))) {
                return false;
            }
        }
        return true;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean acikMi() {
        return acik;
    }

    public static int getOlusturulanCihazSayisi() {
        return olusturulanCihazSayisi;
    }

    public void ac() {
        this.acik = true;
    }

    public void kapat() {
        this.acik = false;
    }

    @Override
    public boolean equals(Object digerNesne) {
        if (this == digerNesne) {
            return true;
        }
        if (!(digerNesne instanceof Cihaz)) {
            return false;
        }
        Cihaz digerCihaz = (Cihaz) digerNesne;
        return Objects.equals(this.seriNo, digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seriNo);
    }

    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }

    @Override
    public String toString() {
        String durumMetni = acik ? "Açık" : "Kapalı";
        return seriNo + " | " + ad + " | " + oda + " | " + gucWatt + " W | " + durumMetni;
    }
}
