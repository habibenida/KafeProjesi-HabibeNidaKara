Projenin amacı ve akışı: Kafe masalarının açılıp kapanmasını, içecek ve tatlı siparişlerinin eklenmesini, toplam hesabın çıkarılmasını ve ödeme alınıp masanın kapatılmasını yöneten bir sistem. Açık olmayan masaya sipariş girmeyi veya hatalı akışları engelliyor.

Kalıtım ve arayüzler: Urun soyut sınıfı (abstract) ortak alanları ve hazırlama/fiyat mantığını topluyor; Icecek ve Tatli buradan türeyip kendi kurallarına göre çalışıyor. Ödeme (OdemeYontemi), fiyatlama (Fiyatlanabilir) ve bildirim (BildirimGonderici) tarafında arayüzler kullanarak farklı seçenekleri birbirine bağladım.

Tasarım ve hata yönetimi: Ayarları tek merkezden tutmak için KafeAyarlari, bildirimleri sadeleştirmek için SmsAdaptoru ve hatalı durumları kontrollü yakalamak için KafeHatasi / istisna kontrolleri yer alıyor.

Dokümantasyon ve teslim: SRS.md ile sistemin amacını ve gereksinimlerini özetledim, UML diyagramıyla sınıf ilişkilerini ve çoklukları (1, *) görselleştirdim, tüm kodları da derleyip test ederek GitHub'a yükledim.
