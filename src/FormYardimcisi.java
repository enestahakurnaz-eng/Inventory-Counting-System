import javax.swing.*;

public class FormYardimcisi {
    public static int urunEkleDialog(JTextField ad, JTextField kat, JTextField satis, JTextField alis, JTextField stok) {
        Object[] form = {
            "Ürün Adı:", ad,
            "Kategori:", kat,
            "Satış Fiyatı:", satis,
            "Alış Fiyatı:", alis,
            "Başlangıç Stoku:", stok
        };
        return JOptionPane.showConfirmDialog(null, form, "Yeni Ürün Ekle", JOptionPane.OK_CANCEL_OPTION);
    }
}