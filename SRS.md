Kampüs Kafe Yönetim Sistemi

Projenin Amacı

Bu proje, bir kafedeki masaların açılıp kapanmasını, içecek ve tatlı siparişlerinin eklenmesini, toplam tutarın hesaplanmasını ve farklı ödeme yöntemleriyle hesabın kapatılmasını temel nesne yönelimli programlama kurallarıyla yönetmek için hazırlandı.



Temel Özellikler

\- Ürün ve Fiyat Hesaplama: İçecek (boyut ve sıcak/soğuk bilgisi) ve tatlı (glutensiz seçeneği) ürünlerinin kendi kurallarına göre fiyatının hesaplanması.

\- Masa Yönetimi: Masaların BOS, DOLU, REZERVE durumlarının kontrol edilmesi, kapalı veya uygun olmayan masalarda hatalı işlemlerin engellenmesi.

\- Sipariş ve Hesap Kapatma: Açık masaya ürün ekleme, toplam hesabı çıkarma, nakit veya öğrenci kartı (%15 indirim) ile ödeme alma ve masayı sıfırlama.

\- Bildirim Gönderimi: Masa açma, sipariş ve hesap kapatma adımlarında kayıtlı bildirimcilere mesaj gönderme.



Tasarım ve Hata Yönetimi Notları

\- Değişmez alanlarda private final, ortak ürün yapısında abstract sınıf (Urun) ve arayüzler (Fiyatlanabilir, OdemeYontemi, BildirimGonderici) kullanıldı.

\- Hatalı giriş ve geçersiz masa işlemlerinde IllegalArgumentException ve KafeHatasi ile kontrollü hata yönetimi sağlandı.



Habibe Nida Kara-030425020

