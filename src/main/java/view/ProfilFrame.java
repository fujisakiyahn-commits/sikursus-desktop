package view;

import dao.UserDAO;
import model.User;
import util.UserSession;

import java.awt.*;
import java.io.File;
import java.sql.SQLException;
import javax.swing.*;

public class ProfilFrame extends JFrame {

    private final UserDAO userDAO = new UserDAO();
    private final int idUser;

    private JTextField txtUsername, txtNama, txtEmail, txtNoHp, txtFoto;
    private JLabel lblRole, lblStatus;
    private JLabel lblFotoPreview;
    private JPasswordField txtPasswordLama, txtPasswordBaru, txtKonfirmasi;

    public ProfilFrame() {
        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(null, "Session tidak ditemukan.");
            idUser = -1;
            dispose();
            return;
        }

        idUser = user.getIdUser();

        setTitle("Profil Saya - SIKURSUS");
        setSize(650, 560);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadProfile();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panel.setBackground(new Color(245, 248, 250));

        JLabel title = new JLabel("Profil Saya");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(new Color(2, 132, 199));

        panel.add(title, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Edit Profil", buatPanelProfil());
        tabs.addTab("Ganti Password", buatPanelPassword());

        panel.add(tabs, BorderLayout.CENTER);
        add(panel);
    }

    private JPanel buatPanelProfil() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        txtUsername = new JTextField();
        txtUsername.setEditable(false);

        lblRole = new JLabel();
        lblStatus = new JLabel();

        txtNama = new JTextField();
        txtEmail = new JTextField();
        txtNoHp = new JTextField();
        txtFoto = new JTextField();
        txtFoto.setEditable(false);

        JButton btnFoto = new JButton("Pilih Foto");
        btnFoto.addActionListener(e -> pilihFoto());

        JButton btnSimpan = new JButton("Simpan Perubahan");
        btnSimpan.addActionListener(e -> simpanProfil());

        lblFotoPreview = new JLabel("Foto", SwingConstants.CENTER);
        lblFotoPreview.setPreferredSize(new Dimension(110, 130));
        lblFotoPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        GridBagConstraints cFoto = new GridBagConstraints();
        cFoto.gridx = 2;
        cFoto.gridy = 0;
        cFoto.gridheight = 4;
        cFoto.insets = new Insets(6, 15, 6, 6);
        cFoto.anchor = GridBagConstraints.NORTH;
        p.add(lblFotoPreview, cFoto);

        int row = 0;
        tambahBaris(p, c, row++, "Username", txtUsername);
        tambahBaris(p, c, row++, "Role", lblRole);
        tambahBaris(p, c, row++, "Status", lblStatus);
        tambahBaris(p, c, row++, "Nama Lengkap", txtNama);
        tambahBaris(p, c, row++, "Email", txtEmail);
        tambahBaris(p, c, row++, "Nomor HP", txtNoHp);

        JPanel fotoPanel = new JPanel(new BorderLayout(5, 0));
        fotoPanel.add(txtFoto, BorderLayout.CENTER);
        fotoPanel.add(btnFoto, BorderLayout.EAST);
        fotoPanel.setBackground(Color.WHITE);

        tambahBaris(p, c, row++, "Foto Profil", fotoPanel);

        c.gridx = 0;
        c.gridy = row;
        c.gridwidth = 3;
        p.add(btnSimpan, c);

        return p;
    }

    private JPanel buatPanelPassword() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        txtPasswordLama = new JPasswordField();
        txtPasswordBaru = new JPasswordField();
        txtKonfirmasi = new JPasswordField();

        JButton btnGanti = new JButton("Ganti Password");
        btnGanti.addActionListener(e -> gantiPassword());

        int row = 0;
        // Menggunakan helper buatBarisPassword agar memiliki tombol ikon mata
        tambahBaris(p, c, row++, "Password Lama", buatBarisPassword(txtPasswordLama));
        tambahBaris(p, c, row++, "Password Baru", buatBarisPassword(txtPasswordBaru));
        tambahBaris(p, c, row++, "Konfirmasi Password", buatBarisPassword(txtKonfirmasi));

        c.gridx = 0;
        c.gridy = row;
        c.gridwidth = 2;
        p.add(btnGanti, c);

        return p;
    }

    // Method helper untuk membungkus JPasswordField dengan tombol ikon mata (Show/Hide)
    private JPanel buatBarisPassword(JPasswordField pwdField) {
        JPanel panel = new JPanel(new BorderLayout(5, 0));
        panel.setBackground(Color.WHITE);
        panel.add(pwdField, BorderLayout.CENTER);
        
        JToggleButton btnToggle = new JToggleButton("👁");
        btnToggle.setMargin(new Insets(2, 8, 2, 8));
        btnToggle.setFocusable(false);
        btnToggle.setToolTipText("Tampilkan/Sembunyikan Password");
        
        final char defaultEcho = pwdField.getEchoChar();
        
        btnToggle.addActionListener(e -> {
            if (btnToggle.isSelected()) {
                pwdField.setEchoChar((char) 0); // Munculkan teks password
                btnToggle.setText("🙈");
            } else {
                pwdField.setEchoChar(defaultEcho); // Sembunyikan kembali
                btnToggle.setText("👁");
            }
        });
        
        panel.add(btnToggle, BorderLayout.EAST);
        return panel;
    }

    private void tambahBaris(JPanel p, GridBagConstraints c,
            int row, String label, Component komponen) {

        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = row;
        c.weightx = 0;
        p.add(new JLabel(label), c);

        c.gridx = 1;
        c.weightx = 1;
        p.add(komponen, c);
    }

    private void loadProfile() {
        try {
            User user = userDAO.getProfile(idUser);

            if (user == null) {
                JOptionPane.showMessageDialog(this, "Data profil tidak ditemukan.");
                return;
            }

            txtUsername.setText(user.getUsername());
            lblRole.setText(user.getRole());
            lblStatus.setText(user.isAktif() ? "Aktif" : "Tidak Aktif");
            txtNama.setText(user.getNamaLengkap() == null ? "" : user.getNamaLengkap());
            txtEmail.setText(user.getEmail() == null ? "" : user.getEmail());
            txtNoHp.setText(user.getNoHp() == null ? "" : user.getNoHp());
            
            String pathFoto = user.getFotoProfil();
            txtFoto.setText(pathFoto == null ? "" : pathFoto);
            
            tampilkanGambar(pathFoto);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal mengambil profil: " + ex.getMessage());
        }
    }

    private void pilihFoto() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Pilih Foto Profil");

        int hasil = chooser.showOpenDialog(this);

        if (hasil == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            String path = file.getAbsolutePath();
            txtFoto.setText(path);
            
            tampilkanGambar(path);
        }
    }

    private void tampilkanGambar(String path) {
        if (path != null && !path.isEmpty()) {
            File file = new File(path);
            if (file.exists()) {
                ImageIcon iconAsli = new ImageIcon(path);
                Image imgResize = iconAsli.getImage().getScaledInstance(
                        110, 
                        130, 
                        Image.SCALE_SMOOTH
                );
                lblFotoPreview.setIcon(new ImageIcon(imgResize));
                lblFotoPreview.setText("");
                return;
            }
        }
        lblFotoPreview.setIcon(null);
        lblFotoPreview.setText("Foto");
    }

    private void simpanProfil() {
        String nama = txtNama.getText().trim();
        String email = txtEmail.getText().trim();
        String noHp = txtNoHp.getText().trim();
        String foto = txtFoto.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama lengkap wajib diisi.");
            return;
        }

        if (!email.isEmpty() && !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            JOptionPane.showMessageDialog(this, "Format email tidak valid.");
            return;
        }

        try {
            boolean berhasil = userDAO.updateProfile(
                    idUser, nama, email, noHp, foto);

            if (berhasil) {
                User user = userDAO.getProfile(idUser);
                UserSession.setCurrentUser(user);

                JOptionPane.showMessageDialog(this,
                        "Profil berhasil diperbarui.");
                loadProfile();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Profil gagal diperbarui.");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menyimpan profil: " + ex.getMessage());
        }
    }

    private void gantiPassword() {
        char[] passwordLama = txtPasswordLama.getPassword();
        char[] passwordBaru = txtPasswordBaru.getPassword();
        char[] konfirmasi = txtKonfirmasi.getPassword();

        try {
            if (passwordLama.length == 0 || passwordBaru.length == 0
                    || konfirmasi.length == 0) {
                JOptionPane.showMessageDialog(this,
                        "Semua kolom password wajib diisi.");
                return;
            }

            if (passwordBaru.length < 8) {
                JOptionPane.showMessageDialog(this,
                        "Password baru minimal 8 karakter.");
                return;
            }

            if (!java.util.Arrays.equals(passwordBaru, konfirmasi)) {
                JOptionPane.showMessageDialog(this,
                        "Konfirmasi password tidak cocok.");
                return;
            }

            String hasil = userDAO.changePassword(
                    idUser, passwordLama, passwordBaru);

            switch (hasil) {
                case "BERHASIL":
                    JOptionPane.showMessageDialog(this,
                            "Password berhasil diganti.");
                    kosongkanPassword();
                    break;

                case "PASSWORD_LAMA_SALAH":
                    JOptionPane.showMessageDialog(this,
                            "Password lama salah.");
                    break;

                case "PASSWORD_SAMA":
                    JOptionPane.showMessageDialog(this,
                            "Password baru tidak boleh sama dengan password lama.");
                    break;

                case "KOSONG":
                    JOptionPane.showMessageDialog(this,
                            "Password baru wajib diisi.");
                    break;

                default:
                    JOptionPane.showMessageDialog(this,
                            "Gagal mengganti password.");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal mengganti password: " + ex.getMessage());
        } finally {
            java.util.Arrays.fill(passwordLama, '\0');
            java.util.Arrays.fill(passwordBaru, '\0');
            java.util.Arrays.fill(konfirmasi, '\0');
        }
    }

    private void kosongkanPassword() {
        txtPasswordLama.setText("");
        txtPasswordBaru.setText("");
        txtKonfirmasi.setText("");
    }
}