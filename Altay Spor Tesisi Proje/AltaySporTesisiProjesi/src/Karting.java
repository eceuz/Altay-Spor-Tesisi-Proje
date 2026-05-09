
import java.util.Scanner;

public class Karting extends Sporlar {
    Scanner scanner = new Scanner(System.in);
    private final double kaloriCarpani = 2.1;
    private double hesaplanmisKalori;
    
    public Karting(int kilo, int boy,double kalori_ihtiyaci,int yas,double kaloriCarpani, double hesaplanmisKalori) {
        super(kilo, boy, kalori_ihtiyaci, yas);
        this.hesaplanmisKalori = hesaplanmisKalori;
    }
    
    public void gunlukKaloriIhtiyacıHesaplama(){ 
        super.gunlukKaloriIhtiyacıHesaplama();
        System.out.print("Aktivitesiz Kalori Ihtiyacini Yaziniz: ");
        double aktivitesizKalori = scanner.nextDouble();
        
        hesaplanmisKalori = aktivitesizKalori * kaloriCarpani;
        System.out.print("Yaris yaptiginiz zamanlar gunluk ortalama kalori ihtiyaciniz: " + hesaplanmisKalori);
        System.out.println();
        System.out.println();
    }
    
    public void kartingProgramHazirla(){
        System.out.print("Programi Hazirlanicak Kisinin Yasiniz Giriniz: ");
        int yas = scanner.nextInt();
        scanner.nextLine();
        
        if(yas <= 12){
            String onIkiYasProgram = "1- yarim saat debriyaj alistirmasi\n"+
                                     "2- yarim saat gaz kontrol\n"+
                                     "3- 1 saat fren dengesi\n";
            System.out.println(onIkiYasProgram);
        }
        else if(yas > 12 && yas <= 18){
            String onIkiOnSekizYasProgram = "1- 1 saat duzlukte hizlanma\n"+
                                             "2- 1 saat viraj alma\n"+
                                            "3- 2 saat yaris\n";
            System.out.println(onIkiOnSekizYasProgram);
        }
        else{
            String OnSekizBuyukYasProgram = "1- 2 saat boyun ve vucut antranmani\n"+
                                             "2- 1 saat tempolu kosu\n"+
                                            "3- 3 saat yaris\n";
            System.out.println(OnSekizBuyukYasProgram);
        }
    }
    
    public void yarisciDegerlendirme(){
            System.out.println("Kisinin detayli raporu mail ile yollanicaktir");
            System.out.println("");
    }
    
    public void boyKiloTakip(){
        System.out.println("Antrenorden veriler istenmistir mail yoluyla iletilecektir.");
        System.out.println("");
    }
}
