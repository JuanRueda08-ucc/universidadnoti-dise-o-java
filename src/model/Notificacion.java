package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase abstracta base para todos los tipos de notificación del sistema.
 * Define la estructura común y obliga a las subclases a implementar el método enviar().
 * Aquí se aplica ABSTRACCIÓN: los atributos comunes y el contrato de envío
 * quedan centralizados, mientras el comportamiento específico lo define cada subclase.
 */
public abstract class Notificacion {

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    protected String codigo;
    protected String mensaje;
    protected LocalDateTime fechaEnvio;
    protected EstadoNotificacion estado;
    protected TipoNotificacion tipo;
    protected Usuario destinatario;

    public Notificacion(String codigo, String mensaje, TipoNotificacion tipo, Usuario destinatario) {
        this.codigo = codigo;
        this.mensaje = mensaje;
        this.tipo = tipo;
        this.destinatario = destinatario;
        this.fechaEnvio = LocalDateTime.now();
        this.estado = EstadoNotificacion.PENDIENTE;
    }

    /**
     * Cada subclase define cómo se realiza el envío según el medio.
     * Este es el punto central de POLIMORFISMO en el sistema.
     */
    public abstract void enviar();

    /**
     * Muestra un resumen con la información básica de la notificación.
     */
    public void mostrarResumen() {
        System.out.println("--------------------------------------------");
        System.out.println("  Codigo       : " + codigo);
        System.out.println("  Destinatario : " + destinatario.getNombre());
        System.out.println("  Tipo         : " + tipo);
        System.out.println("  Fecha        : " + fechaEnvio.format(FORMATO_FECHA));
        System.out.println("  Estado       : " + estado);
        System.out.println("  Mensaje      : " + mensaje);
        System.out.println("--------------------------------------------");
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getMensaje() { return mensaje; }
    public LocalDateTime getFechaEnvio() { return fechaEnvio; }
    public EstadoNotificacion getEstado() { return estado; }
    public TipoNotificacion getTipo() { return tipo; }
    public Usuario getDestinatario() { return destinatario; }

    // El estado se cambia tras intentar el envío
    public void setEstado(EstadoNotificacion estado) { this.estado = estado; }
}
