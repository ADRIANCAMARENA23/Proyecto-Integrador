# Proyecto Integrador: Cafetería El Aroma

Sistema de gestión de base de datos relacional para una cafetería, implementado con **Java (JDBC)** y **MySQL 8.0** (usando Docker).

## Tecnologías utilizadas
* Java (JDK 17+)
* MySQL 8.0
* Docker & Docker Compose
* JDBC (MySQL Connector/J)

## Requisitos previos
* Tener instalado Docker y Docker Compose.
* Tener Java instalado y el archivo `mysql-connector-j-8.x.x.jar` en la carpeta del proyecto.

## Instrucciones de ejecución
1. Levantar el contenedor de la base de datos:
   `docker-compose up -d`
2. Compilar los archivos Java (incluyendo el driver en el classpath):
   `javac -cp ".;mysql-connector-j-8.0.33.jar" *.java`
3. Ejecutar la aplicación:
   `java -cp ".;mysql-connector-j-8.0.33.jar" CRUD_Productos (o el archivo deseado dentr de src).

## Estructura del proyecto
* `/sql/creation_estructura.sql`: Script DDL de creación de tablas normalizadas.
* `/src`: Código fuente Java.
* `docker-compose.yml`: Configuración del entorno de base de datos.