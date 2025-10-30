public class Main {
    public static void main(String[] args) {
        int fiyat = 1000;
        IndirimHesapla hesaplatest = new IndirimHesapla();
        System.out.println("Ürünün Normal Fiyatı: " + fiyat);
        System.out.println("Öğrenci İndirimi Sonrası Fiyat: " + hesaplatest.hesapla(new OgrenciIndirim(), fiyat));
        System.out.println("Emekli İndirimi Sonrası Fiyat: " + hesaplatest.hesapla(new EmekliIndirim(), fiyat));

    }
}

/* Open/Closed Principle yani Açık/Kapalı İlkesi : Bu ilkeye göre classlar geliştirmeye açık, değişikliğe kapalı olmalıdır.
Mevcut olan bir classın mevcut yapısını bozmak veya değişiklik yapmak yerine arayüz üzerinden yeni bir class ekleyerek aynı özelliği taşıyan yeni classlar üretmek gerekir.
Yeni bir özellik ekleyeceğimiz zaman hazır kodu ellememize gerek olmadan yeni kod yazarak ekleyebiliriz.
 */