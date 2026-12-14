public interface Fiyatlanabilir {
    double hesaplaFiyat();

    default String fiyatYazisi() {
        return hesaplaFiyat() + " TL";
    }
}