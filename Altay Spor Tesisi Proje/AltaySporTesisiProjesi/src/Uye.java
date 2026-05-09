public class Uye implements IUyeIslemleri{
    private String ad;
    private String soyad;
    private String mail;
    private String kayitTarihi;

    public Uye(String ad, String soyad, String mail, String kayitTarihi) {
        this.ad = ad;
        this.soyad = soyad;
        this.mail = mail;
        this.kayitTarihi = kayitTarihi;
    }
    
    public void uyeleriGoster(){
        System.out.println("Ad: "+ad +"\n" + "Soyad: "+soyad +"\n"+ "Mail: "+mail +"\n" +"Kayit Tarihi: "+kayitTarihi);
    }
    
    public void uyeEkle(String ad,String soyad,String mail, String kayitTarihi){
        
    }
    
    public void uyeSil(int id){
        
    }
    
    public void uyeGuncelleAd(){
        
    }   
    
    public void uyeGuncelleSoyad(){
        
    }
    
    public void uyeGuncelleMail(){
        
    }
    
    public void uyeGuncelleKayitTarihi(){
        
    }
    
    public void uyeSil(String ad , String soyad) {
        
    }
    
}
