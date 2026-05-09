
import java.util.Scanner;

public class Basketbol extends Sporlar{
    Scanner scanner = new Scanner(System.in);
    private final double kaloriCarpani = 1.9;
    private double hesaplanmisKalori;
    
    public Basketbol(int kilo, int boy,double kalori_ihtiyaci,int yas,double kaloriCarpani, double hesaplanmisKalori) {
        super(kilo, boy, kalori_ihtiyaci, yas);
        this.hesaplanmisKalori = hesaplanmisKalori;
    }
    
    public void gunlukKaloriIhtiyacıHesaplama(){ 
        super.gunlukKaloriIhtiyacıHesaplama();
        System.out.print("Aktivitesiz Kalori Ihtiyacini Yaziniz: ");
        double aktivitesizKalori = scanner.nextDouble();
        
        hesaplanmisKalori = aktivitesizKalori * kaloriCarpani;
        System.out.print("Basketbol oynadiginiz zamanlar gunluk ortalama kalori ihtiyaciniz: " + hesaplanmisKalori);
        System.out.println();
        System.out.println();
    }
    
    public void basketbolProgramHazirla(){
        System.out.print("Programi Hazirlanicak Kisinin Yasiniz Giriniz: ");
        int yas = scanner.nextInt();
        scanner.nextLine();
        
        if(yas <= 12){
            String onIkiYasProgram = "1- yarim saat potaya uzanma\n"+
                                     "2- yarim saat smac\n"+
                                     "3- 1 saat ziplama\n";
            System.out.println(onIkiYasProgram);
        }
        else if(yas > 12 && yas <= 18){
            String onIkiOnSekizYasProgram = "1- 1 saat kosma\n"+
                                             "2- 1 saat sut calismasi\n"+
                                            "3- 2 saat mac\n";
            System.out.println(onIkiOnSekizYasProgram);
        }
        else{
            String OnSekizBuyukYasProgram = "1- 2 saat smac\n"+
                                             "2- 1 saat ziplama\n"+
                                            "3- 3 saat mac\n";
            System.out.println(OnSekizBuyukYasProgram);
        }
    }
    
    public void oyuncuDegerlendirme(){
            System.out.println("Kisinin detayli raporu mail ile yollanicaktir");
            System.out.println("");
    }
    
    public void boyKiloTakip(){
        System.out.println("Antrenorden veriler istenmistir mail yoluyla iletilecektir.");
        System.out.println("");
    }
}
