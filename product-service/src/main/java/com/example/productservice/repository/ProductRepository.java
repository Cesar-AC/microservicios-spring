package com.example.productservice.repository;

import com.example.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * PRODUCT REPOSITORY
 * 
 * Interfaz que extiende JpaRepository para operaciones CRUD con la base de datos.
 * 
 * Spring Data JPA proporciona automáticamente implementaciones para:
 * - save(Product) -> Guardar o actualizar un producto
 * - findById(Long) -> Buscar por ID
 * - findAll() -> Obtener todos los productos
 * - deleteById(Long) -> Eliminar por ID
 * 
 * No necesitamos escribir código SQL, Spring lo hace automáticamente.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Puedes agregar métodos personalizados aquí si los necesitas
    // Por ejemplo: List<Product> findByNameContaining(String name);
}

