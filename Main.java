public class Main {
    public static void main(String[] args) {
        KafeAyarlari ayarlar = KafeAyarlari.getInstance();
        System.out.println("=== " + ayarlar.getKafeAdi() + " ===");

        KafeYonetimi kafe = new KafeYonetimi();
        kafe.bildirimciEkle(new SmsAdaptoru("05551112233"));

        Masa masa1 = new Masa(1);
        kafe.masaEkle(masa1);

        Urun kahve = new Icecek("K01", "Latte", 100.0, 400, false);
        Urun tatli = new Tatli("T01", "Cheesecake", 150.0, true);

        try {
            kafe.masaAc(1);
            kafe.siparisVer(1, kahve);
            kafe.siparisVer(1, tatli);

            System.out.println("Masa durumu: " + masa1);
            String fis = kafe.hesapKapat(1, new OgrenciKartOdeme());
            System.out.println("Odeme sonucu: " + fis);

            // Hata senaryosu: bos masaya siparis eklemeye calisalim
            kafe.siparisVer(1, kahve);
        } catch (KafeHatasi | IllegalArgumentException e) {
            System.out.println("Hata yakalandi: " + e.getMessage());
        } finally {
            System.out.println("Program akisi tamamlandi.");
        }
    }
}