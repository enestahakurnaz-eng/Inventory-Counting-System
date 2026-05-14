import javax.swing.*;
import java.io.*;
import java.util.Scanner;

public class YetkiServisi {
    private static final String USER_DB = "kullanicilar.txt";

    public static void baslat() {
        String user = JOptionPane.showInputDialog("Kullanıcı Adı:");
        String pass = JOptionPane.showInputDialog("Şifre:");

        if (user == null || pass == null || user.isEmpty()) return;

        if (girisVeyaKayit(user, pass)) {
            VeriServisi.setAktifKullanici(user);
            SwingUtilities.invokeLater(() -> new KafeArayuz().setVisible(true));
        }
    }

    private static String kullaniciSorgula(String user) {
        try (Scanner sc = new Scanner(new File(USER_DB))) {
            while (sc.hasNextLine()) {
                String[] d = sc.nextLine().split(",");
                if (d[0].equals(user)) return d[1];
            }
        } catch (Exception e) {}
        return null;
    }
    private static boolean girisVeyaKayit(String user, String pass) {
        File f = new File(USER_DB);
        if (!f.exists()) { try { f.createNewFile(); } catch (IOException e) {} }

        String mevcutSifre = kullaniciSorgula(user);

        if (mevcutSifre == null) { 
            return yeniKayit(user, pass);
        } else if (mevcutSifre.equals(pass)) {
            return true;
        } else { 
            JOptionPane.showMessageDialog(null, "Hatalı Şifre!");
            return false;
        }
    }

    

    private static boolean yeniKayit(String user, String pass) {
        try (FileWriter fw = new FileWriter(USER_DB, true); PrintWriter pw = new PrintWriter(fw)) {
            pw.println(user + "," + pass);
            JOptionPane.showMessageDialog(null, "Yeni hesap başarıyla oluşturuldu!");
            return true;
        } catch (IOException e) { return false; }
    }
}