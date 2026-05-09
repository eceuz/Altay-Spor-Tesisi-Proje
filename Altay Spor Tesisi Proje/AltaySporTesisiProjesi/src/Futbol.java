import java.util.Scanner;

public class Futbol extends Sporlar{
    Scanner scanner = new Scanner(System.in);
    private final double kaloriCarpani = 1.725;
    private double hesaplanmisKalori;
    
    public Futbol(int kilo, int boy,double kalori_ihtiyaci,int yas,double kaloriCarpani, double hesaplanmisKalori) {
        super(kilo, boy, kalori_ihtiyaci, yas);
        this.hesaplanmisKalori = hesaplanmisKalori;
    }
    
    public void gunlukKaloriIhtiyacıHesaplama(){ 
        super.gunlukKaloriIhtiyacıHesaplama();
        System.out.print("Aktivitesiz Kalori Ihtiyacini Yaziniz: ");
        double aktivitesizKalori = scanner.nextDouble();
        
        hesaplanmisKalori = aktivitesizKalori * kaloriCarpani;
        System.out.print("Futbol oynadiginiz zamanlar gunluk ortalama kalori ihtiyaciniz: " + hesaplanmisKalori);
        System.out.println();
        System.out.println();
    }
    
    public void futbolProgramHazirla(){
        System.out.print("Programi Hazirlanicak Kisinin Yasiniz Giriniz: ");
        int yas = scanner.nextInt();
        scanner.nextLine();
        
        if(yas <= 12){
            String onIkiYasProgram = "1- yarim saat top surme\n"+
                                     "2- yarim saat tempolu kosu\n"+
                                     "3- 1 saat sut antrenmani\n";
            System.out.println(onIkiYasProgram);
        }
        else if(yas > 12 && yas <= 18){
            String onIkiOnSekizYasProgram = "1- 1 saat top surme\n"+
                                             "2- 1 saat tempolu kosu\n"+
                                            "3- 2 saat sut antrenmani\n";
            System.out.println(onIkiOnSekizYasProgram);
        }
        else{
            String OnSekizBuyukYasProgram = "1- 2 saat top surme\n"+
                                             "2- 1 saat tempolu kosu\n"+
                                            "3- 3 saat sut antrenmani\n";
            System.out.println(OnSekizBuyukYasProgram);
        }
    }
    
    public void oyuncuMevkiAyarla(){
        System.out.println("Antrenor tarafindan oyuncunun mevkisi ayarlanmistir mail ile kendisine yarın ki antrenman icin iletilecektir...");
        System.out.println("");
    }

    public void boyKiloTakip(){
        System.out.println("Antrenorden veriler istenmistir mail yoluyla iletilecektir.");
        System.out.println("");
    }
}
