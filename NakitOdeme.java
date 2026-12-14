public class NakitOdeme implements OdemeYontemi {
    @Override
    public String ode(double tutar) {
        if (tutar <= 0) {
            throw new IllegalArgumentException("Odeme tutari 0'dan buyuk olmali!");
        }
        return tutar + " TL nakit odendi.";
    }
}