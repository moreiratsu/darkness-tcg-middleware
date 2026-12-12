# AGENTS.md · Darkness TCG

## Objetivo y alcance

Darkness TCG es una tienda de material de Pokémon TCG, One Piece Card Game y Magic: The Gathering. El proyecto debe poder demostrarse en clase y, más adelante, servir como tienda real. Este repositorio contiene el módulo Java/Maven; los scripts SQL y las imágenes de trabajo se conservan aparte.

## Cómo trabajar con Álvaro

- **Álvaro escribe el código.** Por defecto, Dot solo puede editar `AGENTS.md` y `GUIA DE PROYECTO.md`. Solo puede modificar código si Álvaro se lo pide expresamente para un cambio concreto.
- **Revisar no es editar.** Dot puede revisar el código, explicar qué falla y por qué, y proponer correcciones o ejemplos en el chat para que Álvaro los aplique.
- **Código en inglés, textos visibles en castellano.** Los nombres de clases, métodos y variables, y los comentarios, van en inglés. Los textos que ve el usuario (botones, avisos y mensajes de error) van en castellano.
- **Reglas a la vista.** Antes de añadir o cambiar una regla en `AGENTS.md`, Dot muestra la redacción propuesta y espera el visto bueno de Álvaro.
- Explica en español qué vas a cambiar, por qué y cómo se puede comprobar. Propón cambios pequeños que Álvaro pueda revisar, entender y defender en clase.
- Si no está clara una regla, un requisito o una decisión de diseño, pregunta a Álvaro **antes** de adoptarla o escribirla aquí. Explica las opciones y su consecuencia práctica. No resuelvas la duda introduciendo una decisión como si ya estuviera aprobada.
- No cambies la arquitectura, las versiones principales, el esquema de datos ni el despliegue por tu cuenta. Este archivo describe las decisiones vigentes; las propuestas van en la guía y se distinguen de lo ya realizado.
- Al cerrar un hito, actualiza la «GUIA DE PROYECTO.md» del Escritorio si tienes acceso. Anota qué se hizo, en qué archivos, por qué, cómo reproducirlo y qué se verificó. Si solo tienes acceso al repositorio, deja la entrada lista para incorporar.

## Código y comprobaciones

- Conserva el nivel de compilación Java 11 del `pom.xml` y la estructura Maven: `src/main/java` para código y `src/test/java` para pruebas. No confundas el nivel de compilación con la versión del JDK instalado.
- Mantén la separación existente: `model` para los datos del dominio y `dao` para el acceso a MySQL. Para el catálogo, pon las consultas en el DAO. El Servlet expondrá los datos una vez que exista; no des por hecho que hay una API o un frontend en funcionamiento.
- Parametriza las consultas JDBC que reciben valores externos. No subas credenciales, datos reales, compilados de `target/` ni configuración local. No añadas binarios de dependencias que ya gestiona Maven.
- No ejecutes scripts destructivos sobre una base que contenga datos que se quieran conservar. Para pruebas emplea una base desechable y revisa el script antes de ejecutarlo.
- Prueba los cambios de código con `mvn test` desde la carpeta del `pom.xml`. Si el cambio depende de MySQL o de una ruta HTTP, compruébalo también por esa vía cuando esté disponible. Di qué probaste de verdad; no des una compilación correcta por prueba de que la tienda funciona.
- Antes de cerrar, revisa `git status --short` y el diff. No hagas commits, pushes ni despliegues si no se han pedido para ese cambio.
