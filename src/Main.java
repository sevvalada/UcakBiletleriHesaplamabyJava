import  java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int mesafe,yas,yolculukTipi;
        double mesafeUcreti=0.10;
        System.out.println("Mesafeyi giriniz:");
        mesafe=scan.nextInt();
        System.out.println("Yolculuk Tipi giriniz: 1=>Tekyön,2=>Çift YöN");
        yolculukTipi=scan.nextInt();
        System.out.println("Yasınızı Giriniz");
        yas=scan.nextInt();

        double MesafeFiyat = mesafe * mesafeUcreti;
        double ToplamFiyat = MesafeFiyat;
        double tempIndirimTutari = 0.0;


        if (mesafe <= 0 || yas <= 0 || (yolculukTipi != 1 && yolculukTipi != 2)) {
            System.out.println("Hatalı Veri Girdiniz !");
        }


        if(yolculukTipi==1 || yolculukTipi==2) {

            if (yolculukTipi == 2) {
                ToplamFiyat = ToplamFiyat * 2.0;
                tempIndirimTutari = ToplamFiyat * 0.20; // Gidiş-Dönüş indirimi
                ToplamFiyat = ToplamFiyat - tempIndirimTutari; // Fiyatı GÜNCELLE

                System.out.println("Gidiş-dönüş Seçtiğiniz için %20 indirim uygulandı. Yeni Fiyat:" + ToplamFiyat);
            }
            else {
                System.out.println("Yolculuk tipinden indirim sağlanmamıştır. Fiyat:" + ToplamFiyat); // ToplamFiyat = MesafeFiyat
            }
        }
        else
        {
            System.out.println("Hatalı Veri Girdiniz !");
        }


        if(yas>0){
            if(yas<12){
                tempIndirimTutari = ToplamFiyat * 0.50;
                ToplamFiyat = ToplamFiyat - tempIndirimTutari;
                System.out.println("Yaşınız 12'den Küçük Olduğu İçin %50 indirim uygulandı. Güncel Fiyat: "+ToplamFiyat);

            }else if(yas>=12 && yas<=24){
                tempIndirimTutari = ToplamFiyat * 0.10;
                ToplamFiyat = ToplamFiyat - tempIndirimTutari;
                System.out.println("Yaşınız 12-24 Arasında olduğu İçin %10 indirim uygulandı. Güncel Fiyat: "+ ToplamFiyat);

            }else if(yas>65)
            {
                tempIndirimTutari = ToplamFiyat * 0.30;
                ToplamFiyat = ToplamFiyat - tempIndirimTutari;
                System.out.println("Yaşınız 65'ten Büyük olduğu İçin %30 indirim uygulandı. Güncel Fiyat: "+ToplamFiyat);

            } else {
                System.out.println("Yaşınız için ek indirim uygulanmadı. Güncel Fiyat: "+ToplamFiyat);
            }

        }
        else
        {

            System.out.println("Hatalı Veri Girdiniz !");

        }


        System.out.println("\n--- Nihai Bilet Fiyatı ---");
        System.out.println("Ödemeniz Gereken Toplam Tutar: " + ToplamFiyat);

    }
}