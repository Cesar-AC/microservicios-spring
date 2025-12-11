package com.example.productservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * PRODUCT SERVICE - MICROSERVICIO DE PRODUCTOS
 * 
 * Este microservicio gestiona la información de productos (CRUD completo).
 * 
 * ¿Qué hace?
 * - Expone endpoints REST para crear, leer, actualizar y eliminar productos.
 * - Usa H2 como base de datos (en memoria, no requiere instalación).
 * - Se registra automáticamente en Eureka cuando inicia.
 * 
 * ¿Cómo se registra en Eureka?
 * - Con la dependencia spring-cloud-starter-netflix-eureka-client en pom.xml,
 *   Spring Boot detecta automáticamente Eureka y se registra.
 * - En application.properties se configura la URL de Eureka.
 * - Cuando el servicio inicia, se registra con el nombre "PRODUCT-SERVICE".
 * 
 * Endpoints disponibles (directamente en este servicio):
 * - GET    /products       -> Lista todos los productos
 * - GET    /products/{id}  -> Obtiene un producto por ID
 * - POST   /products       -> Crea un nuevo producto
 * - PUT    /products/{id}  -> Actualiza un producto existente
 * - DELETE /products/{id}  -> Elimina un producto
 * 
 * Acceso vía Gateway:
 * - Todas las rutas anteriores están disponibles en /api/products/** a través del gateway.
 */
@SpringBootApplication
public class ProductServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductServiceApplication.class, args);
    }
}

