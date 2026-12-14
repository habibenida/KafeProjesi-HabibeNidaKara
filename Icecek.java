public class Icecek extends Urun {
    private final int boyutMl;
    private final boolean sogukMu;

    public Icecek(String kod, String ad, double fiyat, int boyutMl, boolean sogukMu) {
        super(kod, ad, fiyat);
        if (boyutMl <= 0) {
            throw new IllegalArgumentException("Boyut (ml) pozitif olmali!");
        }
        this.boyutMl = boyutMl;
        this.sogukMu = sogukMu;
    }

    @Override
    public double hesaplaFiyat() {
        if (boyutMl >= 400) {
            return getFiyat() * 1.15;
        }
        return getFiyat();
    }

    @Override
    public String hazirla() {
        String tur = sogukMu ? "Soguk" : "Sicak";
        return tur + " icecek hazirlaniyor: " + getAd() + " (" + boyutMl + " ml)";
    }
}