
import java.util.Scanner;

public class KartingBakimGorevlisi extends BakimGorevlileri{
    
    public KartingBakimGorevlisi(int gunlukCalismaSaati, double saatlikUcret, double maas, double mesaiUcreti, int mesaiCalismaSuresi){
        super(gunlukCalismaSaati,saatlikUcret,maas,mesaiUcreti,mesaiCalismaSuresi);
    }
    
    public void haftalikGorevliMaasGiderleri(){
        final double saatlikUcret = 175;
        final double mesaiUcreti = 75;
        double mesaiHesaplama = 0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Bu hafta kac tane bakim gorevlisi calisti: ");
        int calisanFutbolBakimGorevlisiSayisi = scanner.nextInt();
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
        
        double maas = (calisanFutbolBakimGorevlisiSayisi * gunlukCalismaSaati * saatlikUcret* 6 ) + mesaiHesaplama;
         System.out.println("Haftalik Karting Bakim Gorevlisi Giderleri: "+maas);
         System.out.println();
    }
    
    public void aracMotorKontrolEt(){
        try{
            System.out.println("Gorevli ile iletisime geciliyor, lutfen bekleyiniz...");
            Thread.sleep(3000);
            System.out.println("Arac motorlari kontrol edilmis ve bir ariza kaydi bulunmamistir.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void asfaltKontrolEt(){
        try{
            System.out.println("Asfalt numunesinin raporlari hazirlaniyor, lutfen bekleyiniz.");
            Thread.sleep(3000);
            System.out.println("Asfaltda ki ufak catlaklar icin bir kayit olusturulmustur, yaris icin tehlike arz etmez.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void ekipmanKontrolEt(){
        try{
            System.out.println("Ekipman setlerinden sorumlu gorevlinin raporu hazirlaniyor...");
            Thread.sleep(2000);
            System.out.println("Ekipmanlar eksiksiz ve hasarsiz sekilde tam.");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    public void aracGuvenligiKontrolEt(){
        try{
            System.out.println("Arac kontrolunden sorumlu gorevlinin raporu hazirlaniyor...");
            Thread.sleep(2000);
            System.out.println("3 ve 5 numarali araclarda debriyaj pedali ayari bozuk (aciliyet seviyesi: sari)");
            System.out.println();
        }
        catch(InterruptedException e){
            System.out.println("Bir hata ile karsilasildi: " +e.getMessage());
        }
    }
    
    
    
    
}
