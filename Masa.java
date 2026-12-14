import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Masa {
    private final int masaNo;
    private MasaDurumu durum;
    private final List<Urun> siparisler = new ArrayList<>();

    public Masa(int masaNo) {
        if (masaNo <= 0) {
            throw new IllegalArgumentException("Masa numarasi 0'dan buyuk olmali!");
        }
        this.masaNo = masaNo;
        this.durum = MasaDurumu.BOS;
    }

    public int getMasaNo() {
        return masaNo;
    }

    public MasaDurumu getDurum() {
        return durum;
    }

    public void masaAc() throws KafeHatasi {
        if (durum == MasaDurumu.DOLU) {
            throw new KafeHatasi("Masa " + masaNo + " zaten acik!");
        }
        this.durum = MasaDurumu.DOLU;
    }

    public void siparisEkle(Urun urun) throws KafeHatasi {
        if (urun == null) {
            throw new IllegalArgumentException("Urun bos olamaz!");
        }
        if (durum != MasaDurumu.DOLU) {
            throw new KafeHatasi("Masa " + masaNo + " acik degil, siparis eklenemez!");
        }
        siparisler.add(urun);
    }

    public double toplamHesap() {
        double toplam = 0;
        for (Urun u : siparisler) {
            toplam += u.hesaplaFiyat();
        }
        return toplam;
    }

    public void hesabiKapat() {
        siparisler.clear();
        this.durum = MasaDurumu.BOS;
    }

    @Override
    public String toString() {
        return "Masa{no=" + masaNo + ", durum=" + durum + ", toplam=" + toplamHesap() + "}";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Masa)) return false;
        Masa diger = (Masa) obj;
        return this.masaNo == diger.masaNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(masaNo);
    }
}