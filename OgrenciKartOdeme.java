public class OgrenciKartOdeme implements OdemeYontemi {
    @Override
    public String ode(double tutar) {
        if (tutar <= 0) {
            throw new IllegalArgumentException("Odeme tutari 0'dan buyuk olmali!");
        }
        double indirimliTutar = tutar * 0.85; // %15 ogrenci indirimi
        return indirimliTutar + " TL ogrenci karti (%15 indirimli) ile odendi.";
    }
}