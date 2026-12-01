
package model;

public class User {
    private final int idUser;
    private final String username;
    private final String role;
    private final boolean aktif;

    private String namaLengkap;
    private String email;
    private String noHp;
    private String fotoProfil;

    public User(int idUser, String username, String role, boolean aktif) {
        this.idUser = idUser;
        this.username = username;
        this.role = role;
        this.aktif = aktif;
    }

    public User(int idUser, String username, String role, boolean aktif,
            String namaLengkap, String email, String noHp, String fotoProfil) {
        this(idUser, username, role, aktif);
        this.namaLengkap = namaLengkap;
        this.email = email;
        this.noHp = noHp;
        this.fotoProfil = fotoProfil;
    }

    public int getIdUser() { return idUser; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public boolean isAktif() { return aktif; }

    public String getNamaLengkap() { return namaLengkap; }
    public String getEmail() { return email; }
    public String getNoHp() { return noHp; }
    public String getFotoProfil() { return fotoProfil; }

    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
}
