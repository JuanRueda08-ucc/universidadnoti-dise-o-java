package model;

/**
 * Notificación enviada por correo electrónico.
 * Extiende Notificacion y agrega información específica del medio.
 */
public class NotificacionEmail extends Notificacion {

    private String asunto;
    private String correoRemitente;

    public NotificacionEmail(String codigo, String mensaje, TipoNotificacion tipo,
                             Usuario destinatario, String asunto, String correoRemitente) {
        super(codigo, mensaje, tipo, destinatario);
        this.asunto = asunto;
        this.correoRemitente = correoRemitente;
    }

    /**
     * Simula el envío de un correo electrónico por consola.
     */
    @Override
    public void enviar() {
        System.out.println("\n[EMAIL] Enviando correo electronico...");
        System.out.println("  De      : " + correoRemitente);
        System.out.println("  Para    : " + destinatario.getCorreo());
        System.out.println("  Asunto  : " + asunto);
        System.out.println("  Cuerpo  : " + mensaje);
        System.out.println("  >> Correo enviado exitosamente a " + destinatario.getNombre());
        setEstado(EstadoNotificacion.ENVIADA);
    }

    public String getAsunto() { return asunto; }
    public String getCorreoRemitente() { return correoRemitente; }
}
