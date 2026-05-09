import java.sql.*;
import java.util.Scanner;

public class Antrenorler {
    private String ad;
    private String soyad;
    private String mail;
    private String telefonNo;
    
    public Antrenorler(String ad, String soyad, String mail, String telefonNo){
        this.ad = ad;
        this.soyad = soyad;
        this.mail = mail;
        this.telefonNo = telefonNo;
    }
    
    
    public class FutbolAntrenorleri{
        private String kullaniciAdi = "root";
        private String parola = "";
        private String dbIsmi = "sportesisi";
        private String host = "localHost";
        private int port = 3306;
        
        private Connection con = null;
        private Statement statement = null;
        
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbIsmi + "?useUnicode=true&characterEncoding=utf8";
        
        public FutbolAntrenorleri(){
            try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
            catch(ClassNotFoundException ex){
                System.out.println("Driver Bulunamadi...");
        }
            
            try{
                con = DriverManager.getConnection(url,kullaniciAdi,parola);
            }
            catch(SQLException ex){
                System.out.println("Baglanti Basarisiz...");
            }
        }
        
        public void antrenorBilgileriGoster(){
            String sorgu = "Select * From FutbolAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    int id = rs.getInt("id");
                    String ad = rs.getString("ad");
                    String soyad = rs.getString("soyad");
                    String mail = rs.getString("mail");
                    String telefonNo = rs.getString("telefonNo");
                    
                    System.out.println("Id: " + id + "\n" + "Ad: " + ad + "\n" + "Soyad: " + soyad + "\n" + "Mail: " + mail + "\n" + "Telefon Numarasi: " + telefonNo + "\n");
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
        
        public void antrenorCVGoster(){
            String sorgu = "Select * From FutbolAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    String antrenorCV = rs.getString("antrenorCV");
                    
                    System.out.println("\nAntrenor CV"+"\n" +antrenorCV);
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
    }
    
    
    
    
    
    public class BasketbolAntrenorleri{
        private String kullaniciAdi = "root";
        private String parola = "";
        private String dbIsmi = "sportesisi";
        private String host = "localHost";
        private int port = 3306;
        
        private Connection con = null;
        private Statement statement = null;
        
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbIsmi + "?useUnicode=true&characterEncoding=utf8";
        
        public BasketbolAntrenorleri(){
            try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
            catch(ClassNotFoundException ex){
                System.out.println("Driver Bulunamadi...");
        }
            
            try{
                con = DriverManager.getConnection(url,kullaniciAdi,parola);
            }
            catch(SQLException ex){
                System.out.println("Baglanti Basarisiz...");
            }
        }
        
        
           public void antrenorBilgileriGoster(){
            String sorgu = "Select * From BasketbolAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    int id = rs.getInt("id");
                    String ad = rs.getString("ad");
                    String soyad = rs.getString("soyad");
                    String mail = rs.getString("mail");
                    String telefonNo = rs.getString("telefonNo");
                    
                    System.out.println("Id: " + id + "\n" + "Ad: " + ad + "\n" + "Soyad: " + soyad + "\n" + "Mail: " + mail + "\n" + "Telefon Numarasi: " + telefonNo + "\n");
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
        
        public void antrenorCVGoster(){
            String sorgu = "Select * From BasketbolAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    String antrenorCV = rs.getString("antrenorCV");
                    
                    System.out.println("\nAntrenor CV"+"\n" +antrenorCV);
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }    
        
    }
 
    
    
    
    public class YuzmeAntrenorleri{
        private String kullaniciAdi = "root";
        private String parola = "";
        private String dbIsmi = "sportesisi";
        private String host = "localHost";
        private int port = 3306;
        
        private Connection con = null;
        private Statement statement = null;
        
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbIsmi + "?useUnicode=true&characterEncoding=utf8";
        
        public YuzmeAntrenorleri(){
            try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
            catch(ClassNotFoundException ex){
                System.out.println("Driver Bulunamadi...");
        }
            
            try{
                con = DriverManager.getConnection(url,kullaniciAdi,parola);
            }
            catch(SQLException ex){
                System.out.println("Baglanti Basarisiz...");
            }
        }
        
        
           public void antrenorBilgileriGoster(){
            String sorgu = "Select * From YuzmeAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    int id = rs.getInt("id");
                    String ad = rs.getString("ad");
                    String soyad = rs.getString("soyad");
                    String mail = rs.getString("mail");
                    String telefonNo = rs.getString("telefonNo");
                    
                    System.out.println("Id: " + id + "\n" + "Ad: " + ad + "\n" + "Soyad: " + soyad + "\n" + "Mail: " + mail + "\n" + "Telefon Numarasi: " + telefonNo + "\n");
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
        
        public void antrenorCVGoster(){
            String sorgu = "Select * From YuzmeAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    String antrenorCV = rs.getString("antrenorCV");
                    
                    System.out.println("\nAntrenor CV"+"\n" +antrenorCV);
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
    }
    
    
    
    
    public class KartingAntrenorleri{
        private String kullaniciAdi = "root";
        private String parola = "";
        private String dbIsmi = "sportesisi";
        private String host = "localHost";
        private int port = 3306;
        
        private Connection con = null;
        private Statement statement = null;
        
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbIsmi + "?useUnicode=true&characterEncoding=utf8";
        
        public KartingAntrenorleri(){
            try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
            catch(ClassNotFoundException ex){
                System.out.println("Driver Bulunamadi...");
        }
            
            try{
                con = DriverManager.getConnection(url,kullaniciAdi,parola);
            }
            catch(SQLException ex){
                System.out.println("Baglanti Basarisiz...");
            }
        }
        
        
           public void antrenorBilgileriGoster(){
            String sorgu = "Select * From KartingAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    int id = rs.getInt("id");
                    String ad = rs.getString("ad");
                    String soyad = rs.getString("soyad");
                    String mail = rs.getString("mail");
                    String telefonNo = rs.getString("telefonNo");
                    
                    System.out.println("Id: " + id + "\n" + "Ad: " + ad + "\n" + "Soyad: " + soyad + "\n" + "Mail: " + mail + "\n" + "Telefon Numarasi: " + telefonNo + "\n");
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
        
        public void antrenorCVGoster(){
            String sorgu = "Select * From KartingAntrenorleri";
            
            try{
                statement = con.createStatement();
                ResultSet rs = statement.executeQuery(sorgu);
                
                while(rs.next()){
                    String antrenorCV = rs.getString("antrenorCV");
                    
                    System.out.println("\nAntrenor CV"+"\n" +antrenorCV);
                }
            }
            catch(SQLException ex){
                System.out.println("Veri Tabani Hatasi: "+ ex.getMessage());
            }
        }
    }
    
    
}
