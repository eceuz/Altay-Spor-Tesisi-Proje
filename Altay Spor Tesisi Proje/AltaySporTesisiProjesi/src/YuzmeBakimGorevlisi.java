
import java.util.Scanner;

public class YuzmeBakimGorevlisi extends BakimGorevlileri{

    public YuzmeBakimGorevlisi(int gunlukCalismaSaati, double saatlikUcret, double maas, double mesaiUcreti, int mesaiCalismaSuresi) {
        super(gunlukCalismaSaati, saatlikUcret, maas, mesaiUcreti, mesaiCalismaSuresi);
    }
    
    public void haftalikGorevliMaasGiderleri(){
        final double saatlikUcret = 125;
        final double mesaiUcreti = 100;
        double mesaiHesaplama = 0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Bu hafta kac tane bakim gorevlisi calisti: ");
        int calisanYuzmeBakimGorevlisiSayisi = scanner.nextInt();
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
        
        double maas = (calisanYuzmeBakimGorevlisiSayisi * gunlukCalismaSaati * saatlikUcret* 6 ) + mesaiHesaplama;
         System.out.println("Haftalik Yuzme Bakim Gorevlisi Giderleri: "+maas);
         System.out.println();
    }
    
    public void pompaSistemiKontrolEt(){
        try{
            System.out.println("Pompa sistemi kontrol ediliyor...");
            Thread.sleep(2000);
            System.out.println("Pompa sisteminde ariza bulunmamaktadir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void suKalitesiKontrolEt(){
        try{
            System.out.println("Su numunesi kontrol raporlari hazirlaniyor...");
            Thread.sleep(2000);
            System.out.println("Su kalitesinde bir sorun yoktur...");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void havuzTemizligiKontrolEt(){
        try{
            System.out.println("Havuz bakimi icin gorevlisi ile iletisim kuruluyor...");
            Thread.sleep(2000);
            System.out.println("Havuz henuz temizlenmemistir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
     
    public void suMiktariKontrolEt(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Havuzda ki su miktarini giriniz(m^3): ");
        int su_miktari = scanner.nextInt();
        scanner.nextLine();
        
        if(su_miktari < 2250){
            System.out.print("Su miktarinin arttirilmasi gerekiyor \nSu miktari arttirilsin mi(evet/hayir)");
            String su_seviyesi = scanner.nextLine();
            System.out.println("");
            if(su_seviyesi.equalsIgnoreCase("evet")){
                try{
                System.out.println("Su seviyesini arttirmak icin pompa sistemleri calistiriliyor, lutfen bekleyiniz...");
                Thread.sleep(2000);
                System.out.println("Pompa sistemleri calistirilmistir.");
                System.out.println();
                }
                catch(InterruptedException e){
                    System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
                }
            }
            else if(su_seviyesi.equalsIgnoreCase("hayir")){
                System.out.println("Seciminiz sisteme kayit ediliyor.");
                System.out.println();
            }
            else{
                System.out.println("Yanlis secim yaptiniz.");
            }
        }
        else{
            System.out.println("Su miktari yeterli seviyededir.");
        }
    }
    
    
    
}
