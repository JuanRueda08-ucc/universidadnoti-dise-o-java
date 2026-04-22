package model;

/**
 * Notificación enviada a través de una aplicación móvil usando un token de dispositivo.
 */
public class NotificacionApp extends Notificacion {

    private String nombreAplicacion;
    private boolean prioridadAlta;

    public NotificacionApp(String codigo, String mensaje, TipoNotificacion tipo,
                           Usuario destinatario, String nombreAplicacion, boolean prioridadAlta) {
        super(codigo, mensaje, tipo, destinatario);
        this.nombreAplicacion = nombreAplicacion;
        this.prioridadAlta = prioridadAlta;
    }

    /**
     * Simula el envío de una notificación push a la aplicación móvil.
     */
    @Override
    public void enviar() {
        System.out.println("\n[APP] Enviando notificacion movil...");
        System.out.println("  Aplicacion : " + nombreAplicacion);
        System.out.println("  Token      : " + destinatario.getTokenApp());
        System.out.println("  Prioridad  : " + (prioridadAlta ? "ALTA" : "NORMAL"));
        System.out.println("  Mensaje    : " + mensaje);

        if (prioridadAlta) {
            System.out.println("  [!] Notificacion marcada como urgente. Se mostrara en pantalla.");
        }

        System.out.println("  >> Notificacion push enviada a " + destinatario.getNombre()
                + " en " + nombreAplicacion);
        setEstado(EstadoNotificacion.ENVIADA);
    }

    public String getNombreAplicacion() { return nombreAplicacion; }
    public boolean isPrioridadAlta() { return prioridadAlta; }
}
