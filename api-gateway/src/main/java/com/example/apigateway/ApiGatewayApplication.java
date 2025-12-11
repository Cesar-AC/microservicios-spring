package com.example.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API GATEWAY
 * 
 * El API Gateway actúa como punto de entrada único para todas las peticiones
 * de los clientes (frontend, aplicaciones móviles, etc.).
 * 
 * ¿Qué hace?
 * - Recibe todas las peticiones HTTP de los clientes.
 * - Enruta las peticiones a los microservicios correspondientes.
 * - Usa Eureka para descubrir dónde están los microservicios.
 * - Proporciona un punto único de acceso, simplificando la arquitectura.
 * 
 * ¿Cómo funciona el enrutamiento?
 * - En application.properties se configuran las rutas.
 * - Ejemplo: /api/products/** -> PRODUCT-SERVICE
 * - El gateway consulta Eureka para encontrar la URL de PRODUCT-SERVICE.
 * - Luego reenvía la petición a ese servicio.
 * 
 * Ventajas:
 * - Los clientes solo necesitan conocer la URL del gateway (localhost:8080).
 * - No necesitan saber dónde están los microservicios individuales.
 * - Facilita el balanceo de carga y la escalabilidad.
 * 
 * Ejemplo de flujo:
 * 1. Cliente hace: GET http://localhost:8080/api/products
 * 2. Gateway recibe la petición.
 * 3. Gateway consulta Eureka: "¿Dónde está PRODUCT-SERVICE?"
 * 4. Eureka responde: "En http://localhost:8081"
 * 5. Gateway reenvía: GET http://localhost:8081/products
 * 6. Gateway devuelve la respuesta al cliente.
 */
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}

