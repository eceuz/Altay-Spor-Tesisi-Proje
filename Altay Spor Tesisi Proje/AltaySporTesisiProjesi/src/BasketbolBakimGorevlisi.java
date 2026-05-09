
import java.util.Scanner;

public class BasketbolBakimGorevlisi extends BakimGorevlileri{

    public BasketbolBakimGorevlisi(int gunlukCalismaSaati, double saatlikUcret, double maas, double mesaiUcreti, int mesaiCalismaSuresi) {
        super(gunlukCalismaSaati, saatlikUcret, maas, mesaiUcreti, mesaiCalismaSuresi);
    }
    
    public void haftalikGorevliMaasGiderleri(){
        final double saatlikUcret = 125;
        final double mesaiUcreti = 100;
        double mesaiHesaplama = 0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Bu hafta kac tane bakim gorevlisi calisti: ");
        int calisanBasketbolBakimGorevlisiSayisi = scanner.nextInt();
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
        
        double maas = (calisanBasketbolBakimGorevlisiSayisi * gunlukCalismaSaati * saatlikUcret* 6 ) + mesaiHesaplama;
         System.out.println("Haftalik Basketbol Bakim Gorevlisi Giderleri: "+maas);
         System.out.println();
    }
    
    public void fileSaglamligiKontrolEt(){
        try{
            System.out.println("File saglamligi kontrol ediliyor...");
            Thread.sleep(2000);
            System.out.println("Filelerde yirtik ve hasar bulunmamaktadir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void potaSaglamligiKontrolEt(){
        try{
            System.out.println("Pota saglamligi kontrol ediliyor...");
            Thread.sleep(2000);
            System.out.println("Pota demirinde ve caminda hasar bulunmamaktadir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void sahaZeminKontrolEt(){
        try{
            System.out.println("Saha zemini kontrol raporu hazirlaniyor...");
            Thread.sleep(2000);
            System.out.println("Saha zemini uygun sartlardadir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void sahaCizgileriKontrolEt(){
        try{
            System.out.println("Saha cizgileri kontrol raporu hazirlaniyor...");
            Thread.sleep(2000);
            System.out.println("Saha cizgileri mac icin uygun sartlardadir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
}
