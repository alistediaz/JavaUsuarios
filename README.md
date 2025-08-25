# README Registro de Usuarios#

Pasos para ejecutar el proyecto

### 1.- Clonar el Repositorio ###

* git clone https://[tu usuario bitbucket]@bitbucket.org/deletionzone/registro-de-usuarios.git




### 2.- Abrir consola de comandos ###

* Ejecutar CMD.exe
* Cambiar al directorio del proyecto clonado




### 3.- Ejecutar la aplicación Spring Boot ###

* Ingresar el comando: gradlew bootRun




### 4.- Ejecutar llamadas con Postman ###

* URL: http://localhost:8080/registro
* Método: POST
* Body: {
    "name": "Juan",
    "email": "juan@java.com",
    "password": "L2asfx7k",
    "phones": [
        {
            "number": 87650009,
            "cityCode": 7,
            "countryCode": "25"
        },
        {
            "number": 87650019,
            "cityCode": 6,
            "countryCode": "24"
        }
    ]}




### 5.- Ingresar a Swagger ###

* URL: http://localhost:8080/swagger-ui.html




### 6.- Ingresar a la consola de H2 ###

* URL: http://localhost:8080/h2-console/
* User: sa
* Sin password




### 7.- Ejecutar test unitarios ###

* En la consola CMD.exe, terminar el comando anterior presionando CTR+C
* Ejecutar el comando: gradlew test




### 8.- Definir expresión regular para validar el formato de contraseña ###

* Abrir el archivo: application.properties
* Editar la línea que empieza con el texto: password.regex




### 9.- Los script Sql ###

* Los script de base de datos están en la carpeta sqlscripts



### 10.- Los diagramas ###

* Los diagramas UML se encuentran en la carpeta diagramas, en formato PUML.