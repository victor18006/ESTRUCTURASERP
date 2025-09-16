ESTRUCTURAS ERP

1. Diagramas de la Arquitectura
Inserta los diagramas de contexto, componentes, despliegue y datos en la carpeta /docs o /diagrams y enlazalos desde aqui usando Markdown con la ruta relativa. Ejemplo: ![Diagrama de Contexto](docs/diagrama_contexto.png)

2. Requerimientos para Ejecutar el Codigo
- Java 17 o superior
- Maven o Gradle para construccion del proyecto
- PostgreSQL 14+ para la base de datos principal
- Redis para cache (opcional)
- Docker (opcional, para contenedores)
- Angular o React para la capa de presentacion web
- Git para clonar el repositorio

3. Instrucciones para Ejecutar el Programa
1. Clonar el repositorio:
git clone <https://github.com/victor18006/ESTRUCTURASERP.git>
cd estructuras-erp

2. Configurar base de datos PostgreSQL y Redis segun el archivo application.properties

3. Construir el proyecto con Maven o Gradle:
mvn clean install
# o
./gradlew build

4. Ejecutar la aplicacion:
mvn spring-boot:run
# o
java -jar target/estructuras-erp.jar

5. Acceder a la interfaz web:
http://localhost:8080

6. Ejecutar pruebas unitarias e integracion:
mvn test
# o
./gradlew test

Asegurate de tener los servicios externos, como Contpaq, configurados si aplica

