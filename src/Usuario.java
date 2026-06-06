public class Usuario {
    private String username;
    private String contrasena;

    public Usuario(String username, String contrasena) {
        this.username = username;
        this.contrasena = contrasena;
    }

    public String getUsername() {
        return this.username;
    }

    public String getContrasena() {
        return this.contrasena;
    }
}
