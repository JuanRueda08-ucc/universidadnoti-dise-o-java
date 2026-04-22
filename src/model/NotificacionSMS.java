package model;

/**
 * Notificación enviada por mensaje de texto (SMS).
 * Aplica un límite de caracteres propio del medio.
 */
public class NotificacionSMS extends Notificacion {

    private String operadora;
    private int limiteCaracteres;

    public NotificacionSMS(String codigo, String mensaje, TipoNotificacion tipo,
                           Usuario destinatario, String operadora, int limiteCaracteres) {
        super(codigo, mensaje, tipo, destinatario);
        this.operadora = operadora;
        this.limiteCaracteres = limiteCaracteres;
    }

    /**
     * Simula el envío de un SMS validando el límite de caracteres.
     */
    @Override
    public void enviar() {
        System.out.println("\n[SMS] Enviando mensaje de texto...");
        System.out.println("  Operadora : " + operadora);
        System.out.println("  Telefono  : " + destinatario.getTelefono());

        if (mensaje.length() > limiteCaracteres) {
            System.out.println("  ADVERTENCIA: El mensaje supera el limite de "
                    + limiteCaracteres + " caracteres. Se truncara al enviarse.");
        }

        String mensajeEnviado = mensaje.length() > limiteCaracteres
                ? mensaje.substring(0, limiteCaracteres) + "..."
                : mensaje;

        System.out.println("  Mensaje   : " + mensajeEnviado);
        System.out.println("  >> SMS enviado exitosamente a " + destinatario.getNombre());
        setEstado(EstadoNotificacion.ENVIADA);
    }

    public String getOperadora() { return operadora; }
    public int getLimiteCaracteres() { return limiteCaracteres; }
}
