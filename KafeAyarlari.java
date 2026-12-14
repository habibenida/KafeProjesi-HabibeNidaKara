public class KafeAyarlari {
    private static KafeAyarlari tekNesne;
    private final String kafeAdi = "Kampus Kafe";

    private KafeAyarlari() {
    }

    public static KafeAyarlari getInstance() {
        if (tekNesne == null) {
            tekNesne = new KafeAyarlari();
        }
        return tekNesne;
    }

    public String getKafeAdi() {
        return kafeAdi;
    }
}