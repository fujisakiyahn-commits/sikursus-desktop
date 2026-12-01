
package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import util.PasswordUtil;

public class UserDAO {

    public User authenticate(String username, char[] password) throws SQLException {
        String sql = "SELECT id_user, username, password_hash, role, aktif "
                + "FROM users WHERE username=? AND aktif=1";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && PasswordUtil.verify(
                        password, rs.getString("password_hash"))) {
                    return new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getBoolean("aktif")
                    );
                }
            }
        }
        return null;
    }

    public User getProfile(int idUser) throws SQLException {
        String sql = "SELECT * FROM users WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUser);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getInt("id_user"),
                            rs.getString("username"),
                            rs.getString("role"),
                            rs.getBoolean("aktif"),
                            rs.getString("nama_lengkap"),
                            rs.getString("email"),
                            rs.getString("no_hp"),
                            rs.getString("foto_profil")
                    );
                }
            }
        }
        return null;
    }

    public boolean updateProfile(int idUser, String nama,
            String email, String noHp, String foto) throws SQLException {

        String sql = "UPDATE users SET nama_lengkap=?, email=?, "
                + "no_hp=?, foto_profil=? WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama);
            ps.setString(2, email);
            ps.setString(3, noHp);
            ps.setString(4, foto);
            ps.setInt(5, idUser);

            return ps.executeUpdate() > 0;
        }
    }

    public String changePassword(int idUser, char[] passwordLama,
            char[] passwordBaru) throws SQLException {

        String sql = "SELECT password_hash FROM users WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUser);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return "GAGAL";
                }

                String hashLama = rs.getString("password_hash");

                if (!PasswordUtil.verify(passwordLama, hashLama)) {
                    return "PASSWORD_LAMA_SALAH";
                }

                if (PasswordUtil.verify(passwordBaru, hashLama)) {
                    return "PASSWORD_SAMA";
                }
            }
        }

        String hashBaru = PasswordUtil.hash(passwordBaru);

        String update = "UPDATE users SET password_hash=? WHERE id_user=?";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(update)) {

            ps.setString(1, hashBaru);
            ps.setInt(2, idUser);

            return ps.executeUpdate() > 0 ? "BERHASIL" : "GAGAL";
        }
    }
}
