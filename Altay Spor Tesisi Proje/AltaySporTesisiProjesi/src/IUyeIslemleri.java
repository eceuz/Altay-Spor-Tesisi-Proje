public interface IUyeIslemleri {
    void uyeleriGoster();
    void uyeEkle(String ad, String soyad, String mail, String kayitTarihi);
    void uyeSil(int id);
    void uyeGuncelleAd();
    void uyeGuncelleSoyad();
    void uyeGuncelleMail();
    void uyeGuncelleKayitTarihi();
    void uyeSil(String ad , String soyad);
    //interface kısmı
}
