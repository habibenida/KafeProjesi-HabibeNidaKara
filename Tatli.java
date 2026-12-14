public class Tatli extends Urun {
    private final boolean glutensizMi;

    public Tatli(String kod, String ad, double fiyat, boolean glutensizMi) {
        super(kod, ad, fiyat);
        this.glutensizMi = glutensizMi;
    }

    @Override
    public double hesaplaFiyat() {
        if (glutensizMi) {
            return getFiyat() * 1.10;
        }
        return getFiyat();
    }

    @Override
    public String hazirla() {
        String ek = glutensizMi ? " (Glutensiz)" : "";
        return "Tatli hazirlaniyor: " + getAd() + ek;
    }
}