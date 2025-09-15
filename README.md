# Proyecto Countlories

Este repositorio contiene una aplicación Android y un conjunto de servicios web para la gestión y seguimiento de calorías, comidas y nutrientes. El objetivo principal es ayudar a los usuarios a registrar y controlar su ingesta alimentaria de manera sencilla y visual.

## Estructura del repositorio

- **NavigationDrawer/**: Proyecto Android desarrollado en Java. Incluye:
  - **app/**: Código fuente de la aplicación móvil.
    - `src/main/java/com/example/navigationdrawer/`:
      - **LoginActivity.java, RegistroActivity.java, MainActivity.java**: Pantallas principales de autenticación y navegación.
      - **webservice/**: Lógica de comunicación con los servicios web y modelos de datos (Alimento, Comida, Nutriente, Usuario, etc). Actualmente el servidor está establecido como localhost debido a que no existe la página donde estaba implementado.
      - **ui/**: Componentes de interfaz de usuario, como fragmentos y utilidades.

- **web_service/**: Servicios web en PHP que gestionan la base de datos de alimentos, nutrientes, usuarios, comidas, porciones, etc. Incluye scripts como:
  - `alimentos.php`, `comidas.php`, `usuarios.php`, `nutrientes.php`, etc.
  - `conexion.php`: Configuración de la conexión a la base de datos (actualmente el servidor está establecido como localhost debido a que no existe la página donde estaba implementado).

- **app_caloria.sql**: Script SQL para la creación de la base de datos.
- **sentencias_creacion_views.txt**: Sentencias SQL para la creación de vistas en la base de datos.

## Tecnologías utilizadas
- Android (Java, XML, AndroidX, Material Design)
- PHP (servicios web)
- MySQL (base de datos)
- Librerías: Volley, Gson, Navigation, ViewModel, LiveData

## Descripción general
La aplicación permite a los usuarios:
- Registrarse e iniciar sesión.
- Registrar comidas y alimentos consumidos.
- Consultar información nutricional y calorías.
- Visualizar datos mediante una interfaz intuitiva.

Los servicios web permiten la gestión y consulta de los datos almacenados en la base de datos.