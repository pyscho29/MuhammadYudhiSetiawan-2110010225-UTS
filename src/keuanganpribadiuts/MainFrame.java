package keuanganpribadiuts;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

/**
 * Frame utama aplikasi Keuangan Pribadi (GUI).
 * Versi dengan header identitas + tampilan lebih rapi.
 */
public class MainFrame extends JFrame {

    private final TransaksiService transaksiService = new TransaksiService();
    private final TransaksiTableModel tableModel = new TransaksiTableModel(transaksiService);

    // Komponen form
    private JTextField txtTanggal;
    private JTextField txtDeskripsi;
    private JTextField txtJumlah;
    private JComboBox<String> cmbJenis;

    // Tabel
    private JTable tblTransaksi;

    // Tombol
    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersih;
    private JButton btnEkspor;
    private JButton btnImpor;

    // Ringkasan
    private JTextArea txtRingkasan;

    public MainFrame() {
        setTitle("Aplikasi Keuangan Pribadi");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        initComponents();
        initLayout();
        initListeners();
        updateRingkasan();
    }

    private void initComponents() {
        txtTanggal = new JTextField(10);
        txtDeskripsi = new JTextField(20);
        txtJumlah = new JTextField(10);
        cmbJenis = new JComboBox<>(new String[]{"PEMASUKAN", "PENGELUARAN"});

        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnBersih = new JButton("Bersihkan");
        btnEkspor = new JButton("Ekspor (.txt)");
        btnImpor = new JButton("Impor (.txt)");

        tblTransaksi = new JTable(tableModel);
        tblTransaksi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblTransaksi.setFillsViewportHeight(true);

        txtRingkasan = new JTextArea(4, 30);
        txtRingkasan.setEditable(false);
        txtRingkasan.setFont(new Font("Monospaced", Font.PLAIN, 12));
    }

    private void initLayout() {
        // ========== HEADER IDENTITAS ==========
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelHeader.setBackground(new Color(33, 150, 243)); // biru soft

        JLabel lblTitle = new JLabel("Aplikasi Keuangan Pribadi");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));

        JLabel lblNama = new JLabel("Dibuat oleh: Muhammad Yudhi Setiawan");
        lblNama.setForeground(Color.WHITE);
        lblNama.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel lblNpm = new JLabel("NPM: 2110010225");
        lblNpm.setForeground(Color.WHITE);
        lblNpm.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel panelHeaderText = new JPanel();
        panelHeaderText.setOpaque(false);
        panelHeaderText.setLayout(new BoxLayout(panelHeaderText, BoxLayout.Y_AXIS));
        panelHeaderText.add(lblTitle);
        panelHeaderText.add(Box.createVerticalStrut(5));
        panelHeaderText.add(lblNama);
        panelHeaderText.add(lblNpm);

        panelHeader.add(panelHeaderText, BorderLayout.WEST);

        // ========== FORM INPUT ==========
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Input Transaksi"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        // Tanggal
        gbc.gridx = 0; gbc.gridy = row;
        panelForm.add(new JLabel("Tanggal (YYYY-MM-DD)"), gbc);
        gbc.gridx = 1;
        panelForm.add(txtTanggal, gbc);

        // Deskripsi
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panelForm.add(new JLabel("Deskripsi"), gbc);
        gbc.gridx = 1;
        panelForm.add(txtDeskripsi, gbc);

        // Jenis
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panelForm.add(new JLabel("Jenis"), gbc);
        gbc.gridx = 1;
        panelForm.add(cmbJenis, gbc);

        // Jumlah
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        panelForm.add(new JLabel("Jumlah"), gbc);
        gbc.gridx = 1;
        panelForm.add(txtJumlah, gbc);

        // Tombol CRUD
        row++;
        JPanel panelCrud = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCrud.add(btnTambah);
        panelCrud.add(btnUbah);
        panelCrud.add(btnHapus);
        panelCrud.add(btnBersih);

        gbc.gridx = 0; gbc.gridy = row; gbc.gridwidth = 2;
        panelForm.add(panelCrud, gbc);

        // Bungkus header + form jadi satu panel atas
        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.add(panelHeader, BorderLayout.NORTH);
        panelAtas.add(panelForm, BorderLayout.CENTER);

        // ========== TABEL ==========
        JScrollPane scrollTable = new JScrollPane(tblTransaksi);
        scrollTable.setBorder(BorderFactory.createTitledBorder("Daftar Transaksi"));

        // ========== RINGKASAN + EKSPOR/IMPOR ==========
        JPanel panelRingkasan = new JPanel(new BorderLayout());
        panelRingkasan.setBorder(BorderFactory.createTitledBorder("Ringkasan Keuangan"));
        panelRingkasan.add(new JScrollPane(txtRingkasan), BorderLayout.CENTER);

        JPanel panelFile = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelFile.add(btnImpor);
        panelFile.add(btnEkspor);

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panelBawah.add(panelRingkasan, BorderLayout.CENTER);
        panelBawah.add(panelFile, BorderLayout.SOUTH);

        // ========== SUSUN KE FRAME ==========
        JPanel panelUtama = new JPanel(new BorderLayout());
        panelUtama.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        panelUtama.add(panelAtas, BorderLayout.NORTH);
        panelUtama.add(scrollTable, BorderLayout.CENTER);
        panelUtama.add(panelBawah, BorderLayout.SOUTH);

        setContentPane(panelUtama);
    }

    private void initListeners() {
        btnTambah.addActionListener(e -> tambahTransaksi());
        btnUbah.addActionListener(e -> ubahTransaksi());
        btnHapus.addActionListener(e -> hapusTransaksi());
        btnBersih.addActionListener(e -> bersihkanForm());

        btnEkspor.addActionListener(e -> eksporData());
        btnImpor.addActionListener(e -> imporData());

        tblTransaksi.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = tblTransaksi.getSelectedRow();
                if (row >= 0) {
                    isiFormDariTabel(row);
                }
            }
        });
    }

    private void tambahTransaksi() {
        try {
            Transaksi t = bacaForm();
            transaksiService.add(t);
            tableModel.reload();
            updateRingkasan();
            bersihkanForm();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Input tidak valid",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void ubahTransaksi() {
        int row = tblTransaksi.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan diubah terlebih dahulu.");
            return;
        }
        try {
            Transaksi t = bacaForm();
            transaksiService.update(row, t);
            tableModel.reload();
            updateRingkasan();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Input tidak valid",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void hapusTransaksi() {
        int row = tblTransaksi.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus terlebih dahulu.");
            return;
        }
        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus transaksi ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );
        if (konfirmasi == JOptionPane.YES_OPTION) {
            transaksiService.delete(row);
            tableModel.reload();
            updateRingkasan();
            bersihkanForm();
        }
    }

    private void bersihkanForm() {
        txtTanggal.setText("");
        txtDeskripsi.setText("");
        txtJumlah.setText("");
        cmbJenis.setSelectedIndex(0);
        tblTransaksi.clearSelection();
    }

    private Transaksi bacaForm() {
        String tanggal = txtTanggal.getText().trim();
        String deskripsi = txtDeskripsi.getText().trim();
        String jumlahStr = txtJumlah.getText().trim();

        if (tanggal.isEmpty() || deskripsi.isEmpty() || jumlahStr.isEmpty()) {
            throw new IllegalArgumentException("Semua field harus diisi.");
        }

        double jumlah;
        try {
            jumlah = Double.parseDouble(jumlahStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Jumlah harus berupa angka.");
        }

        if (jumlah < 0) {
            throw new IllegalArgumentException("Jumlah tidak boleh negatif.");
        }

        String jenisStr = (String) cmbJenis.getSelectedItem();
        Transaksi.JenisTransaksi jenis = Transaksi.JenisTransaksi.valueOf(jenisStr);

        return new Transaksi(tanggal, deskripsi, jumlah, jenis);
    }

    private void isiFormDariTabel(int row) {
        Transaksi t = tableModel.getTransaksiAt(row);
        txtTanggal.setText(t.getTanggal());
        txtDeskripsi.setText(t.getDeskripsi());
        txtJumlah.setText(String.valueOf(t.getJumlah()));
        cmbJenis.setSelectedItem(t.getJenis().name());
    }

    private void updateRingkasan() {
        double pemasukan = transaksiService.getTotalPemasukan();
        double pengeluaran = transaksiService.getTotalPengeluaran();
        double saldo = transaksiService.getSaldo();

        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Total Pemasukan : Rp %,.2f%n", pemasukan));
        sb.append(String.format("Total Pengeluaran: Rp %,.2f%n", pengeluaran));
        sb.append(String.format("Saldo Akhir      : Rp %,.2f%n", saldo));

        txtRingkasan.setText(sb.toString());
    }

    private void eksporData() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Simpan data ke file");
        int result = chooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                FileStorage.simpanKeFile(file, transaksiService.findAll());
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke file.");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Gagal menyimpan file: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void imporData() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Muat data dari file");
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                java.util.List<Transaksi> list = FileStorage.muatDariFile(file);
                transaksiService.replaceAll(list);
                tableModel.reload();
                updateRingkasan();
                JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari file.");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this,
                        "Gagal membaca file: " + e.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
