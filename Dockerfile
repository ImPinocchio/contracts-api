# --- ETAPA 1: CONSTRUCCIÓN (BUILD) ---
# Usamos una imagen que ya tiene Maven y Java 17 listos
FROM maven:3.9.6-eclipse-temurin-17 AS build
WORKDIR /app

# Copiamos solo el archivo de dependencias primero (para aprovechar la caché de Docker)
COPY pom.xml .
# Descargamos las librerías (esto tardará un poco la primera vez)
RUN mvn dependency:go-offline

# Copiamos el código fuente de tu proyecto
COPY src ./src

# Compilamos el proyecto y creamos el .jar (saltando los tests para ir rápido)
RUN mvn clean package -DskipTests

# --- ETAPA 2: EJECUCIÓN (RUN) ---
# Usamos una imagen muy ligera solo con Java para ejecutar la app
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copiamos el .jar que fabricamos en la Etapa 1
COPY --from=build /app/target/*.jar app.jar

# Le decimos a Docker que este contenedor escucha en el puerto 8080
EXPOSE 8080

# Comando para arrancar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]