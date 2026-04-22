package model;

/**
 * Representa a un usuario del sistema universitario que puede recibir notificaciones.
 */
public class Usuario {

    private String id;
    private String nombre;
    private String correo;
    private String telefono;
    private String tokenApp;

    public Usuario(String id, String nombre, String correo, String telefono, String tokenApp) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.tokenApp = tokenApp;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
    public String getTokenApp() { return tokenApp; }

    @Override
    public String toString() {
        return String.format("Usuario[id=%s, nombre=%s, correo=%s]", id, nombre, correo);
    }
}
