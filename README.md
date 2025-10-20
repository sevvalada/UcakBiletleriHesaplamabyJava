# ✈️ Uçak Bileti Fiyatı Hesaplama Programı (Java)

Bu proje, Patika.dev Java101 eğitiminde yer alan, kullanıcıdan alınan mesafe, yaş ve yolculuk tipine göre bilet fiyatını hesaplayan ve koşullu indirimleri uygulayan bir konsol uygulamasıdır.

## Proje Kuralları ve Amaç

Programın temel amacı, Java'da temel aritmetik işlemler, değişkenler, kullanıcıdan veri alma (`Scanner`) ve çoklu koşullu ifadeleri (`if-else if-else`) kullanarak bir fiyat hesaplama algoritması oluşturmaktır.

### Hesaplama Koşulları:

1.  **Birim Fiyat:** Mesafe başına ücret **0,10 TL / km**'dir.
2.  **Veri Kontrolü:** Mesafe, yaş pozitif olmalı; yolculuk tipi 1 (Tek Yön) veya 2 (Gidiş-Dönüş) olmalıdır. Geçersiz veri girildiğinde **"Hatalı Veri Girdiniz !"** uyarısı verilir.

### İndirim Uygulamaları:

| Koşul | İndirim Oranı |
| :--- | :--- |
| **Yaş < 12** | Bilet fiyatı üzerinden **%50** indirim. |
| **12 ≤ Yaş ≤ 24** | Bilet fiyatı üzerinden **%10** indirim. |
| **Yaş ≥ 65** | Bilet fiyatı üzerinden **%30** indirim. |
| **Yolculuk Tipi: Gidiş Dönüş (2)** | Yaş indirimi uygulandıktan sonraki fiyata **%20** indirim uygulanır ve sonuç `* 2` ile çarpılır. |

---
