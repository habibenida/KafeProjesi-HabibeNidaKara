import java.util.Objects;

public abstract class Urun implements Fiyatlanabilir {
    private final String kod;
    private String ad;
    private double fiyat;

    public Urun(String kod, String ad, double fiyat) {
        if (kod == null || kod.trim().isEmpty()) {
            throw new IllegalArgumentException("Urun kodu bos olamaz!");
        }
        if (ad == null || ad.trim().isEmpty()) {
            throw new IllegalArgumentException("Urun adi bos olamaz!");
        }
        if (fiyat <= 0) {
            throw new IllegalArgumentException("Fiyat 0 veya negatif olamaz!");
        }
        this.kod = kod.trim();
        this.ad = ad.trim();
        this.fiyat = fiyat;
    }

    public String getKod() {
        return kod;
    }

    public String getAd() {
        return ad;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double yeniFiyat) {
        if (yeniFiyat <= 0) {
            throw new IllegalArgumentException("Yeni fiyat 0 veya negatif olamaz!");
        }
        this.fiyat = yeniFiyat;
    }

    public abstract String hazirla();

    @Override
    public double hesaplaFiyat() {
        return fiyat;
    }

    @Override
    public String toString() {
        return "Urun{kod='" + kod + "', ad='" + ad + "', fiyat=" + hesaplaFiyat() + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Urun)) return false;
        Urun diger = (Urun) obj;
        return Objects.equals(this.kod, diger.kod);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kod);
    }
}