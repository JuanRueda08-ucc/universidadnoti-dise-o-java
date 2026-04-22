package service;

import model.Notificacion;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la colección de notificaciones del sistema.
 * Permite agregar, enviar y consultar notificaciones de cualquier tipo,
 * aprovechando el polimorfismo para tratar todas como Notificacion.
 */
public class GestorNotificaciones {

    private List<Notificacion> notificaciones;

    public GestorNotificaciones() {
        this.notificaciones = new ArrayList<>();
    }

    public void agregarNotificacion(Notificacion notificacion) {
        notificaciones.add(notificacion);
        System.out.println("[GESTOR] Notificacion registrada: " + notificacion.getCodigo());
    }

    /**
     * Recorre todas las notificaciones y llama a enviar() en cada una.
     * Aquí se demuestra el POLIMORFISMO: la referencia es de tipo Notificacion,
     * pero Java ejecuta el método correcto según la subclase real del objeto.
     */
    public void enviarTodas() {
        System.out.println("\n========================================");
        System.out.println("   INICIANDO ENVIO DE NOTIFICACIONES   ");
        System.out.println("========================================");

        if (notificaciones.isEmpty()) {
            System.out.println("No hay notificaciones pendientes.");
            return;
        }

        for (Notificacion notificacion : notificaciones) {
            notificacion.enviar(); // Polimorfismo en accion
        }

        System.out.println("\n========================================");
        System.out.println("   ENVIO COMPLETADO                    ");
        System.out.println("========================================\n");
    }

    /**
     * Muestra el resumen de todas las notificaciones registradas.
     */
    public void mostrarHistorial() {
        System.out.println("\n========================================");
        System.out.println("         HISTORIAL DE NOTIFICACIONES   ");
        System.out.println("========================================");

        if (notificaciones.isEmpty()) {
            System.out.println("El historial esta vacio.");
            return;
        }

        for (Notificacion notificacion : notificaciones) {
            notificacion.mostrarResumen();
        }
    }

    /**
     * Busca una notificación por su código único.
     */
    public Notificacion buscarPorCodigo(String codigo) {
        for (Notificacion notificacion : notificaciones) {
            if (notificacion.getCodigo().equalsIgnoreCase(codigo)) {
                return notificacion;
            }
        }
        return null;
    }

    public int totalNotificaciones() {
        return notificaciones.size();
    }
}
