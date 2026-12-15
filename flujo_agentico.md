# Flujo agéntico de trabajo asistido — Remote Facade

## Objetivo
Implementar en Java una Remote Facade local que ofrezca una operación de negocio de grano grueso, coordine al menos dos servicios internos y gestione una demora o fallo simulado.

## Entradas
- Caso de uso: consulta de resumen de un usuario en un sistema distribuido.
- Criterios: cliente dependiente de una interfaz única, coordinación de servicios, resultado comprensible, simulación de latencia y fallo, documentación y UML.
- Restricciones: ejecución local, Java estándar, nombres y mensajes en español.

## Pasos
1. Analizar los criterios y definir la operación de negocio de alto nivel.
2. Definir `FachadaUsuariosRemota`, interfaz que consume el cliente.
3. Crear `ServicioUsuarios` y `ServicioActividades` como servicios internos independientes.
4. Implementar `FachadaUsuariosRemotaLocal` para coordinar los servicios y construir `ResumenUsuario`.
5. Simular latencia y un fallo controlado en la primera consulta de actividades.
6. Definir una política de degradación: devolver datos básicos con estado `PARCIAL` si falla el servicio secundario.
7. Implementar el cliente para que invoque solo `consultarResumenUsuario`.
8. Crear README, diagrama de clases, diagrama de secuencia e infografía.
9. Compilar y ejecutar para verificar el resultado parcial y la consulta completa posterior.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo en análisis, diseño, implementación, documentación y diagramas.
- JDK: compilación y ejecución del programa.
- Terminal o Eclipse: pruebas y revisión del código.
- SVG y herramienta gráfica: elaboración de UML e infografía.

## Archivos generados
- `src/main/java/mx/com/cuh/interfaces/FachadaUsuariosRemota.java`
- `src/main/java/mx/com/cuh/fachada/FachadaUsuariosRemotaLocal.java`
- `src/main/java/mx/com/cuh/servicios/ServicioUsuarios.java`
- `src/main/java/mx/com/cuh/servicios/ServicioActividades.java`
- `src/main/java/mx/com/cuh/dto/ResumenUsuario.java`
- `src/main/java/mx/com/cuh/AplicacionRemoteFacade.java`
- `README.md`
- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`

## Validación humana
1. Revisar que el cliente use únicamente `FachadaUsuariosRemota`.
2. Confirmar que la fachada coordine `ServicioUsuarios` y `ServicioActividades`.
3. Ejecutar el programa y comprobar que la primera respuesta tenga estado `PARCIAL`.
4. Verificar que el fallo de actividades no elimine los datos básicos del usuario.
5. Confirmar que la segunda respuesta tenga estado `COMPLETA`.
6. Abrir ambos SVG y comprobar que representen las clases y el flujo reales.
7. Evaluar si la política de respuesta parcial es adecuada para el caso de uso.
8. Crear el repositorio Git, subir el proyecto y verificar la URL antes de entregarla en Classroom.

La asistencia automatizada apoya la construcción del ejemplo, pero la revisión de seguridad, las decisiones de disponibilidad y la validación final corresponden al equipo.
