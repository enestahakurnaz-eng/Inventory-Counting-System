
public class Urun {

	
	int sira_no;
    String urun_adi;
    String kategori;
    double fiyat;
    int stok;
    double alıs_fiyat;

	 public Urun(int sira_no, String urun_adi, String kategori, double fiyat, int stok, double alıs_fiyat) {
	     this.sira_no = sira_no;
	     this.urun_adi = urun_adi;
	     this.kategori = kategori;
	     this.fiyat = fiyat;
	     this.stok = stok;
	     this.alıs_fiyat = alıs_fiyat;
	    }
	 @Override
	    public String toString() {
	        
	        return "ID: " + sira_no + " | " + urun_adi + " [" + kategori + "] - Fiyat: " + fiyat + " TL - Stok: " + stok + " - Alış Fiyatı: " + alıs_fiyat ;
	    }
}
