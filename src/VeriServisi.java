import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class VeriServisi {
    public static List<Urun> urunListesi = new ArrayList<>();
    private static String aktifKullanici = "";
    public static double toplamKar = 0;

    public static void setAktifKullanici(String user) {
        aktifKullanici = user;
        verileriYukle();
        karYukle();
    }

    public static void verileriYukle() {
        urunListesi.clear();
        File dosya = new File("urunler_" + aktifKullanici + ".txt");
        if (!dosya.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                String[] v = satir.split(";");
                urunListesi.add(new Urun(Integer.parseInt(v[0]), v[1], v[2], 
                        Double.parseDouble(v[3]), Integer.parseInt(v[4]), Double.parseDouble(v[5])));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void verileriKaydet() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("urunler_" + aktifKullanici + ".txt"))) {
            for (Urun u : urunListesi) {
                bw.write(u.sira_no + ";" + u.urun_adi + ";" + u.kategori + ";" + 
                         u.fiyat + ";" + u.stok + ";" + u.alıs_fiyat);
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void karKaydet() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("kar_" + aktifKullanici + ".txt"))) {
            pw.print(toplamKar);
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void karYukle() {
        File f = new File("kar_" + aktifKullanici + ".txt");
        if (!f.exists()) { toplamKar = 0; return; }
        try (Scanner sc = new Scanner(f)) {
            if (sc.hasNextDouble()) toplamKar = sc.nextDouble();
        } catch (Exception e) { toplamKar = 0; }
    }

    
    public static void stokGuncelle(int id, int miktar, boolean satisMi) {
        for (Urun u : urunListesi) {
            if (u.sira_no == id) {
                if (satisMi) {
                    double urunKari = (u.fiyat - u.alıs_fiyat) * miktar;
                    toplamKar += urunKari;
                    u.stok -= miktar; 
                    karKaydet();
                } else {
                    u.stok += miktar; 
                }
                break;
            }
        }
        verileriKaydet();
    }

    public static void yeniUrunEkle(String ad, String kat, double satis, double alis, int stok) {
        int yeniId = urunListesi.size() + 1;
        urunListesi.add(new Urun(yeniId, ad, kat, satis, stok, alis));
        verileriKaydet();
    }
}