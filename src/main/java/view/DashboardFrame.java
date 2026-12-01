
package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import javax.swing.*;
import model.User;
import report.ReportService;
import util.UserSession;
import util.WindowManager;

public class DashboardFrame extends JFrame {
    private JLabel lblUser;
    private JLabel lblRole;

    private JMenu menuMaster;
    private JMenu menuTransaksi;
    private JMenu menuLaporan;
    private JMenu menuKeluar;

    private JMenuItem miPeserta;
    private JMenuItem miInstruktur;
    private JMenuItem miKursus;
    private JMenuItem miKelas;

    private JMenuItem miPendaftaran;
    private JMenuItem miPembayaran;

    private JMenuItem miLaporanPeserta;
    private JMenuItem miLaporanPendaftaran;
    private JMenuItem miLaporanPembayaran;

    private JMenuItem miProfil;
    private JMenuItem miLogout;
    private JMenuItem miTutup;

    public DashboardFrame() {
        initComponents();
        setLocationRelativeTo(null);
        applySession();
    }

    private void initComponents() {
        setTitle("Dashboard - SIKURSUS Desktop");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(750, 500);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(2, 132, 199));
        menuBar.setOpaque(true);

        // MENU MASTER
        menuMaster = new JMenu("Master");
        menuMaster.setForeground(Color.WHITE);

        miPeserta = new JMenuItem("Peserta");
        miInstruktur = new JMenuItem("Instruktur");
        miKursus = new JMenuItem("Kursus");
        miKelas = new JMenuItem("Kelas");

        miPeserta.setIcon(loadIcon("/icons/peserta.png"));
        miInstruktur.setIcon(loadIcon("/icons/instruktur.png"));
        miKursus.setIcon(loadIcon("/icons/kursus.png"));
        miKelas.setIcon(loadIcon("/icons/kelas.png"));

        miPeserta.setIconTextGap(10);
        miInstruktur.setIconTextGap(10);
        miKursus.setIconTextGap(10);
        miKelas.setIconTextGap(10);

        menuMaster.add(miPeserta);
        menuMaster.add(miInstruktur);
        menuMaster.add(miKursus);
        menuMaster.add(miKelas);
        menuBar.add(menuMaster);

        // MENU TRANSAKSI
        menuTransaksi = new JMenu("Transaksi");
        menuTransaksi.setForeground(Color.WHITE);

        miPendaftaran = new JMenuItem("Pendaftaran");
        miPembayaran = new JMenuItem("Pembayaran");

        menuTransaksi.add(miPendaftaran);
        menuTransaksi.add(miPembayaran);
        menuBar.add(menuTransaksi);

        // MENU LAPORAN
        menuLaporan = new JMenu("Laporan");
        menuLaporan.setForeground(Color.WHITE);

        miLaporanPeserta = new JMenuItem("Laporan Peserta");
        miLaporanPendaftaran = new JMenuItem("Laporan Pendaftaran");
        miLaporanPembayaran = new JMenuItem("Laporan Pembayaran");

        menuLaporan.add(miLaporanPeserta);
        menuLaporan.add(miLaporanPendaftaran);
        menuLaporan.add(miLaporanPembayaran);
        menuBar.add(menuLaporan);

        // MENU KELUAR
        menuKeluar = new JMenu("Keluar");
        menuKeluar.setForeground(Color.WHITE);

        miProfil = new JMenuItem("Profil Saya");
        miLogout = new JMenuItem("Logout");
        miTutup = new JMenuItem("Tutup Aplikasi");

        menuKeluar.add(miProfil);
        menuKeluar.addSeparator();
        menuKeluar.add(miLogout);
        menuKeluar.addSeparator();
        menuKeluar.add(miTutup);

        menuBar.add(menuKeluar);

        setJMenuBar(menuBar);

        // PANEL OUTER
        JPanel panelOuterWrapper = new JPanel(new BorderLayout());
        panelOuterWrapper.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15),
                BorderFactory.createLineBorder(new Color(200, 215, 230))
        ));
        panelOuterWrapper.setBackground(new Color(245, 248, 250));

        // PANEL CONTAINER
        JPanel panelContainer = new JPanel(new BorderLayout());
        panelContainer.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );
        panelContainer.setBackground(Color.WHITE);

        // HEADER
        JPanel panelTopHeader = new JPanel(new BorderLayout());
        panelTopHeader.setBackground(Color.WHITE);
        panelTopHeader.setBorder(
                BorderFactory.createEmptyBorder(0, 0, 10, 0)
        );

        JPanel panelTitleGroup = new JPanel();
        panelTitleGroup.setLayout(
                new BoxLayout(panelTitleGroup, BoxLayout.Y_AXIS)
        );
        panelTitleGroup.setBackground(Color.WHITE);

        JLabel lblAppTitle = new JLabel("SIKURSUS Desktop");
        lblAppTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblAppTitle.setForeground(new Color(2, 132, 199));

        panelTitleGroup.add(lblAppTitle);
        panelTitleGroup.add(Box.createVerticalStrut(3));

        JLabel lblSubTitle = new JLabel(
                "Sistem Informasi Manajemen Kursus & Pelatihan"
        );
        lblSubTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubTitle.setForeground(Color.GRAY);

        panelTitleGroup.add(lblSubTitle);
        panelTopHeader.add(panelTitleGroup, BorderLayout.WEST);

        // INFORMASI USER
        JPanel panelUserRole = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 5, 0)
        );
        panelUserRole.setBackground(Color.WHITE);

        lblUser = new JLabel("User: admin");
        lblRole = new JLabel(" | Role: ADMIN");

        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblRole.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        panelUserRole.add(lblUser);
        panelUserRole.add(lblRole);

        panelTopHeader.add(panelUserRole, BorderLayout.EAST);

        JPanel panelHeaderAndSeparator = new JPanel(new BorderLayout());
        panelHeaderAndSeparator.setBackground(Color.WHITE);

        panelHeaderAndSeparator.add(
                panelTopHeader, BorderLayout.NORTH
        );

        JSeparator separator = new JSeparator();
        separator.setForeground(new Color(200, 200, 200));

        panelHeaderAndSeparator.add(
                separator, BorderLayout.CENTER
        );

        panelContainer.add(
                panelHeaderAndSeparator, BorderLayout.NORTH
        );

        // AREA DASHBOARD
        JPanel panelCenterArea = new JPanel(new GridBagLayout());
        panelCenterArea.setBackground(Color.WHITE);

        JLabel lblCenterText = new JLabel(
                "Area dashboard / ringkasan aplikasi"
        );
        lblCenterText.setFont(
                new Font("Segoe UI", Font.PLAIN, 14)
        );
        lblCenterText.setForeground(Color.GRAY);

        panelCenterArea.add(lblCenterText);
        panelContainer.add(panelCenterArea, BorderLayout.CENTER);

        panelOuterWrapper.add(
                panelContainer, BorderLayout.CENTER
        );
        add(panelOuterWrapper, BorderLayout.CENTER);

        // POPUP DASHBOARD
        JPopupMenu popupDashboard = new JPopupMenu();

        JMenuItem miTentang = new JMenuItem("Tentang Aplikasi");
        JMenuItem miRefresh = new JMenuItem("Refresh");

        popupDashboard.add(miTentang);
        popupDashboard.add(miRefresh);

        panelOuterWrapper.setComponentPopupMenu(popupDashboard);

        // BACKGROUND MENU MASTER
        Color menuBgColor = Color.WHITE;

        miPeserta.setBackground(menuBgColor);
        miPeserta.setOpaque(true);

        miInstruktur.setBackground(menuBgColor);
        miInstruktur.setOpaque(true);

        miKursus.setBackground(menuBgColor);
        miKursus.setOpaque(true);

        miKelas.setBackground(menuBgColor);
        miKelas.setOpaque(true);

        // EVENT NAVIGASI MASTER
        miPeserta.addActionListener(e ->
                WindowManager.open(
                        MasterPeserta.class, MasterPeserta::new
                )
        );

        miInstruktur.addActionListener(e ->
                WindowManager.open(
                        InstrukturFrame.class, InstrukturFrame::new
                )
        );

        miKursus.addActionListener(e ->
                WindowManager.open(
                        KursusFrame.class, KursusFrame::new
                )
        );

        miKelas.addActionListener(e ->
                WindowManager.open(
                        KelasFrame.class, KelasFrame::new
                )
        );

        // EVENT TRANSAKSI
        miPendaftaran.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Modul Pendaftaran sedang dikembangkan pada tahap project berikutnya."
                )
        );

        miPembayaran.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Modul Pembayaran sedang dikembangkan pada tahap project berikutnya."
                )
        );

        // EVENT LAPORAN
        miLaporanPeserta.addActionListener(e ->
                ReportService.tampilkanLaporanPeserta()
        );

        miLaporanPendaftaran.addActionListener(e ->
                bukaLaporanPendaftaran()
        );

        miLaporanPembayaran.addActionListener(e ->
                bukaLaporanPembayaran()
        );

        // EVENT PROFIL SAYA
        miProfil.addActionListener(e -> {
            new ProfilFrame().setVisible(true);
        });

        // EVENT LOGOUT DAN TUTUP
        miLogout.addActionListener(this::miLogoutActionPerformed);
        miTutup.addActionListener(this::miTutupActionPerformed);

        miTentang.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "SIKURSUS Desktop\nProject PBO Program Studi Informatika"
                )
        );

        miRefresh.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this, "Dashboard berhasil direfresh."
                )
        );
    }

    // LAPORAN PENDAFTARAN
    private void bukaLaporanPendaftaran() {
        String idStr = JOptionPane.showInputDialog(
                this,
                "Masukkan ID Pendaftaran (angka):",
                "1"
        );

        if (idStr == null) return;

        idStr = idStr.trim();

        if (idStr.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "ID Pendaftaran wajib diisi berupa angka.",
                    "Validasi ID",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        Integer idPendaftaran;

        try {
            idPendaftaran = Integer.valueOf(idStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "ID Pendaftaran harus berupa angka bulat.",
                    "Format ID Salah",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ReportService.cetakPendaftaran(idPendaftaran);
    }

    // LAPORAN PEMBAYARAN
    private void bukaLaporanPembayaran() {
        String awalStr = JOptionPane.showInputDialog(
                this,
                "Masukkan Tanggal Awal (yyyy-MM-dd):",
                "2026-11-01"
        );

        if (awalStr == null) return;

        String akhirStr = JOptionPane.showInputDialog(
                this,
                "Masukkan Tanggal Akhir (yyyy-MM-dd):",
                "2026-11-30"
        );

        if (akhirStr == null) return;

        awalStr = awalStr.trim();
        akhirStr = akhirStr.trim();

        if (awalStr.isEmpty() || akhirStr.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Tanggal awal dan tanggal akhir wajib diisi.",
                    "Validasi Tanggal",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        java.sql.Date tanggalAwal;
        java.sql.Date tanggalAkhir;

        try {
            tanggalAwal = java.sql.Date.valueOf(awalStr);
            tanggalAkhir = java.sql.Date.valueOf(akhirStr);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Format tanggal harus yyyy-MM-dd.",
                    "Format Tanggal Salah",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (tanggalAwal.after(tanggalAkhir)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Tanggal awal tidak boleh setelah tanggal akhir.",
                    "Validasi Rentang Tanggal",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        ReportService.cetakPembayaran(
                tanggalAwal, tanggalAkhir
        );
    }

    // LOAD ICON
    private ImageIcon loadIcon(String path) {
        URL url = getClass().getResource(path);

        if (url == null) {
            System.err.println("Icon tidak ditemukan: " + path);
            return null;
        }

        ImageIcon originalIcon = new ImageIcon(url);

        Image scaledImage = originalIcon.getImage()
                .getScaledInstance(
                        40, 20, Image.SCALE_SMOOTH
                );

        return new ImageIcon(scaledImage);
    }

    // SESSION USER
    private void applySession() {
        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Session tidak ditemukan. Silakan login ulang."
            );

            dispose();

            SwingUtilities.invokeLater(() ->
                    new LoginFrame().setVisible(true)
            );
            return;
        }

        lblUser.setText("User: " + user.getUsername());
        lblRole.setText(" | Role: " + user.getRole());

        boolean admin = user.isAdmin();

        miInstruktur.setEnabled(admin);
        miKursus.setEnabled(admin);
        miKelas.setEnabled(admin);

        miPeserta.setEnabled(true);
        menuTransaksi.setEnabled(true);
        menuLaporan.setEnabled(true);
    }

    // LOGOUT
    private void miLogoutActionPerformed(ActionEvent evt) {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Logout dari aplikasi?",
                "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            WindowManager.closeAll();
            UserSession.clear();
            dispose();

            SwingUtilities.invokeLater(() ->
                    new LoginFrame().setVisible(true)
            );
        }
    }

    // TUTUP APLIKASI
    private void miTutupActionPerformed(ActionEvent evt) {
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Tutup aplikasi SIKURSUS?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
