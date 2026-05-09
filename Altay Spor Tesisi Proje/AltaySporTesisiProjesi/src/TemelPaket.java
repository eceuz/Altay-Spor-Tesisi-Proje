import java.sql.*;
import java.util.Scanner;
public class TemelPaket extends Uye implements IUyeIslemleri{
    
    private int id;
    private String kullaniciAdi = "root";
    private String parola = "";
    private String dbIsmi = "sportesisi";
    private String host = "localHost";
    private int port = 3306;
    private Connection con = null;
    private Statement statement = null;
    
    

    
    public TemelPaket(String ad, String soyad, String mail, String kayitTarihi) {
        super(ad, soyad, mail, kayitTarihi);
        
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbIsmi + "?useUnicode=true&characterEncoding=utf8";
        
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch(ClassNotFoundException ex){
            System.out.println("Driver Bulunamadi");
        }
        
        try{
            con = DriverManager.getConnection(url,kullaniciAdi,parola);
            System.out.println("Baglanti Basarili");
        }
        catch(SQLException ex){
            System.out.println("Baglanti Basarisiz");
        }
}   
    
    
    
    
    public void uyeleriGoster(){
        String sorgu = "Select * From TemelPaket";
        
        try{
            statement = con.createStatement();
            ResultSet rs = statement.executeQuery(sorgu);
            
            while(rs.next()){
                int id = rs.getInt("id");
                String ad = rs.getString("ad");
                String soyad = rs.getString("soyad");
                String mail = rs.getString("mail");
                String kayitTarihi = rs.getString("kayitTarihi");
                
                System.out.println("Id: " + id + "|" + " Ad: " + ad + "|" + " Soyad: " + soyad + "|" + " Mail: " + mail + "|" + " Kayit Tarihi: " + kayitTarihi);
                
            }
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: " +ex.getMessage());
        }
}
    
    
    
    
    
    public void uyeEkle(){
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.print("Uye'nin Adi: ");
            String ad = scanner.nextLine();
            System.out.print("Uye'nin Soyadi: ");
            String soyad = scanner.nextLine();
            System.out.print("Uye'nin Maili: ");
            String mail = scanner.nextLine();
            System.out.print("Uye'nin Kayit Tarihi: ");
            String kayitTarihi = scanner.nextLine();
            
            String sorgu = "INSERT INTO TemelPaket (ad ,soyad ,mail ,kayitTarihi) VALUES (?, ?, ?, ?)";
            
            try (PreparedStatement ps = con.prepareStatement(sorgu)){
                ps.setString(1, ad);
                ps.setString(2, soyad);
                ps.setString(3, mail);
                ps.setString(4, kayitTarihi);
                
                int result = ps.executeUpdate();
                if(result > 0){
                    System.out.println("Uye Basarili Bir Sekilde Eklendi...");
                    System.out.println("");
                }
                else{
                    System.out.println("Uye Sisteme Eklenemedi...");
                }
            }
            
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: " +ex.getMessage());
        }
}
    
    
    
    
    
    public void uyeSil(){
        Scanner scanner = new Scanner(System.in);
        
        try{
            System.out.print("Silmek istediginiz uyenin id numarasini giriniz: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            String sorgu = "DELETE FROM TemelPaket WHERE id = ?";
            
            try(PreparedStatement ps = con.prepareStatement(sorgu)){
                ps.setInt(1, id);
                
                int result = ps.executeUpdate();
                if(result > 0){
                    System.out.println("Uye Basarili Bir Sekilde Silindi...");
                    System.out.println("");
                }
                else{
                    System.out.println("Uye Silinemedi...");
                }
            }
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: " + ex.getMessage());
        }
    }
    
    public void uyeSil(String ad, String soyad) {
    try {
        String sorgu = "DELETE FROM StandartPaket WHERE ad = ? AND soyad = ?";

        try (PreparedStatement ps = con.prepareStatement(sorgu)) {
            ps.setString(1, ad);
            ps.setString(2, soyad);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("Ad ve Soyad'a gore uye basarili bir sekilde silindi.");
            } else {
                System.out.println("Ad ve Soyad'a gore uye bulunamadi.");
            }
        }
    } catch (SQLException ex) {
        System.out.println("Veri Tabani Hatasi: " + ex.getMessage());
    }
}
    
    
    
    
    
    public void uyeGuncelleAd(){
        Scanner scanner = new Scanner(System.in);
        
        try{
            System.out.print("Duzeltme yapmak istediginiz uyenin id numarasini giriniz: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Yeni Uye Adi: ");
            String ad = scanner.nextLine();
            
            String sorgu = "Update TemelPaket Set ad = ? where id = ? ";
            
            try(PreparedStatement ps = con.prepareStatement(sorgu)){
                ps.setString(1,ad);
                ps.setInt(2, id);
                
                int result = ps.executeUpdate();
                if(result > 0 ){
                    System.out.println("Uye'nin Adi Basarili Bir Sekilde Guncellendi...");
                    System.out.println("");
                }
                else{
                    System.out.println("Uye'nin Adi Guncellenemedi...");
                }
            }
            
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
        }
    }   
    
    
    
    
    public void uyeGuncelleSoyad(){
        Scanner scanner = new Scanner(System.in);
        
        try{
            System.out.print("Duzeltme yapmak istediginiz uyenin id numarasini giriniz: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Yeni Uye Soyadi: ");
            String soyad = scanner.nextLine();
            
            String sorgu = "Update TemelPaket Set soyad = ? where id = ?";
            
            try(PreparedStatement ps = con.prepareStatement(sorgu)){
                ps.setString(1, soyad);
                ps.setInt(2, id);
                
                int result = ps.executeUpdate();
                if(result > 0 ){
                    System.out.println("Uye'nin Soyadi Basarili Bir Sekilde Guncellendi...");
                    System.out.println("");
                }
                else{
                    System.out.println("Uye'nin Soyadi Guncellenemedi...");
                }
            }
            
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
        }
    }
    
    
    
    
    
    public void uyeGuncelleMail(){
        Scanner scanner = new Scanner(System.in);
        
        try{
            System.out.print("Duzeltme yapmak istediginiz uyenin id numarasini giriniz: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Yeni Uye Maili: ");
            String mail = scanner.nextLine();
            
            String sorgu = "Update TemelPaket Set mail = ? where id = ?";
            
            try(PreparedStatement ps = con.prepareStatement(sorgu)){
                ps.setString(1, mail);
                ps.setInt(2, id);
                
                int result = ps.executeUpdate();
                if(result > 0 ){
                    System.out.println("Uye'nin Maili Basarili Bir Sekilde Guncellendi...");
                    System.out.println("");
                }
                else{
                    System.out.println("Uye'nin Maili Guncellenemedi...");
                }
            }
            
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
        }
}
    
    
    
    
    public void uyeGuncelleKayitTarihi(){
        Scanner scanner = new Scanner(System.in);
        
        try{
            System.out.print("Duzeltme yapmak istediginiz uyenin id numarasini giriniz: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Yeni Uye Kayit Tarihi: ");
            String kayitTarihi = scanner.nextLine();
            
            String sorgu = "Update TemelPaket Set kayitTarihi = ? where id = ?";
            
            try(PreparedStatement ps = con.prepareStatement(sorgu)){
                ps.setString(1, kayitTarihi);
                ps.setInt(2,id);
                
                int result = ps.executeUpdate();
                if(result > 0 ){
                    System.out.println("Uye'nin Kayit Tarihi Basarili Bir Sekilde Guncellendi...");
                    System.out.println("");
                }
                else{
                    System.out.println("Uye'nin Kayit Tarihi Guncellenemedi...");
                }
            }   
        }
        catch(SQLException ex){
            System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
        }
    }
    
    
}
