# Patrón Remote Facade: consulta de usuarios

## Problema y caso de uso
Un cliente necesita consultar el resumen de un usuario en un sistema que, conceptualmente, está distribuido en varios servicios. Si el cliente llamara directamente a cada servicio, tendría que conocer sus detalles, coordinar varias operaciones y manejar por separado sus fallos.

El ejemplo ofrece una sola operación de grano grueso: `consultarResumenUsuario(idUsuario)`. La fachada coordina el servicio de datos básicos y el servicio de actividades, y entrega un objeto `ResumenUsuario`.

## Patrón aplicado
**Remote Facade** presenta una interfaz sencilla de operaciones de negocio de grano grueso sobre servicios internos. En este ejercicio la comunicación es local y simulada: no hay sockets, servidor, credenciales ni librerías externas.

- `FachadaUsuariosRemota`: interfaz que conoce el cliente.
- `FachadaUsuariosRemotaLocal`: fachada que coordina los servicios.
- `ServicioUsuarios`: recupera datos básicos.
- `ServicioActividades`: recupera el total de actividades y simula demora y un fallo en el primer intento.
- `ResumenUsuario`: resultado comprensible que la fachada devuelve al cliente.
- `AplicacionRemoteFacade`: cliente que invoca una sola operación.

## Manejo de demora y fallos
Ambos servicios simulan latencia mediante pausas breves. `ServicioActividades` falla de forma controlada durante su primera llamada. La fachada captura ese fallo y aplica una política de respuesta parcial: devuelve los datos básicos, marca el estado como `PARCIAL` y explica que el total de actividades no está disponible. En la segunda llamada, el servicio de prueba responde y el resultado es `COMPLETA`.

Para representar el dato no disponible, `totalActividades` vale `-1` cuando el resultado es parcial. En un sistema real convendría usar un campo opcional, un estado tipado o un objeto de resultado más explícito.

## Estructura de carpetas
```text
Patron_Remote_Facade/
├── src/main/java/mx/com/cuh/
│   ├── AplicacionRemoteFacade.java
│   ├── interfaces/FachadaUsuariosRemota.java
│   ├── fachada/FachadaUsuariosRemotaLocal.java
│   ├── servicios/ServicioUsuarios.java
│   ├── servicios/ServicioActividades.java
│   └── dto/ResumenUsuario.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.png
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## Requisitos
- JDK 8 o superior.
- Eclipse, IntelliJ IDEA o terminal.
- No requiere dependencias externas ni conexión de red.

## Ejecución desde terminal
Desde la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out src/main/java/mx/com/cuh/interfaces/FachadaUsuariosRemota.java src/main/java/mx/com/cuh/dto/ResumenUsuario.java src/main/java/mx/com/cuh/servicios/ServicioUsuarios.java src/main/java/mx/com/cuh/servicios/ServicioActividades.java src/main/java/mx/com/cuh/fachada/FachadaUsuariosRemotaLocal.java src/main/java/mx/com/cuh/AplicacionRemoteFacade.java
java -cp out mx.com.cuh.AplicacionRemoteFacade
```

En Eclipse:
1. Importa o crea el proyecto Java `Patron_Remote_Facade`.
2. Verifica que `src/main/java` esté marcado como carpeta de código fuente.
3. Abre `AplicacionRemoteFacade.java`.
4. Selecciona **Run As > Java Application**.

## Desacoplamiento y riesgos que permanecen
La fachada desacopla al cliente de la ubicación, cantidad y detalles de los servicios internos. También reduce los viajes conceptuales del cliente al ofrecer una operación de alto nivel y concentra la coordinación y traducción de resultados.

La fachada no elimina los problemas propios de un sistema distribuido. En producción siguen existiendo:
- **Red:** latencia variable, pérdida de paquetes, tiempos de espera y respuestas duplicadas.
- **Disponibilidad:** un servicio puede estar caído mientras otros funcionan; se requieren políticas de reintento, tiempos límite y degradación controlada.
- **Seguridad:** autenticación, autorización, cifrado, validación de entradas y protección de datos deben resolverse explícitamente.
- **Escalabilidad y mantenimiento:** la fachada puede convertirse en un punto de saturación o acumular demasiadas responsabilidades si no se diseña con límites claros.

La estrategia de respuesta parcial de este ejemplo es una decisión didáctica, no una política universal. El comportamiento correcto depende de los requisitos del negocio.

## Publicar en GitHub y entregar en Classroom
1. Crea un repositorio nuevo llamado `Patron_Remote_Facade`.
2. Sube el contenido de esta carpeta conservando la estructura.
3. Copia la URL real del repositorio.
4. Pega esa URL en la entrega de Classroom.
