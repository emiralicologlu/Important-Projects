package helloworld;



import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class TravelAppGUI_GUNCEL extends JFrame {
    private List<String> sehirler = new ArrayList<>();
    private JComboBox<String> neredenCombo, nereyeCombo, saatCombo;
    private UlasimTuru secilenUlasimTuru;
    private JTextField adAlani, soyadAlani, tcAlani;
    private String kullaniciAdi;
    private JLabel toplamUcretEtiketi;
    private List<JToggleButton> secilenKoltuklar = new ArrayList<>();

    enum UlasimTuru {
        OTOBUS("Otobüs"), UCAK("Uçak");
        private final String etiket;
        UlasimTuru(String etiket) { this.etiket = etiket; }
        public String toString() { return etiket; }
    }

    public TravelAppGUI_GUNCEL() {
        setTitle("Sefer Rezervasyon Sistemi");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        sehirleriYukle();
        girisEkrani();
    }

    private void sehirleriYukle() {
        String[] gercekSehirler = {
            "Adana", "Adıyaman", "Afyonkarahisar", "Ağrı", "Amasya", "Ankara", "Antalya", "Artvin", "Aydın", "Balıkesir",
            "Bilecik", "Bingöl", "Bitlis", "Bolu", "Burdur", "Bursa", "Çanakkale", "Çankırı", "Çorum", "Denizli",
            "Diyarbakır", "Edirne", "Elazığ", "Erzincan", "Erzurum", "Eskişehir", "Gaziantep", "Giresun", "Gümüşhane", "Hakkari",
            "Hatay", "Isparta", "Mersin", "İstanbul", "İzmir", "Kars", "Kastamonu", "Kayseri", "Kırklareli", "Kırşehir",
            "Kocaeli", "Konya", "Kütahya", "Malatya", "Manisa", "Kahramanmaraş", "Mardin", "Muğla", "Muş", "Nevşehir",
            "Niğde", "Ordu", "Rize", "Sakarya", "Samsun", "Siirt", "Sinop", "Sivas", "Tekirdağ", "Tokat",
            "Trabzon", "Tunceli", "Şanlıurfa", "Uşak", "Van", "Yozgat", "Zonguldak", "Aksaray", "Bayburt", "Karaman",
            "Kırıkkale", "Batman", "Şırnak", "Bartın", "Ardahan", "Iğdır", "Yalova", "Karabük", "Kilis", "Osmaniye", "Düzce"
        };
        sehirler.addAll(List.of(gercekSehirler));
    }

    private void girisEkrani() {
        JPanel panel = new JPanel(new GridLayout(5, 2));
        adAlani = new JTextField();
        soyadAlani = new JTextField();
        tcAlani = new JTextField();

        panel.add(new JLabel("Ad:")); panel.add(adAlani);
        panel.add(new JLabel("Soyad:")); panel.add(soyadAlani);
        panel.add(new JLabel("TC Kimlik No:")); panel.add(tcAlani);

        JButton girisButon = new JButton("Giriş Yap");
        panel.add(new JLabel()); panel.add(girisButon);

        setContentPane(panel);
        revalidate();

        girisButon.addActionListener(e -> {
            String ad = adAlani.getText().trim();
            String soyad = soyadAlani.getText().trim();
            String tc = tcAlani.getText().trim();
            if (!ad.matches("[a-zA-ZçÇğĞıİöÖşŞüÜ]+") ||
                !soyad.matches("[a-zA-ZçÇğĞıİöÖşŞüÜ]+") ||
                !tc.matches("\\d{11}")) {
                JOptionPane.showMessageDialog(this, "Lütfen geçerli bilgiler giriniz.");
            } else {
                kullaniciAdi = ad + " " + soyad;
                sehirSecimEkrani();
            }
        });
    }

    private void sehirSecimEkrani() {
        JPanel panel = new JPanel(new GridLayout(4, 2));
        neredenCombo = new JComboBox<>(sehirler.toArray(new String[0]));
        nereyeCombo = new JComboBox<>(sehirler.toArray(new String[0]));

        JComboBox<UlasimTuru> ulasimCombo = new JComboBox<>(UlasimTuru.values());
        JButton devamButon = new JButton("Devam Et");
        JButton geriButon = new JButton("Geri");

        panel.add(new JLabel("Nereden:")); panel.add(neredenCombo);
        panel.add(new JLabel("Nereye:")); panel.add(nereyeCombo);
        panel.add(new JLabel("Ulaşım Türü:")); panel.add(ulasimCombo);
        panel.add(geriButon); panel.add(devamButon);

        setContentPane(panel);
        revalidate();

        devamButon.addActionListener(e -> {
            if (neredenCombo.getSelectedItem().equals(nereyeCombo.getSelectedItem())) {
                JOptionPane.showMessageDialog(this, "Lütfen farklı şehirler seçin.");
            } else {
                secilenUlasimTuru = (UlasimTuru) ulasimCombo.getSelectedItem();
                seferSecimEkrani();
            }
        });

        geriButon.addActionListener(e -> girisEkrani());
    }

    private void seferSecimEkrani() {
        JPanel panel = new JPanel(new GridLayout(4, 1));

        List<String> tarihSecenekleri = new ArrayList<>();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        for (int i = 0; i <= 6; i++) {
            LocalDateTime tarih = LocalDateTime.now().plusDays(i);
            tarihSecenekleri.add(dtf.format(tarih));
        }
        JComboBox<String> tarihCombo = new JComboBox<>(tarihSecenekleri.toArray(new String[0]));

        String[] saatler = {
            "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
            "12:00", "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30",
            "16:00", "16:30", "17:00", "17:30", "18:00", "18:30", "19:00", "19:30",
            "20:00", "20:30", "21:00", "21:30", "22:00", "22:30", "23:00", "23:30"
        };
        saatCombo = new JComboBox<>(saatler);

        JButton koltukSecBtn = new JButton("Koltuk Seçimi");
        JButton geriBtn = new JButton("Geri");

        panel.add(new JLabel("Sefer Tarihini Seçin:"));
        panel.add(tarihCombo);
        panel.add(new JLabel("Sefer Saatini Seçin:"));
        panel.add(saatCombo);

        JPanel butonPanel = new JPanel();
        butonPanel.add(geriBtn);
        butonPanel.add(koltukSecBtn);
        panel.add(butonPanel);

        setContentPane(panel);
        revalidate();

        koltukSecBtn.addActionListener(e -> koltukSecimiEkrani((String) tarihCombo.getSelectedItem()));
        geriBtn.addActionListener(e -> sehirSecimEkrani());
    }

    private void koltukSecimiEkrani(String secilenTarih) {
        secilenKoltuklar.clear();
        JFrame koltukPenceresi = new JFrame("Koltuk Seçimi - Otobüs");
        koltukPenceresi.setSize(800, 600);
        koltukPenceresi.setLayout(new BorderLayout());

        JPanel koltukPaneli = new JPanel(new GridLayout(11, 5, 10, 10));
        int koltukNo = 1;
        List<Integer> yerlesim = List.of(
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 1, 0, 1, 1,
            1, 0, 0, 0, 1,
            1, 1, 1, 1, 1
        );

        for (Integer y : yerlesim) {
            if (y == 1) {
                String etiket = String.valueOf(koltukNo++);
                JToggleButton btn = new JToggleButton(etiket);
                btn.addItemListener(ev -> {
                    if (ev.getStateChange() == ItemEvent.SELECTED) {
                        if (secilenKoltuklar.size() >= 5) {
                            btn.setSelected(false);
                            JOptionPane.showMessageDialog(koltukPenceresi, "En fazla 5 koltuk seçebilirsiniz.");
                            return;
                        }
                        secilenKoltuklar.add(btn);
                    } else {
                        secilenKoltuklar.remove(btn);
                    }
                    ucretiGuncelle();
                });
                koltukPaneli.add(btn);
            } else {
                koltukPaneli.add(new JLabel());
            }
        }

        JPanel altPanel = new JPanel(new BorderLayout());
        toplamUcretEtiketi = new JLabel("Toplam Ücret: 0 TL");
        JButton onaylaBtn = new JButton("Onayla");

        onaylaBtn.addActionListener((ActionEvent e) -> {
            if (secilenKoltuklar.isEmpty()) {
                JOptionPane.showMessageDialog(koltukPenceresi, "Lütfen en az bir koltuk seçin.");
                return;
            }
            int fiyat = 150;
            List<String> secilen = secilenKoltuklar.stream().map(AbstractButton::getText).toList();
            String cikti = "Sefer Kaydı:\n" +
                    "Ad: " + kullaniciAdi + "\n" +
                    "Sefer: " + neredenCombo.getSelectedItem() + " → " + nereyeCombo.getSelectedItem() + "\n" +
                    "Tarih: " + secilenTarih + " " + saatCombo.getSelectedItem() + "\n" +
                    "Koltuklar: " + String.join(", ", secilen) + "\n" +
                    "Toplam Ücret: " + (fiyat * secilen.size()) + " TL\n" +
                    "Kayıt Zamanı: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")) + "\n--------------------------\n";
            try (FileWriter writer = new FileWriter("rezervasyon_kaydi.txt", true)) {
                writer.write(cikti);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            JOptionPane.showMessageDialog(koltukPenceresi, cikti);
            koltukPenceresi.dispose();
            System.exit(0);
        });

        altPanel.add(toplamUcretEtiketi, BorderLayout.WEST);
        altPanel.add(onaylaBtn, BorderLayout.EAST);

        koltukPenceresi.add(new JScrollPane(koltukPaneli), BorderLayout.CENTER);
        koltukPenceresi.add(altPanel, BorderLayout.SOUTH);
        koltukPenceresi.setVisible(true);
    }

    private void ucretiGuncelle() {
        int fiyat = 150;
        toplamUcretEtiketi.setText("Toplam Ücret: " + (fiyat * secilenKoltuklar.size()) + " TL");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TravelAppGUI_GUNCEL().setVisible(true));
    }
}
