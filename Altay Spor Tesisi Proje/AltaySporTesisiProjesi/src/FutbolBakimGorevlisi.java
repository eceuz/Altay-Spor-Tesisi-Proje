
import java.util.Scanner;

public class FutbolBakimGorevlisi extends BakimGorevlileri{
    
    public FutbolBakimGorevlisi(int gunlukCalismaSaati, double saatlikUcret, double maas, double mesaiUcreti, int mesaiCalismaSuresi){
        super(gunlukCalismaSaati, saatlikUcret, maas, mesaiUcreti, mesaiCalismaSuresi);
    }
    
     public void haftalikGorevliMaasGiderleri(){
        final double saatlikUcret = 225;
        final double mesaiUcreti = 83;
        double mesaiHesaplama = 0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Bu hafta kac tane bakim gorevlisi calisti: ");
        int calisanKartingBakimGorevlisiSayisi = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Bakim gorevlileri bu hafta, gunde kac saat calisti: ");
        int gunlukCalismaSaati = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Mesaiye kalan bakim gorevlisi varmiydi(evet/hayir): ");
        String cevap = scanner.nextLine();
        
        if(cevap.equalsIgnoreCase("evet")){
            System.out.print("Kac gun mesaiye kaldilar: ");
            int mesaiGun = scanner.nextInt();
            
            System.out.print("Kac tane gorevli mesaiye kaldi: ");
            int mesaiyaKalanGorevliSayisi = scanner.nextInt();

            System.out.print("Kac saat mesaide calistilar: ");
            int mesaiCalismaSuresi = scanner.nextInt();
            
            mesaiHesaplama = (mesaiUcreti * mesaiCalismaSuresi * mesaiyaKalanGorevliSayisi * mesaiGun);
        }
        else if(cevap.equalsIgnoreCase("hayir")){
            System.out.println("Mesaiye Kalan gorevli olmadigindan mesai ucretleri hesaplanmayacaktir.");
        }
        else{
            System.out.println("Yanlis secim yaptiniz: ");
        }
        
        double maas = (calisanKartingBakimGorevlisiSayisi * gunlukCalismaSaati * saatlikUcret* 6 ) + mesaiHesaplama;
         System.out.println("Haftalik Futbol Bakim Gorevlisi Giderleri: "+maas);
         System.out.println();
    }
     
     
     public void kaleDirekleriKontrolEt(){
         try{
             System.out.println("Kale direklerinin kontrolune bakiliyor, lutfen bekleyiniz...");
             Thread.sleep(3000);
             System.out.println("Kale direkleri kontrolleri gerceklestirilmis ve bir sorun bulunamamistir");
             System.out.println();
         }
         catch(InterruptedException e){
             System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
         }
        }
     
     
     public void kornerDiregiKontrolEt(){
            try{
                System.out.println("Korner direklerinin kontrolune bakiliyor, lutfen bekleyiniz...");
                Thread.sleep(3000);
                System.out.println("Korner direkleri kontrolleri gerceklestirilmis ve bir sorun bulunamamistir");
                System.out.println();
            }
            catch(InterruptedException e){
                System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
            }
        }
     
      public void cimUzunluguKontrolEt(){
          try{
              System.out.println("Gorevli ile iletisime geciliyor, lutfen bekleyiniz...");
              Thread.sleep(3000);
              System.out.println("Cimlerin uzunluklari ideal durumdadir, saha mac icin hazir durumda");
              System.out.println();
          }
          catch(InterruptedException e){
              System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
          }
        }
      
      public void cimCizgileriKontrolEt(){
          try{
            System.out.println("Gorevli ile iletisime geciliyor, lutfen bekleyiniz...");
            Thread.sleep(3000);
            System.out.println("Cimlerin cizgileri ideal durumdadir, saha mac icin hazir durumda");
            System.out.println();
          }
          catch(InterruptedException e){
              System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
          }
    }
      
}
