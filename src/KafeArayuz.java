import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class KafeArayuz extends JFrame {
    private JTable urunTablosu;
    private DefaultTableModel tabloModeli;
    private JLabel lblKar;

    public KafeArayuz() {
        setupWindow();
        initComponents();
        tabloyuGuncelle();
    }

    private void setupWindow() {
        setTitle("Kafe Yönetim Paneli");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        JLabel baslik = new JLabel("KAFE STOK TAKİP SİSTEMİ", SwingConstants.CENTER);
        baslik.setFont(new Font("Arial", Font.BOLD, 20));
        add(baslik, BorderLayout.NORTH);

        String[] kolonlar = {"ID", "Ürün Adı", "Kategori", "Satış Fiyatı", "Alış Fiyatı", "Stok"};
        tabloModeli = new DefaultTableModel(kolonlar, 0);
        urunTablosu = new JTable(tabloModeli);
        add(new JScrollPane(urunTablosu), BorderLayout.CENTER);

        lblKar = new JLabel("Toplam Kâr: 0.00 TL");
        lblKar.setFont(new Font("Arial", Font.BOLD, 15));
        lblKar.setForeground(new Color(0, 100, 0));
        lblKar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel butonPaneli = new JPanel();
        JButton btnListele = new JButton("1 - Listele");
        JButton btnSatis = new JButton("2 - Satış Yap");
        JButton btnStokEkle = new JButton("3 - Stok Ekle");
        JButton btnYeniUrun = new JButton("4 - Yeni Ürün Ekle");

        btnListele.addActionListener(e -> tabloyuGuncelle());
        
        
        btnSatis.addActionListener(e -> {
            int satir = urunTablosu.getSelectedRow();
            if (satir != -1) {
                String miktarStr = JOptionPane.showInputDialog("Kaç adet satıldı?");
                if (miktarStr != null && !miktarStr.isEmpty()) {
                    try {
                        
                        int miktar = Integer.parseInt(miktarStr);
                        if (miktar <= 0) throw new Exception(); 
                        
                        VeriServisi.stokGuncelle((int) tabloModeli.getValueAt(satir, 0), miktar, true);
                        tabloyuGuncelle();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(this, "Hata: Lütfen geçerli bir tam sayı girin!", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        btnStokEkle.addActionListener(e -> {
            int satir = urunTablosu.getSelectedRow();
            if (satir != -1) {
                String miktarStr = JOptionPane.showInputDialog("Kaç adet eklendi?");
                if (miktarStr != null) {
                    try {
                        int miktar = Integer.parseInt(miktarStr);
                        VeriServisi.stokGuncelle((int) tabloModeli.getValueAt(satir, 0), miktar, false);
                        tabloyuGuncelle();
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Hata: Stok miktarı tam sayı olmalıdır!", "Giriş Hatası", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnYeniUrun.addActionListener(e -> {
            JTextField ad = new JTextField(), kat = new JTextField(), satis = new JTextField(), alis = new JTextField(), stok = new JTextField();
            if (FormYardimcisi.urunEkleDialog(ad, kat, satis, alis, stok) == JOptionPane.OK_OPTION) {
                try {
                    double satisFiyati = Double.parseDouble(satis.getText());
                    double alisFiyati = Double.parseDouble(alis.getText());
                    int stokMiktari = Integer.parseInt(stok.getText());

                    VeriServisi.yeniUrunEkle(ad.getText(), kat.getText(), satisFiyati, alisFiyati, stokMiktari);
                    tabloyuGuncelle();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Hata: Fiyatlar sayı, stok ise tam sayı olmalıdır!", "Format Hatası", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        butonPaneli.add(btnListele); 
        butonPaneli.add(btnSatis); 
        butonPaneli.add(btnStokEkle); 
        butonPaneli.add(btnYeniUrun);

        JPanel altPanel = new JPanel(new BorderLayout());
        altPanel.add(lblKar, BorderLayout.NORTH);
        altPanel.add(butonPaneli, BorderLayout.SOUTH);
        add(altPanel, BorderLayout.SOUTH);
    }

    private void tabloyuGuncelle() {
        tabloModeli.setRowCount(0);
        for (Urun u : VeriServisi.urunListesi) {
            tabloModeli.addRow(new Object[]{u.sira_no, u.urun_adi, u.kategori, u.fiyat, u.alıs_fiyat, u.stok});
        }
        lblKar.setText("Toplam Kâr: " + String.format("%.2f", VeriServisi.toplamKar) + " TL");
    }
}