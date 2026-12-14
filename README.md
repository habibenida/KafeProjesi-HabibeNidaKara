Kafe Yönetim Sistemi

Nesne yönelimli programlama prensipleriyle geliştirilmiş Java kafe otomasyon uygulamasıdır. Masa durumlarının takibi, sipariş ekleme, hesap kapatma, ödeme alma ve bildirim gönderme süreçlerini kapsar.

Sınıf ve Bileşen Yapısı
- Ürün ve Fiyatlandırma: Urun (soyut sınıf), Icecek, Tatli, Fiyatlanabilir
- Masa ve Yönetim: Masa, MasaDurumu, KafeYonetimi, KafeAyarlari, Main
- Ödeme ve Bildirim: OdemeYontemi, NakitOdeme, OgrenciKartOdeme, BildirimGonderici, SmsAdaptoru
- Hata Yönetimi: KafeHatasi
- Dokümantasyon: SRS.md ve sınıf diyagramı görseli

Örnek Çalıştırma Senaryosu
1. Main üzerinden KafeAyarlari ile kafe bilgileri alınır, KafeYonetimi başlatılır ve sisteme masalar ile SmsAdaptoru eklenir.
2. İlgili masa açılır (BOS durumundan DOLU duruma geçer) ve bildirim gönderilir.
3. Masaya Icecek ve Tatli siparişleri eklenir; her ürün kendi fiyatlandırma ve hazırlama kurallarına göre işlenir.
4. Hesap kapatılırken seçilen ödeme yöntemi (OgrenciKartOdeme veya NakitOdeme) ile ödeme alınır ve masa tekrar BOS duruma getirilir.
5. Kapalı masaya sipariş ekleme gibi geçersiz işlemlerde KafeHatasi ile istisna üretilir.

Derleme ve Çalıştırma
javac *.java
java Main

-Habibe Nida Kara - 030425020 - 
