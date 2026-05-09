
import com.fazecast.jSerialComm.SerialPort;
import java.nio.charset.StandardCharsets;

public class RfidKart {
    
    private SerialPort iletisim;

    public RfidKart() {
        this.iletisim = SerialPort.getCommPort("COM5");
        this.iletisim.openPort();
        this.iletisim.setBaudRate(9600);
        
        if (iletisim.openPort()){
            System.out.println("Port basariyla acildi!");
        }
        else{
                System.out.println("Port acilirken bir hata olustu!");
        }
    }

    public void kartOkut() {
    while (true) {
        if (iletisim.bytesAvailable() > 0) {  //port üzerinden veri varsa
            byte[] okuma = new byte[iletisim.bytesAvailable()];
            int numara = iletisim.readBytes(okuma, okuma.length);

            if (numara > 0) {
                
                String veri = new String(okuma, StandardCharsets.UTF_8);
                System.out.print(veri);
                
                String[] kartIdBolme = veri.split(" ");
            }
        }
    }
  }    
}