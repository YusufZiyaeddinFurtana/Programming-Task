Everybot 2026

Shooter’ın görevi

Shooter 2026 Rebuilt oyununda fuel toplarını hub’a göndererek robotun puan kazanmasını sağlayan mekanizmadır

Çalışma mantığı

İki motor atıcı makaraları döndürür, makaralar hızlandıktan sonra feeder topu bu makaralara doğru besler, makaralar topu hub’a gönderir.

Kullanım senaryoları

Teleop: Sürücü hub’a hizalandıktan sonra bir kumanda tuşuyla atış komutunu başlatabilir.

Otonom: Robot atış konumuna ulaştığında bir otonom komut önce makaraları çalıştırıp ardından topu besleyeilbilir.
 
İncelediğim takım kodları

Her iki takım da topu ileri beslemeye başlamadan önce atıcı makaraları hızlandırıyor. Ama atışa hazır olma durumunu farklı belirlemişler. Team 118 sabit bir bekleme süresi kullanırken FRC 10000 ise ölçülen devir hedef rpm’e yeterince yaklaşınca beslemeyi başlatıyor.

Benim subsystem’im Team 118 örneğindeki gibi motor çıkışını
yüzde olarak ayarlıyor.
