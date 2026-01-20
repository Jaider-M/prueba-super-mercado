FROM eclipse-temurin:21
ARG JAR_FILE=target/PruebaTecSuperMercado-0.0.1.jar
COPY ${JAR_FILE} app-pruebatecsuper.jar
EXPOSE 8080
ENTRYPOINT [ "java", "-jar", "app-pruebatecsuper.jar" ]