Kafe Yönetim Sistemi
Masaların açılıp kapanması, sipariş eklenmesi, hesap alma ve bildirim akışını kapsıyor.
Dosyalar
Kodlar Main.java üzerinden çalıştırılıyor; Urun, Icecek, Tatli, Fiyatlanabilir, Masa, MasaDurumu, OdemeYontemi, NakitOdeme, OgrenciKartOdeme, BildirimGonderici, SmsAdaptoru, KafeAyarlari, KafeYonetimi ve KafeHatasi sınıflarından oluşuyor. Gereksinim dokümanı SRS.md ve sınıf diyagramı görseli de repoda bulunuyor.
Örnek çalıştırma senaryosu
Main çalıştırılınca KafeAyarlari üzerinden kafe adı alınıyor, KafeYonetimi açılıyor ve masalarla SmsAdaptoru sisteme ekleniyor. Masa 1 açılınca durumu BOS yerine DOLU oluyor ve bildirim gidiyor. Bu masaya Icecek ve Tatli siparişleri eklenip fiyatları hesaplanıyor. Ardından hesap kapatılırken OgrenciKartOdeme veya NakitOdeme ile ödeme alınıyor ve Masa 1 tekrar BOS duruma dönüyor. Kapalı bir masaya sipariş girilmeye çalışıldığında ise KafeHatasi çalışıyor.

Çalıştırma:
javac *.java
java Main
