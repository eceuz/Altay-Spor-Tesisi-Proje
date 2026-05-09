import com.fazecast.jSerialComm.SerialPort; // Seri port kütüphanesini dahil ediyoruz
import java.io.InputStream; // Veri okuma için gerekli sınıf
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        TemelPaket temelPaket = new TemelPaket("", "", "", "");
        StandartPaket standartPaket = new StandartPaket("", "", "", "");
        ProPaket proPaket = new ProPaket("", "", "", "");
        
        Antrenorler.FutbolAntrenorleri futbolAntrenorleri = new Antrenorler("", "", "", ""). new FutbolAntrenorleri();
        Antrenorler.BasketbolAntrenorleri basketbolAntrenorleri = new Antrenorler("", "", "", ""). new BasketbolAntrenorleri();
        Antrenorler.YuzmeAntrenorleri yuzmeAntrenorleri = new Antrenorler("", "", "", ""). new YuzmeAntrenorleri();
        Antrenorler.KartingAntrenorleri kartingAntrenorleri = new Antrenorler("", "", "", ""). new KartingAntrenorleri();
        
        FutbolBakimGorevlisi futbolBakimGorevlisi = new FutbolBakimGorevlisi(0,0,0,0,0);
        KartingBakimGorevlisi kartingBakimGorevlisi = new KartingBakimGorevlisi(0,0,0,0,0);
        YuzmeBakimGorevlisi yuzmeBakimGorevlisi = new YuzmeBakimGorevlisi(0,0,0,0,0);
        BasketbolBakimGorevlisi basketbolBakimGorevlisi = new BasketbolBakimGorevlisi(0,0,0,0,0);
        
        Futbol futbol = new Futbol(0,0,0,0,0,0);
        Karting karting = new Karting(0,0,0,0,0,0);
        Yuzme yuzme = new Yuzme(0,0,0,0,0,0);
        Basketbol basketbol = new Basketbol(0,0,0,0,0,0);
        
        RfidKart rfidKart = new RfidKart();
        System.out.println();
        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------------------------------------");
        System.out.println("Altay Spor Tesisi");
        System.out.println("-----------------------------------------");
        while (true){
        String islemler = "Yapmak Istediginiz Islemi Seciniz\n"+
                              "1-Uye Islemleri\n" +
                              "2-Gorevli Islemleri\n"+
                              "3-Spor Tesisi Islemleri\n"+
                              "4-Uye Giris Cikis Kontrolu\n"+
                              "Cikmak Icin q harfine basabilirsiniz\n ";
        
        System.out.println(islemler);
        
        
            System.out.print("Seciminizi giriniz: ");
            String secim = scanner.nextLine();
            System.out.println("");
            
            if(secim.equalsIgnoreCase("q")){
                System.out.println("Programdan cikiliyor.");
                break;
            }
            if(secim.equals("1")){
                while(true){
                    String uyeIslemleri = "Lutfen Uyelik Turu Seciniz: \n"+
                                          "1-Temel Uyelik\n"+
                                          "2-Standart Uyelik\n"+
                                          "3-Pro Uyelik\n"+
                                          "Cikmak Icin q harfine basabilirsiniz\n";
                    
                System.out.println(uyeIslemleri);
                System.out.print("Lutfen Bir Uyelik Islemi Seciniz: ");
                String uyelikSecim = scanner.nextLine();
                System.out.println("");
                
                if(uyelikSecim.equalsIgnoreCase("q")){
                    System.out.println("Programdan Cikiliyor.");
                    break;
                    }
                else if(uyelikSecim.equals("1")){
                    while(true){
                        String temelPaketIslemleri = "Lutfen Temel Paketten Bir Islem Seciniz: \n"+
                                                     "1-Temel Pakette Kayitli Olan Uyeler\n"+
                                                     "2-Temel Pakete Uye Kayit\n"+
                                                     "3-Temel Paketten Uye Silme\n"+
                                                     "4-Temel Paketten Uye Guncelleme\n"+
                                                     "Cikmak Icin q harfine basabilirsiniz\n";
                        
                        System.out.println(temelPaketIslemleri);
                        System.out.print("Lutfen Bir Islem Seciniz: ");
                        String tpSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(tpSecim.equalsIgnoreCase("q")){
                            System.out.println("Temel Paketten Cikiliyor...");
                            System.out.println("");
                            break;
                        }
                        else if(tpSecim.equals("1")){
                            temelPaket.uyeleriGoster();
                            System.out.println("");
                        }
                        else if(tpSecim.equals("2")){
                            temelPaket.uyeEkle();
                            System.out.println("");
                        }
                        else if(tpSecim.equals("3")){
                            while(true){
                                String uyeSilIslemleri = "Lutfen Uye Silden Bir Islem Seciniz: \n"+
                                                     "1-ID ile Uye Silme\n"+
                                                     "2-Ad Soyad ile Uye Silme\n"+
                                                     "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(uyeSilIslemleri);
                                System.out.println("Seciminizi Giriniz: ");
                                String uyeSilSecim = scanner.nextLine();
                                if(uyeSilSecim.equalsIgnoreCase("q")){
                                    System.out.println("Ust menuye aktari1liyorsunuz");
                                    break;
                                }
                                else if(uyeSilSecim.equals("1")){
                                    temelPaket.uyeSil();
                                    System.out.println("");
                                }
                                else if(uyeSilSecim.equals("2")){
                                    System.out.print("Silmek istediginiz uyenin adini giriniz : ");
                                    String ad = scanner.nextLine();

                                    System.out.print("Silmek istediginiz uyenin soyadini giriniz : ");
                                    String soyad = scanner.nextLine();

                                    temelPaket.uyeSil(ad, soyad);
                                    System.out.println("");
                                }
                            }
                            
                        }
                        else if(tpSecim.equals("4")){
                            while(true){
                            String guncellemeIslemleri = "Ne Guncellemek Istediginizi Seciniz: \n"+
                                                         "1-Uye'nin Adi \n"+
                                                         "2-Uye'nin Soyadi \n"+
                                                         "3-Uye'nin Maili \n"+
                                                         "4-Uye'nin Kayit Tarihi \n"+
                                                         "Cikmak icin q harfine basabilirsiniz\n";
                            
                            System.out.println(guncellemeIslemleri);
                            System.out.print("Lutfen Bir Islem Seciniz: ");
                            String tpgSecim = scanner.nextLine();
                            System.out.println("");
                            
                            if(tpgSecim.equalsIgnoreCase("q")){
                                System.out.println("Guncelleme Sayfasindan Cikiliyor...");
                                break;
                            }
                            else if(tpgSecim.equals("1")){
                                temelPaket.uyeGuncelleAd();
                            }
                            else if(tpgSecim.equals("2")){
                                temelPaket.uyeGuncelleSoyad();
                            }
                            else if(tpgSecim.equals("3")){
                                temelPaket.uyeGuncelleMail();
                            }
                            else if(tpgSecim.equals("4")){
                                temelPaket.uyeGuncelleKayitTarihi();
                            }
                            else{
                                System.out.println("Yanlis Bir Deger Girdiniz...");
                            }
                        }
                            
                        }
                        else{
                            System.out.println("Yanlis Bir Deger Girdiniz...");
                        }
                    }
                    }
                
                else if(uyelikSecim.equals("2")){
                    while(true){
                        String standartPaketIslemleri = "Lutfen Standart Paketten Bir Islem Seciniz: \n"+
                                                     "1-Standart Pakette Kayitli Olan Uyeler\n"+
                                                     "2-Standart Pakete Uye Kayit\n"+
                                                     "3-Standart Paketten Uye Silme\n"+
                                                     "4-Standart Paketten Uye Guncelleme\n"+
                                                     "Cikmak Icin q harfine basabilirsiniz\n";
                        System.out.println(standartPaketIslemleri);
                        System.out.print("Lutfen Bir Islem Seciniz: ");
                        String spSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(spSecim.equalsIgnoreCase("q")){
                            System.out.println("Standart Paketten Cikiliyor...");
                            System.out.println("");
                            break;
                        }
                        else if(spSecim.equals("1")){
                            standartPaket.uyeleriGoster();
                            System.out.println("");
                        }
                        else if(spSecim.equals("2")){
                            standartPaket.uyeEkle();
                            System.out.println("");
                        }
                        else if(spSecim.equals("3")){
                            while(true){
                                String uyeSilIslemleri = "Lutfen Uye Silden Bir Islem Seciniz: \n"+
                                                     "1-ID ile Uye Silme\n"+
                                                     "2-Ad Soyad ile Uye Silme\n"+
                                                     "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(uyeSilIslemleri);
                                System.out.println("Seciminizi Giriniz: ");
                                String uyeSilSecim = scanner.nextLine();
                                if(uyeSilSecim.equalsIgnoreCase("q")){
                                    System.out.println("Ust menuye aktari1liyorsunuz");
                                    break;
                                }
                                else if(uyeSilSecim.equals("1")){
                                    standartPaket.uyeSil();
                                    System.out.println("");
                                }
                                else if(uyeSilSecim.equals("2")){
                                    System.out.print("Silmek istediginiz uyenin adini giriniz : ");
                                    String ad = scanner.nextLine();

                                    System.out.print("Silmek istediginiz uyenin soyadini giriniz : ");
                                    String soyad = scanner.nextLine();

                                    standartPaket.uyeSil(ad, soyad);
                                    System.out.println("");
                                }
                            }
                            
                        }
                        else if(spSecim.equals("4")){
                            while(true){
                            String guncallemeIslemleri = "Ne Guncellemek Istediginizi Seciniz: \n"+
                                                         "1-Uye'nin Adi \n"+
                                                         "2-Uye'nin Soyadi \n"+
                                                         "3-Uye'nin Maili \n"+
                                                         "4-Uye'nin Kayit Tarihi \n"+
                                                         "Cikmak icin q harfine basabilirsiniz\n";
                            
                            System.out.println(guncallemeIslemleri);
                            System.out.print("Lutfen Bir Islem Seciniz: ");
                            String spgSecim = scanner.nextLine();
                            System.out.println("");
                            
                            if(spgSecim.equalsIgnoreCase("q")){
                                System.out.println("Guncelleme Sayfasindan Cikiliyor...");
                                break;
                            }
                            else if(spgSecim.equals("1")){
                                standartPaket.uyeGuncelleAd();
                            }
                            else if(spgSecim.equals("2")){
                                standartPaket.uyeGuncelleSoyad();
                            }
                            else if(spgSecim.equals("3")){
                                standartPaket.uyeGuncelleMail();
                            }
                            else if(spgSecim.equals("4")){
                                standartPaket.uyeGuncelleKayitTarihi();
                            }
                            else{
                                System.out.println("Yanlis Bir Deger Girdiniz...");
                            }
                            }
                        }
                        else{
                            System.out.println("Yanlis Bir Deger Girdiniz...");
                        }
                    }
                }
                
                else if(uyelikSecim.equals("3")){
                    while(true){
                        String proPaketIslemleri = "Lutfen Pro Paketten Bir Islem Seciniz: \n"+
                                                     "1-Pro Pakette Kayitli Olan Uyeler\n"+
                                                     "2-Pro Pakete Uye Kayit\n"+
                                                     "3-Pro Paketten Uye Silme\n"+
                                                     "4-Pro Paketten Uye Guncelleme\n"+
                                                     "Cikmak Icin q harfine basabilirsiniz\n";
                        System.out.println(proPaketIslemleri);
                        System.out.print("Lutfen Bir Islem Seciniz: ");
                        String ppSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(ppSecim.equalsIgnoreCase("q")){
                            System.out.println("Pro Paketten Cikiliyor...");
                            System.out.println("");
                            break;
                        }
                        else if(ppSecim.equals("1")){
                            proPaket.uyeleriGoster();
                            System.out.println("");
                        }
                        else if(ppSecim.equals("2")){
                            proPaket.uyeEkle();
                            System.out.println("");
                        }
                        else if(ppSecim.equals("3")){
                            while(true){
                                String uyeSilIslemleri = "Lutfen Uye Silden Bir Islem Seciniz: \n"+
                                                     "1-ID ile Uye Silme\n"+
                                                     "2-Ad Soyad ile Uye Silme\n"+
                                                     "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(uyeSilIslemleri);
                                System.out.println("Seciminizi Giriniz: ");
                                String uyeSilSecim = scanner.nextLine();
                                if(uyeSilSecim.equalsIgnoreCase("q")){
                                    System.out.println("Ust menuye aktari1liyorsunuz");
                                    break;
                                }
                                else if(uyeSilSecim.equals("1")){
                                    proPaket.uyeSil();
                                    System.out.println("");
                                }
                                else if(uyeSilSecim.equals("2")){
                                    System.out.print("Silmek istediginiz uyenin adini giriniz : ");
                                    String ad = scanner.nextLine();

                                    System.out.print("Silmek istediginiz uyenin soyadini giriniz : ");
                                    String soyad = scanner.nextLine();

                                    proPaket.uyeSil(ad, soyad);
                                    System.out.println("");
                                }
                            }
                            
                        }
                        else if(ppSecim.equals("4")){
                            while(true){
                            String guncellemeIslemleri = "Ne Guncellemek Istediginizi Seciniz: \n"+
                                                         "1-Uye'nin Adi \n"+
                                                         "2-Uye'nin Soyadi \n"+
                                                         "3-Uye'nin Maili \n"+
                                                         "4-Uye'nin Kayit Tarihi \n"+
                                                         "Cikmak icin q harfine basabilirsiniz\n";
                            
                            System.out.println(guncellemeIslemleri);
                            System.out.print("Lutfen Bir Islem Seciniz: ");
                            String ppgSecim = scanner.nextLine();
                            System.out.println("");
                            
                            if(ppgSecim.equalsIgnoreCase("q")){
                                System.out.println("Guncelleme Sayfasindan Cikiliyor...");
                                break;
                            }
                            else if(ppgSecim.equals("1")){
                                proPaket.uyeGuncelleAd();
                            }
                            else if(ppgSecim.equals("2")){
                                proPaket.uyeGuncelleSoyad();
                            }
                            else if(ppgSecim.equals("3")){
                                proPaket.uyeGuncelleMail();
                            }
                            else if(ppgSecim.equals("4")){
                                proPaket.uyeGuncelleKayitTarihi();
                            }
                            else{
                                System.out.println("Yanlis Bir Deger Girdiniz...");
                            }
                        }
                            
                        }
                        else{
                            System.out.println("Yanlis Bir Deger Girdiniz...");
                        }
                    }
                }
                else{
                    System.out.println("Yanlis Bir Deger Girdiniz...");
                    }
                }
            }
            
            
            
            
            
            if(secim.equals("2")){
                while(true){
               String gorevliIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                            "1-Antrenorleri Goruntule\n" +
                                            "2-Bakim Gorevli Islemleri\n"+
                                            "Cikmak Icin q harfine basabilirsiniz\n ";
               
                System.out.println(gorevliIslemleri);
                
                
                    System.out.print("Seciminizi Giriniz: ");
                    String gorevliSecim = scanner.nextLine();
                    System.out.println("");
                    
                    if(gorevliSecim.equalsIgnoreCase("q")){
                        System.out.println("Ust Menuye Aktariliyorsunuz");
                        break;
                    }
                    
                    else if(gorevliSecim.equals("1")){
                        while(true){
                        String antrenorIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                                    "1-Futbol Antrenorleri\n" +
                                                    "2-Karting Antrenorleri\n"+
                                                    "3-Yuzme Antrenorleri\n"+
                                                    "4-Basketbol Antrenorleri\n" +
                                                    "Cikmak Icin q harfine basabilirsiniz\n ";
                        System.out.println(antrenorIslemleri);
                        
                        
                            System.out.print("Seciminizi Giriniz: ");
                            String antrenorSecim = scanner.nextLine();
                            System.out.println("");
                            
                            if(antrenorSecim.equalsIgnoreCase("q")){
                                System.out.println("Ust Menuye Aktariliyorsunuz");
                                break;
                            }
                            else if(antrenorSecim.equals("1")){
                                while(true){
                                String futbolAntrenoruIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                            "1-Futbol Antrenorleri Iletisim Bilgileri\n"+
                                                            "2-Futbol Antrenorleri Kariyer Bilgileri\n"+
                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(futbolAntrenoruIslemleri);
                                
                                
                                    System.out.print("Seciminizi Giriniz: ");
                                    String futbolAntrenoruSecim = scanner.nextLine();
                                    System.out.println("");
                                    
                                    if(futbolAntrenoruSecim.equalsIgnoreCase("q")){
                                System.out.println("Ust Menuye Aktariliyorsunuz");
                                break;
                                    }
                                    else if(futbolAntrenoruSecim.equals("1")){
                                        futbolAntrenorleri.antrenorBilgileriGoster();
                                    }
                                    else if(futbolAntrenoruSecim.equals("2")){
                                        futbolAntrenorleri.antrenorCVGoster();
                                        System.out.println("");
                                    }
                                    else{
                                        System.out.println("Yanlis Deger Girdiniz");
                                    }
                                }
                            }
                            
                            else if(antrenorSecim.equals("2")){
                                while(true){
                                String kartingAntrenoruIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                            "1-Karting Antrenorleri Iletisim Bilgileri\n"+
                                                            "2-Karting Antrenorleri Kariyer Bilgileri\n"+
                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(kartingAntrenoruIslemleri);
                                
                                
                                    System.out.print("Seciminizi Giriniz: ");
                                    String kartingAntrenoruSecim = scanner.nextLine();
                                    System.out.println("");
                                    
                                    if(kartingAntrenoruSecim.equalsIgnoreCase("q")){
                                System.out.println("Ust Menuye Aktariliyorsunuz");
                                break;
                                    }
                                    else if(kartingAntrenoruSecim.equals("1")){
                                        kartingAntrenorleri.antrenorBilgileriGoster();
                                    }
                                    else if(kartingAntrenoruSecim.equals("2")){
                                        kartingAntrenorleri.antrenorCVGoster();
                                        System.out.println("");
                                    }
                                    else{
                                        System.out.println("Yanlis Deger Girdiniz");
                                    }
                                }
                            }
                            
                            else if(antrenorSecim.equals("3")){
                                while(true){
                                String yuzmeAntrenoruIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                            "1-Yuzme Antrenorleri Iletisim Bilgileri\n"+
                                                            "2-Yuzme Antrenorleri Kariyer Bilgileri\n"+
                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(yuzmeAntrenoruIslemleri);
                                
                                
                                    System.out.print("Seciminizi Giriniz: ");
                                    String yuzmeAntrenoruSecim = scanner.nextLine();
                                    System.out.println("");
                                    
                                    if(yuzmeAntrenoruSecim.equalsIgnoreCase("q")){
                                System.out.println("Ust Menuye Aktariliyorsunuz");
                                break;
                                    }
                                    else if(yuzmeAntrenoruSecim.equals("1")){
                                        yuzmeAntrenorleri.antrenorBilgileriGoster();
                                    }
                                    else if(yuzmeAntrenoruSecim.equals("2")){
                                        yuzmeAntrenorleri.antrenorCVGoster();
                                        System.out.println("");
                                    }
                                    else{
                                        System.out.println("Yanlis Deger Girdiniz");
                                    }
                                }
                            }
                            
                            else if(antrenorSecim.equals("4")){
                                while(true){
                                String basketbolAntrenoruIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                            "1-Basketbol Antrenorleri Iletisim Bilgileri\n"+
                                                            "2-Basketbol Antrenorleri Kariyer Bilgileri\n"+
                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                System.out.println(basketbolAntrenoruIslemleri);
                                
                                
                                    System.out.print("Seciminizi Giriniz: ");
                                    String basketbolAntrenoruSecim = scanner.nextLine();
                                    System.out.println("");
                                    
                                    if(basketbolAntrenoruSecim.equalsIgnoreCase("q")){
                                System.out.println("Ust Menuye Aktariliyorsunuz");
                                break;
                                    }
                                    else if(basketbolAntrenoruSecim.equals("1")){
                                        basketbolAntrenorleri.antrenorBilgileriGoster();
                                    }
                                    else if(basketbolAntrenoruSecim.equals("2")){
                                        basketbolAntrenorleri.antrenorCVGoster();
                                        System.out.println("");
                                    }
                                    else{
                                        System.out.println("Yanlis Deger Girdiniz");
                                    }
                                }
                            }
                        }
                    }
                    
                    else if(gorevliSecim.equals("2")){
                       while(true){
                            String bakimGorevliIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                            "1-Bakim Gorevlilerin Haftalik Giderlerini Cikarma\n"+
                                                            "2-Bakim Gorevlilerinin Kontrol Raporlari\n"+
                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                           System.out.println(bakimGorevliIslemleri);
                           
                           System.out.print("Seciminizi Giriniz: ");
                           String bakimGorevlileriSecim = scanner.nextLine();
                           System.out.println("");
                           
                           if(bakimGorevlileriSecim.equalsIgnoreCase("q")){
                               System.out.println("Ust menuye aktariliyorsunuz...");
                               break;
                           }
                           else if(bakimGorevlileriSecim.equals("1")){
                               while(true){
                                   String bakimGorevlileriGiderIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                                            "1-Futbol Bakim Gorevlisi Haftalik Giderleri\n"+
                                                                            "2-Karting Bakim Gorevlisi Haftalik Giderleri\n"+
                                                                            "3-Yuzme Bakim Gorevlisi Haftalik Giderleri\n"+
                                                                            "4-Basketbol Bakim Gorevlisi Haftalik Giderleri\n"+
                                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                   System.out.println(bakimGorevlileriGiderIslemleri);
                                   
                                   System.out.print("Seciminizi Giriniz: ");
                                   String bakimGorevlileriGiderSecim = scanner.nextLine();
                                   System.out.println("");
                                   
                                   if(bakimGorevlileriGiderSecim.equalsIgnoreCase("q")){
                                       System.out.println("Ust menuye aktariliyorsunuz...");
                                        break;
                                   }
                                   else if(bakimGorevlileriGiderSecim.equals("1")){
                                       futbolBakimGorevlisi.haftalikGorevliMaasGiderleri();
                                   }
                                   else if(bakimGorevlileriGiderSecim.equals("2")){
                                       kartingBakimGorevlisi.haftalikGorevliMaasGiderleri();
                                   }
                                   else if(bakimGorevlileriGiderSecim.equals("3")){
                                       yuzmeBakimGorevlisi.haftalikGorevliMaasGiderleri();
                                   }
                                   else if(bakimGorevlileriGiderSecim.equals("4")){
                                       basketbolBakimGorevlisi.haftalikGorevliMaasGiderleri();
                                   }
                                   else{
                                       System.out.println("Yanlis secim yaptiniz.");
                                   }
                               }
                           }
                           
                           else if(bakimGorevlileriSecim.equals("2")){
                               while(true){
                                   String bakimGorevlileriRaporlariIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                                                "1-Futbol Bakim Gorevlisi Kontrolleri\n"+
                                                                                "2-Karting Bakim Gorevlisi Kontrolleri\n"+
                                                                                "3-Yuzme Bakim Gorevlisi Kontrolleri\n"+
                                                                                "4-Basketbol Bakim Gorevlisi Kontrolleri\n"+
                                                                                "Cikmak Icin q harfine basabilirsiniz\n";
                                   System.out.println(bakimGorevlileriRaporlariIslemleri);
                                   System.out.print("Seciminizi Giriniz: ");
                                   String bakimGorevlileriRapolariSecim = scanner.nextLine();
                                   System.out.println("");
                                   
                                   if(bakimGorevlileriRapolariSecim.equalsIgnoreCase("q")){
                                       System.out.println("Ust menuye aktariliyorsunuz");
                                       break;
                                   }
                                   else if(bakimGorevlileriRapolariSecim.equals("1")){
                                       while(true){
                                            String futbolBakimGorevlisiRapolariIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                                                        "1-Kale Direkleri Kontrolu\n"+
                                                                                        "2-Korner Direkleri Kontrolu\n"+
                                                                                        "3-Cim Uzunlugu Kontrolu\n"+
                                                                                        "4-Cim Cizgileri Kontrolu\n"+
                                                                                        "Cikmak Icin q harfine basabilirsiniz\n";
                                            System.out.println(futbolBakimGorevlisiRapolariIslemleri);
                                            System.out.print("Seciminizi Giriniz: ");
                                            String futbolBakimGorevlisiRapolariSecim = scanner.nextLine();
                                            System.out.println("");
                                            
                                            if(futbolBakimGorevlisiRapolariSecim.equalsIgnoreCase("q")){
                                                System.out.println("Ust menuye aktariliyorsunuz.");
                                                break;
                                            }
                                            else if(futbolBakimGorevlisiRapolariSecim.equals("1")){
                                                futbolBakimGorevlisi.kaleDirekleriKontrolEt();
                                            }
                                            else if(futbolBakimGorevlisiRapolariSecim.equals("2")){
                                                futbolBakimGorevlisi.kornerDiregiKontrolEt();
                                            }
                                            else if(futbolBakimGorevlisiRapolariSecim.equals("3")){
                                                futbolBakimGorevlisi.cimUzunluguKontrolEt();
                                            }
                                            else if(futbolBakimGorevlisiRapolariSecim.equals("4")){
                                                futbolBakimGorevlisi.cimCizgileriKontrolEt();
                                            }
                                            else{
                                                System.out.println("Yanlis secim yaptiniz...");
                                            }
                                       }
                                   }
                                   else if(bakimGorevlileriRapolariSecim.equals("2")){
                                       while(true){
                                            String kartingBakimGorevlisiRapolariIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                                                            "1-Arac Motoru Kontrolu\n"+
                                                                                            "2-Asfalt Kontrolu\n"+
                                                                                            "3-Ekipman Kontrolu\n"+
                                                                                            "4-Arac Guvenligi Kontrolu\n"+
                                                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                            System.out.println(kartingBakimGorevlisiRapolariIslemleri);
                                            System.out.print("Seciminizi Giriniz: ");
                                            String kartingBakimGorevlisiRapolariSecim = scanner.nextLine();
                                            System.out.println("");
                                            
                                            if(kartingBakimGorevlisiRapolariSecim.equalsIgnoreCase("q")){
                                                System.out.println("Ust menuye aktariliyorsunuz.");
                                                break;
                                            }
                                            else if(kartingBakimGorevlisiRapolariSecim.equals("1")){
                                                kartingBakimGorevlisi.aracMotorKontrolEt();
                                            }
                                            else if(kartingBakimGorevlisiRapolariSecim.equals("2")){
                                                kartingBakimGorevlisi.asfaltKontrolEt();
                                            }
                                            else if(kartingBakimGorevlisiRapolariSecim.equals("3")){
                                                kartingBakimGorevlisi.ekipmanKontrolEt();
                                            }
                                            else if(kartingBakimGorevlisiRapolariSecim.equals("4")){
                                                kartingBakimGorevlisi.aracGuvenligiKontrolEt();
                                            }
                                            else{
                                                System.out.println("Yanlis secim yaptiniz...");
                                            }
                                       }
                                   }
                                   else if(bakimGorevlileriRapolariSecim.equals("3")){
                                       while(true){
                                            String yuzmeBakimGorevlisiRapolariIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                                                            "1-Pompa Sistemi Kontrolu\n"+
                                                                                            "2-Su Kalitesi Kontrolu\n"+
                                                                                            "3-Havuz Temizligi Kontrolu\n"+
                                                                                            "4-Su Miktari Kontrolu\n"+
                                                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                            System.out.println(yuzmeBakimGorevlisiRapolariIslemleri);
                                            System.out.print("Seciminizi Giriniz: ");
                                            String yuzmeBakimGorevlisiRapolariSecim = scanner.nextLine();
                                            System.out.println("");
                                            
                                            if(yuzmeBakimGorevlisiRapolariSecim.equalsIgnoreCase("q")){
                                                System.out.println("Ust menuye aktariliyorsunuz.");
                                                break;
                                            }
                                            else if(yuzmeBakimGorevlisiRapolariSecim.equals("1")){
                                                yuzmeBakimGorevlisi.pompaSistemiKontrolEt();
                                            }
                                            else if(yuzmeBakimGorevlisiRapolariSecim.equals("2")){
                                                yuzmeBakimGorevlisi.suKalitesiKontrolEt();
                                            }
                                            else if(yuzmeBakimGorevlisiRapolariSecim.equals("3")){
                                                yuzmeBakimGorevlisi.havuzTemizligiKontrolEt();
                                            }
                                            else if(yuzmeBakimGorevlisiRapolariSecim.equals("4")){
                                                yuzmeBakimGorevlisi.suMiktariKontrolEt();
                                            }
                                            else{
                                                System.out.println("Yanlis secim yaptiniz...");
                                            }
                                       }
                                   }
                                   else if(bakimGorevlileriRapolariSecim.equals("4")){
                                       while(true){
                                            String basketbolBakimGorevlisiRapolariIslemleri = "Yapmak Istediginiz Islemi Seciniz\n" +
                                                                                            "1-File Saglamligi Kontrolu\n"+
                                                                                            "2-Pota Saglamligi Kontrolu\n"+
                                                                                            "3-Saha Zemin Kontrolu\n"+
                                                                                            "4-Saha Cizgileri Kontrolu\n"+
                                                                                            "Cikmak Icin q harfine basabilirsiniz\n";
                                            System.out.println(basketbolBakimGorevlisiRapolariIslemleri);
                                            System.out.print("Seciminizi Giriniz: ");
                                            String basketbolBakimGorevlisiRapolariSecim = scanner.nextLine();
                                            System.out.println("");
                                            
                                            if(basketbolBakimGorevlisiRapolariSecim.equalsIgnoreCase("q")){
                                                System.out.println("Ust menuye aktariliyorsunuz.");
                                                break;
                                            }
                                            else if(basketbolBakimGorevlisiRapolariSecim.equals("1")){
                                                basketbolBakimGorevlisi.fileSaglamligiKontrolEt();
                                            }
                                            else if(basketbolBakimGorevlisiRapolariSecim.equals("2")){
                                                basketbolBakimGorevlisi.potaSaglamligiKontrolEt();
                                            }
                                            else if(basketbolBakimGorevlisiRapolariSecim.equals("3")){
                                                basketbolBakimGorevlisi.sahaZeminKontrolEt();
                                            }
                                            else if(basketbolBakimGorevlisiRapolariSecim.equals("4")){
                                                basketbolBakimGorevlisi.sahaCizgileriKontrolEt();
                                            }
                                            else{
                                                System.out.println("Yanlis secim yaptiniz...");
                                            }
                                       }
                                   }
                               }
                           }
                           
                           
                       }
                    }
                }
            }
            
            
            
            else if(secim.equals("3")){
                while(true){
                    String sporIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                            "1-Futbol\n" +
                                            "2-Karting\n"+
                                            "3-Yuzme\n"+
                                            "4-Basketbol\n"+
                                            "Cikmak Icin q harfine basabilirsiniz\n ";
                    System.out.println(sporIslemleri);
                    System.out.print("Seciminizi Giriniz: ");
                    String sporSecim = scanner.nextLine();
                    System.out.println("");
                    
                    if(sporSecim.equalsIgnoreCase("q")){
                        System.out.println("Ust menuye aktariliyorsunuz.");
                        break;
                    }
                    else if(sporSecim.equals("1")){
                        while(true){
                        String futbolIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                                    "1-Gunluk Kalori Ihtiyaci\n" +
                                                    "2-Program Hazirla\n"+
                                                    "3-Mevki Bilgisi Gonder\n"+
                                                    "4-Boy Kilo Bilgilerini Gonder\n"+
                                                    "Cikmak Icin q harfine basabilirsiniz\n ";
                        System.out.println(futbolIslemleri);
                        System.out.print("Seciminizi Giriniz: ");
                        String futbolSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(futbolSecim.equalsIgnoreCase("q")){
                            System.out.println("Ust menuye aktariliyorsunuz.");
                            break;
                        }
                        else if(futbolSecim.equals("1")){
                            futbol.gunlukKaloriIhtiyacıHesaplama();
                        }
                        else if(futbolSecim.equals("2")){
                            futbol.futbolProgramHazirla();
                        }
                        else if(futbolSecim.equals("3")){
                            futbol.oyuncuMevkiAyarla();
                        }
                        else if(futbolSecim.equals("4")){
                            futbol.boyKiloTakip();
                        }
                        else{
                            System.out.println("Yanlis secim yaptiniz.");
                        }
                      }
                    }
                    
                    
                    else if(sporSecim.equals("2")){
                        while(true){
                        String kartingIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                                    "1-Gunluk Kalori Ihtiyaci\n" +
                                                    "2-Program Hazirla\n"+
                                                    "3-Yaris Degerlendirme Bilgisi Gonder\n"+
                                                    "4-Boy Kilo Bilgilerini Gonder\n"+
                                                    "Cikmak Icin q harfine basabilirsiniz\n ";
                        System.out.println(kartingIslemleri);
                        System.out.print("Seciminizi Giriniz: ");
                        String kartingSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(kartingSecim.equalsIgnoreCase("q")){
                            System.out.println("Ust menuye aktariliyorsunuz.");
                            break;
                        }
                        else if(kartingSecim.equals("1")){
                            karting.gunlukKaloriIhtiyacıHesaplama();
                        }
                        else if(kartingSecim.equals("2")){
                            karting.kartingProgramHazirla();
                        }
                        else if(kartingSecim.equals("3")){
                            karting.yarisciDegerlendirme();
                        }
                        else if(kartingSecim.equals("4")){
                            karting.boyKiloTakip();
                        }
                        else{
                            System.out.println("Yanlis secim yaptiniz.");
                        }
                      }  
                    }
                    
                    
                    else if(sporSecim.equals("3")){
                        while(true){
                        String yuzmeIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                                    "1-Gunluk Kalori Ihtiyaci\n" +
                                                    "2-Program Hazirla\n"+
                                                    "3-Yuzucu Degerlendirme Bilgisi Gonder\n"+
                                                    "4-Boy Kilo Bilgilerini Gonder\n"+
                                                    "Cikmak Icin q harfine basabilirsiniz\n ";
                        System.out.println(yuzmeIslemleri);
                        System.out.print("Seciminizi Giriniz: ");
                        String yuzmeSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(yuzmeSecim.equalsIgnoreCase("q")){
                            System.out.println("Ust menuye aktariliyorsunuz.");
                            break;
                        }
                        else if(yuzmeSecim.equals("1")){
                            yuzme.gunlukKaloriIhtiyacıHesaplama();
                        }
                        else if(yuzmeSecim.equals("2")){
                            yuzme.yuzmeProgramHazirla();
                        }
                        else if(yuzmeSecim.equals("3")){
                            yuzme.yuzucuDegerlendirme();
                        }
                        else if(yuzmeSecim.equals("4")){
                            yuzme.boyKiloTakip();
                        }
                        else{
                            System.out.println("Yanlis secim yaptiniz.");
                        }
                      }  
                    }
                    
                    
                    else if(sporSecim.equals("4")){
                        while(true){
                        String basketbolIslemleri = "Yapmak Istediginiz Islemi Seciniz\n"+
                                                    "1-Gunluk Kalori Ihtiyaci\n" +
                                                    "2-Program Hazirla\n"+
                                                    "3-Oyuncu Degerlendirme Bilgisi Gonder\n"+
                                                    "4-Boy Kilo Bilgilerini Gonder\n"+
                                                    "Cikmak Icin q harfine basabilirsiniz\n ";
                        System.out.println(basketbolIslemleri);
                        System.out.print("Seciminizi Giriniz: ");
                        String basketbolSecim = scanner.nextLine();
                        System.out.println("");
                        
                        if(basketbolSecim.equalsIgnoreCase("q")){
                            System.out.println("Ust menuye aktariliyorsunuz.");
                            break;
                        }
                        else if(basketbolSecim.equals("1")){
                            basketbol.gunlukKaloriIhtiyacıHesaplama();
                        }
                        else if(basketbolSecim.equals("2")){
                            basketbol.basketbolProgramHazirla();
                        }
                        else if(basketbolSecim.equals("3")){
                            basketbol.oyuncuDegerlendirme();
                        }
                        else if(basketbolSecim.equals("4")){
                            basketbol.boyKiloTakip();
                        }
                        else{
                            System.out.println("Yanlis secim yaptiniz.");
                        }
                      }  
                    }
                }
            }
            
            else if(secim.equals("4")){
                rfidKart.kartOkut();
            }
            else{
                System.out.println("Yanlis Secim Yaptiniz...");
            }       
        }   
    }
}
