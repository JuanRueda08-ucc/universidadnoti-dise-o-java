package main;

import model.*;
import service.GestorNotificaciones;

/**
 * Punto de entrada del sistema de notificaciones universitarias.
 *
 * Aqui se demuestra el polimorfismo: todas las notificaciones se guardan
 * en una lista de tipo Notificacion (clase abstracta), y al llamar enviar()
 * Java decide en tiempo de ejecucion cual implementacion ejecutar.
 */
public class Main {

    public static void main(String[] args) {

        // ── 1. Crear usuarios ──────────────────────────────────────────────
        Usuario estudianteMaria = new Usuario(
                "U001",
                "Maria Fernanda Lopez",
                "mflopez@universidad.edu.co",
                "3101234567",
                "TOKEN-APP-MFL-2024"
        );

        Usuario estudianteCamilo = new Usuario(
                "U002",
                "Camilo Andres Torres",
                "catorres@universidad.edu.co",
                "3209876543",
                "TOKEN-APP-CAT-2024"
        );

        Usuario profesorJuan = new Usuario(
                "U003",
                "Juan Pablo Restrepo",
                "jprestrepo@universidad.edu.co",
                "3155551234",
                "TOKEN-APP-JPR-2024"
        );

        // ── 2. Crear notificaciones de distintos tipos y medios ────────────
        // Notificacion 1: Email de calificaciones para Maria
        NotificacionEmail emailCalificaciones = new NotificacionEmail(
                "NOT-001",
                "Estimada Maria Fernanda, sus calificaciones del periodo 2024-1 " +
                "ya estan disponibles en el portal academico.",
                TipoNotificacion.CALIFICACIONES,
                estudianteMaria,
                "Publicacion de Calificaciones - Periodo 2024-1",
                "notificaciones@universidad.edu.co"
        );

        // Notificacion 2: SMS de pago de matricula para Camilo
        NotificacionSMS smsPagoMatricula = new NotificacionSMS(
                "NOT-002",
                "UNIV: Su pago de matricula vence el 30/11/2024. Realice su pago " +
                "a tiempo para conservar su cupo. Valor: $2.500.000",
                TipoNotificacion.PAGO_MATRICULA,
                estudianteCamilo,
                "Claro Colombia",
                160
        );

        // Notificacion 3: App de cancelacion de clase para Maria
        NotificacionApp appCancelacionClase = new NotificacionApp(
                "NOT-003",
                "La clase de Calculo Diferencial del martes 19/11 a las 8:00 AM " +
                "ha sido cancelada. El profesor Juan Pablo Restrepo reagendara.",
                TipoNotificacion.CANCELACION_CLASE,
                estudianteMaria,
                "UniApp",
                true // prioridad alta porque afecta el horario inmediato
        );

        // Notificacion 4: Email de inscripcion a evento para el profesor
        NotificacionEmail emailEvento = new NotificacionEmail(
                "NOT-004",
                "Su inscripcion al Congreso de Innovacion Educativa 2024 ha sido " +
                "confirmada. Fecha: 25/11/2024. Lugar: Auditorio Principal.",
                TipoNotificacion.INSCRIPCION_EVENTO,
                profesorJuan,
                "Confirmacion de Inscripcion - Congreso Innovacion Educativa 2024",
                "eventos@universidad.edu.co"
        );

        // Notificacion 5: App de pago para Maria con prioridad normal
        NotificacionApp appPagoMatricula = new NotificacionApp(
                "NOT-005",
                "Recuerde que su pago de matricula vence en 5 dias. " +
                "Ingrese al portal para realizar el pago.",
                TipoNotificacion.PAGO_MATRICULA,
                estudianteMaria,
                "UniApp",
                false
        );

        // Notificacion 6: SMS con mensaje largo para demostrar truncamiento
        NotificacionSMS smsInscripcion = new NotificacionSMS(
                "NOT-006",
                "UNIV: Camilo Torres, su inscripcion al evento Feria de Semilleros " +
                "de Investigacion fue confirmada para el 28/11/2024 en el bloque B. " +
                "Presente este mensaje en la entrada como comprobante de registro.",
                TipoNotificacion.INSCRIPCION_EVENTO,
                estudianteCamilo,
                "Movistar",
                160
        );

        // ── 3. Registrar notificaciones en el gestor ───────────────────────
        GestorNotificaciones gestor = new GestorNotificaciones();

        System.out.println("========================================");
        System.out.println("  SISTEMA DE NOTIFICACIONES - UNIVERSIDAD");
        System.out.println("========================================\n");

        System.out.println("--- Registrando notificaciones ---");
        gestor.agregarNotificacion(emailCalificaciones);
        gestor.agregarNotificacion(smsPagoMatricula);
        gestor.agregarNotificacion(appCancelacionClase);
        gestor.agregarNotificacion(emailEvento);
        gestor.agregarNotificacion(appPagoMatricula);
        gestor.agregarNotificacion(smsInscripcion);

        System.out.println("\nTotal registradas: " + gestor.totalNotificaciones());

        // ── 4. Mostrar resumen ANTES del envio ────────────────────────────
        System.out.println("\n--- Estado inicial (antes del envio) ---");
        gestor.mostrarHistorial();

        // ── 5. Enviar todas (POLIMORFISMO en accion) ──────────────────────
        gestor.enviarTodas();

        // ── 6. Mostrar historial DESPUES del envio ────────────────────────
        System.out.println("--- Estado final (despues del envio) ---");
        gestor.mostrarHistorial();

        // ── 7. Buscar una notificacion por codigo ─────────────────────────
        System.out.println("\n--- Busqueda por codigo: NOT-003 ---");
        Notificacion encontrada = gestor.buscarPorCodigo("NOT-003");
        if (encontrada != null) {
            encontrada.mostrarResumen();
        } else {
            System.out.println("Notificacion no encontrada.");
        }
    }
}
