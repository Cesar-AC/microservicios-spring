package com.example.discoveryserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * DISCOVERY SERVER - SERVIDOR DE DESCUBRIMIENTO
 * 
 * Este es el servidor Eureka que actúa como un registro central de microservicios.
 * 
 * ¿Qué hace?
 * - Los microservicios (product-service, api-gateway) se registran aquí cuando inician.
 * - Otros servicios pueden consultar Eureka para encontrar la ubicación de los microservicios.
 * - Permite el balanceo de carga y la resolución dinámica de servicios.
 * 
 * ¿Cómo funciona?
 * 1. Este servidor corre en el puerto 8761.
 * 2. Los microservicios se configuran como clientes de Eureka.
 * 3. Cuando un microservicio inicia, se registra automáticamente.
 * 4. El API Gateway consulta Eureka para encontrar product-service.
 * 
 * Para ver el dashboard de Eureka: http://localhost:8761
 */
@SpringBootApplication
@EnableEurekaServer  // Habilita este proyecto como servidor Eureka
public class DiscoveryServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServerApplication.class, args);
    }
}

