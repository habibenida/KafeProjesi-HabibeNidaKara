import java.util.ArrayList;
import java.util.List;

// Facade: ana akisin karisik adimlari tek yerden yonetmesi icin
public class KafeYonetimi {
    private final List<Masa> masalar = new ArrayList<>();
    private final List<BildirimGonderici> bildirimciler = new ArrayList<>();

    public void masaEkle(Masa masa) {
        if (masa == null) {
            throw new IllegalArgumentException("Masa bos olamaz!");
        }
        masalar.add(masa);
    }

    public void bildirimciEkle(BildirimGonderici bildirimci) {
        if (bildirimci != null) {
            bildirimciler.add(bildirimci);
        }
    }

    private void haberVer(String mesaj) {
        for (BildirimGonderici b : bildirimciler) {
            b.gonder(mesaj);
        }
    }

    public Masa masaBul(int masaNo) throws KafeHatasi {
        for (Masa m : masalar) {
            if (m.getMasaNo() == masaNo) {
                return m;
            }
        }
        throw new KafeHatasi("Masa " + masaNo + " bulunamadi!");
    }

    public void masaAc(int masaNo) throws KafeHatasi {
        Masa m = masaBul(masaNo);
        m.masaAc();
        haberVer("Masa " + masaNo + " acildi.");
    }

    public void siparisVer(int masaNo, Urun urun) throws KafeHatasi {
        Masa m = masaBul(masaNo);
        m.siparisEkle(urun);
        haberVer(urun.hazirla() + " (Masa " + masaNo + ")");
    }

    public String hesapKapat(int masaNo, OdemeYontemi odemeYontemi) throws KafeHatasi {
        if (odemeYontemi == null) {
            throw new IllegalArgumentException("Odeme yontemi secilmeli!");
        }
        Masa m = masaBul(masaNo);
        double toplam = m.toplamHesap();
        String sonuc = odemeYontemi.ode(toplam);
        m.hesabiKapat();
        haberVer("Masa " + masaNo + " hesabi kapandi. " + sonuc);
        return sonuc;
    }
}