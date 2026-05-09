
import java.util.Scanner;

public class Sporlar {
    private int kilo;
    private int boy;
    private double kalori_ihtiyaci;
    private int yas;
    
    public Sporlar(int kilo, int boy,double kalori_ihtiyaci,int yas){
        this.kilo = kilo;
        this.boy = boy;
        this.kalori_ihtiyaci = kalori_ihtiyaci;
        this.yas = yas;
    }

    public double getKilo() {
        return kilo;
    }

    public void setKilo(int kilo) {
        this.kilo = kilo;
    }

    public int getBoy() {
        return boy;
    }

    public void setBoy(int boy) {
        this.boy = boy;
    }

    public double getKalori_ihtiyaci() {
        return kalori_ihtiyaci;
    }

    public void setKalori_ihtiyaci(double kalori_ihtiyaci) {
        this.kalori_ihtiyaci = kalori_ihtiyaci;
    }

    public int getYas() {
        return yas;
    }

    public void setYas(int yas) {
        this.yas = yas;
    }
    
    public void gunlukKaloriIhtiyacıHesaplama(){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Kilonuzu Giriniz: ");
        kilo = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Boyunuzu Giriniz(cm): ");
        boy = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Yasinizi Giriniz: ");
        yas = scanner.nextInt();
        scanner.nextLine();
        
        kalori_ihtiyaci = ((10 * kilo) + (6.25 * boy) - (5 * yas) + 5);
        System.out.println(kalori_ihtiyaci);
    }
    
    
    
    
    
    
    
}
