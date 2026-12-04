import javax.swing.*;
import java.awt.*;

/**
 * Tampilan (GUI) aplikasi Kamus Mini menggunakan Java Swing.
 */
public class KamusGUI extends JFrame {

    private final KamusData kamusData = new KamusData();

    private final JTextField txtKata = new JTextField(18);
    private final JTextField txtTerjemahan = new JTextField(18);
    private final JButton btnTerjemahkan = new JButton("Terjemahkan");
    private final JButton btnReset = new JButton("Reset");

    public KamusGUI() {
        super("Kamus Mini");
        buatTampilan();
        pasangEvent();

        pack();
        setResizable(false);                          // ukuran jendela tetap
        setLocationRelativeTo(null);                  // tampil di tengah layar
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void buatTampilan() {
        Color latar = new Color(0xC3, 0xCB, 0xDA);
        Font fontBiasa = new Font("SansSerif", Font.PLAIN, 14);

        JPanel root = new JPanel(new BorderLayout(0, 10));
        root.setBackground(latar);
        root.setBorder(BorderFactory.createEmptyBorder(20, 25, 12, 25));

        // --- Judul di bagian atas ---
        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 28));
        root.add(judul, BorderLayout.NORTH);

        // --- Form input dan hasil di tengah ---
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 6, 8, 6);
        c.anchor = GridBagConstraints.WEST;

        JLabel lblKata = new JLabel("Kata");
        lblKata.setFont(fontBiasa);
        JLabel lblTerjemahan = new JLabel("Terjemahan");
        lblTerjemahan.setFont(fontBiasa);
        txtKata.setFont(fontBiasa);
        txtTerjemahan.setFont(fontBiasa);
        txtTerjemahan.setEditable(false);             // hasil tidak bisa diketik

        c.gridx = 0; c.gridy = 0; form.add(lblKata, c);
        c.gridx = 1;              form.add(txtKata, c);
        c.gridx = 0; c.gridy = 1; form.add(lblTerjemahan, c);
        c.gridx = 1;              form.add(txtTerjemahan, c);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelTombol.setOpaque(false);
        panelTombol.add(btnTerjemahkan);
        panelTombol.add(Box.createHorizontalStrut(8));
        panelTombol.add(btnReset);
        c.gridx = 1; c.gridy = 2; form.add(panelTombol, c);

        root.add(form, BorderLayout.CENTER);

        // --- Footer kecil di bagian bawah ---
        JLabel footer = new JLabel("Copyright by Naufal 2026", SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
    }

    private void pasangEvent() {
        // Klik tombol Terjemahkan
        btnTerjemahkan.addActionListener(e -> terjemahkan());
        // Tekan Enter di kolom input = klik tombol
        txtKata.addActionListener(e -> terjemahkan());
        // Tombol Reset
        btnReset.addActionListener(e -> {
            txtKata.setText("");
            txtTerjemahan.setText("");
            txtKata.requestFocusInWindow();
        });
    }

    private void terjemahkan() {
        String input = txtKata.getText().trim();

        // Validasi: input kosong
        if (input.isEmpty()) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this,
                    "Masukkan kata terlebih dahulu",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // cari() melempar exception jika get() bernilai null
            String arti = kamusData.cari(input);
            txtTerjemahan.setText(arti);
        } catch (KataTidakDitemukanException ex) {
            // Tangkap exception lalu tampilkan peringatan
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }
}
