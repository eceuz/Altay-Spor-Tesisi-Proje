public class BakimGorevlileri {
    private int gunlukCalismaSaati;
    private double saatlikUcret;
    private double maas;
    private double mesaiUcreti;
    private int mesaiCalismaSuresi;
    
    
    public BakimGorevlileri(int gunlukCalismaSaati, double saatlikUcret, double maas, double mesaiUcreti, int mesaiCalismaSuresi){
            this.gunlukCalismaSaati = gunlukCalismaSaati;
            this.saatlikUcret = saatlikUcret;
            this.maas = maas;
            this.mesaiUcreti = mesaiUcreti;
            this.mesaiCalismaSuresi = mesaiCalismaSuresi;
    }
    
    public void haftalikGorevliMaasGiderleri(){
        maas = (gunlukCalismaSaati * saatlikUcret * 6) + (mesaiUcreti * mesaiCalismaSuresi);
    }

    public int getGunlukCalismaSaati() {
        return gunlukCalismaSaati;
    }

    public void setGunlukCalismaSaati(int gunlukCalismaSaati) {
        this.gunlukCalismaSaati = gunlukCalismaSaati;
    }

    public double getSaatlikUcret() {
        return saatlikUcret;
    }

    public void setSaatlikUcret(double saatlikUcret) {
        this.saatlikUcret = saatlikUcret;
    }

    public double getMaas() {
        return maas;
    }

    public void setMaas(double maas) {
        this.maas = maas;
    }

    public double getMesaiUcreti() {
        return mesaiUcreti;
    }

    public void setMesaiUcreti(double mesaiUcreti) {
        this.mesaiUcreti = mesaiUcreti;
    }

    public int getMesaiCalismaSuresi() {
        return mesaiCalismaSuresi;
    }

    public void setMesaiCalismaSuresi(int mesaiCalismaSuresi) {
        this.mesaiCalismaSuresi = mesaiCalismaSuresi;
    }
    
    
    
}
