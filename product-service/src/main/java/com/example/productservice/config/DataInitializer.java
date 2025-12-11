package com.example.productservice.config;

import com.example.productservice.entity.Product;
import com.example.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * DATA INITIALIZER
 * 
 * Esta clase carga datos de ejemplo cuando la aplicación inicia.
 * 
 * Implementa CommandLineRunner, que ejecuta el método run() después
 * de que Spring Boot haya iniciado completamente.
 * 
 * Útil para tener datos de prueba sin tener que crearlos manualmente.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo cargar datos si la base de datos está vacía
        if (productRepository.count() == 0) {
            productRepository.save(new Product(
                    "Laptop HP Pavilion",
                    "Laptop de 15.6 pulgadas, Intel Core i5, 8GB RAM, 256GB SSD",
                    new BigDecimal("899.99"),
                    10,
                    "images/laptop.png"
            ));

            productRepository.save(new Product(
                    "Mouse Logitech MX Master 3",
                    "Mouse inalámbrico ergonómico con sensor de alta precisión",
                    new BigDecimal("99.99"),
                    25,
                    "images/mouse.png"
            ));

            productRepository.save(new Product(
                    "Teclado Mecánico RGB",
                    "Teclado mecánico con switches Cherry MX y retroiluminación RGB",
                    new BigDecimal("149.99"),
                    15,
                    "images/keyboard.png"
            ));

            productRepository.save(new Product(
                    "Monitor Samsung 27\"",
                    "Monitor 4K UHD de 27 pulgadas con tecnología HDR",
                    new BigDecimal("399.99"),
                    8,
                    "images/monitor.png"
            ));

            productRepository.save(new Product(
                    "Auriculares Sony WH-1000XM4",
                    "Auriculares inalámbricos con cancelación de ruido activa",
                    new BigDecimal("349.99"),
                    12,
                    "images/headphones.png"
            ));

            System.out.println("✅ Datos de ejemplo cargados correctamente");
        }
    }
}


