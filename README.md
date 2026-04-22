# Sistema de Notificaciones Universitarias

## Descripcion del problema

Una universidad necesita un sistema que envie notificaciones a sus usuarios
(estudiantes y profesores) a traves de distintos medios de comunicacion, segun
la situacion que se presente.

**Situaciones manejadas:**
- Publicacion de calificaciones
- Recordatorio de pago de matricula
- Aviso de cancelacion de clase
- Confirmacion de inscripcion a eventos academicos

**Medios de envio:**
- Correo electronico (Email)
- Mensaje de texto (SMS)
- Notificacion en aplicacion movil (App)

---

## Solucion implementada

El sistema se construyo aplicando los cuatro pilares de la Programacion Orientada
a Objetos en Java:

| Pilar | Como se aplica |
|---|---|
| **Encapsulamiento** | Todos los atributos son `private` o `protected` y se acceden mediante getters |
| **Abstraccion** | `Notificacion` es una clase abstracta que define la estructura y el contrato `enviar()` |
| **Herencia** | `NotificacionEmail`, `NotificacionSMS` y `NotificacionApp` extienden `Notificacion` |
| **Polimorfismo** | Una lista de tipo `Notificacion` almacena los tres tipos; `enviar()` ejecuta el comportamiento correcto segun el objeto real |

---

## Como se aplica el polimorfismo

El punto clave del diseno es este ciclo en `GestorNotificaciones`:

```java
for (Notificacion notificacion : notificaciones) {
    notificacion.enviar(); // Java decide en tiempo de ejecucion cual enviar() usar
}
```

La lista tiene tipo `List<Notificacion>`, pero puede contener objetos de cualquier
subclase. Cuando se llama `enviar()`, Java ejecuta la implementacion correspondiente
al tipo real del objeto (`NotificacionEmail.enviar()`, `NotificacionSMS.enviar()` o
`NotificacionApp.enviar()`), sin que el gestor necesite saber de que tipo es cada uno.

Esto permite agregar nuevos medios de notificacion (por ejemplo `NotificacionWhatsApp`)
simplemente creando una nueva subclase, sin modificar `GestorNotificaciones` ni `Main`.

---

## Estructura del proyecto

```
universidadnoti-diseno-java/
├── src/
│   ├── model/
│   │   ├── EstadoNotificacion.java   <- Enum: PENDIENTE, ENVIADA, ERROR
│   │   ├── TipoNotificacion.java     <- Enum: CALIFICACIONES, PAGO_MATRICULA, ...
│   │   ├── Usuario.java              <- Datos del destinatario
│   │   ├── Notificacion.java         <- Clase abstracta base
│   │   ├── NotificacionEmail.java    <- Envio por correo electronico
│   │   ├── NotificacionSMS.java      <- Envio por mensaje de texto
│   │   └── NotificacionApp.java      <- Envio por aplicacion movil
│   ├── service/
│   │   └── GestorNotificaciones.java <- Administra la coleccion de notificaciones
│   └── main/
│       └── Main.java                 <- Punto de entrada y demostracion
└── README.md
```

---

## Instrucciones para compilar y ejecutar

### Requisitos
- Java JDK 11 o superior instalado
- Terminal o consola de comandos

### Compilar

Desde la raiz del proyecto:

```bash
javac -d out -sourcepath src src/model/EstadoNotificacion.java src/model/TipoNotificacion.java src/model/Usuario.java src/model/Notificacion.java src/model/NotificacionEmail.java src/model/NotificacionSMS.java src/model/NotificacionApp.java src/service/GestorNotificaciones.java src/main/Main.java
```

O compilar todo de una vez con:

```bash
javac -d out src/model/*.java src/service/*.java src/main/*.java
```

### Ejecutar

```bash
java -cp out main.Main
```

---

## Nombre sugerido para el repositorio en GitHub

```
sistema-notificaciones-universidad-java
```

---

## Autores

Proyecto academico - Diseno de Software  
Universidad - 2024

## Diagrama de Clases en Papel
<img width="1280" height="960" alt="Diagrama Poliformismo" src="https://github.com/user-attachments/assets/865918ed-c51d-400e-b108-bca93a217cb0" />

