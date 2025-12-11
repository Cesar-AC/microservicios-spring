package com.example.productservice.service;

import com.example.productservice.entity.Product;
import com.example.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * PRODUCT SERVICE
 * 
 * Capa de lógica de negocio que maneja las operaciones sobre productos.
 * 
 * Esta clase contiene la lógica de negocio y actúa como intermediario
 * entre el Controller (que recibe las peticiones HTTP) y el Repository
 * (que accede a la base de datos).
 */
@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    /**
     * Obtiene todos los productos
     */
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /**
     * Obtiene un producto por su ID
     * @param id ID del producto
     * @return Optional<Product> - Puede estar vacío si no existe
     */
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    /**
     * Crea un nuevo producto
     * @param product Producto a crear
     * @return Producto creado con su ID asignado
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    /**
     * Actualiza un producto existente
     * @param id ID del producto a actualizar
     * @param product Datos actualizados del producto
     * @return Producto actualizado, o null si no existe
     */
    public Product updateProduct(Long id, Product product) {
        Optional<Product> existingProduct = productRepository.findById(id);
        
        if (existingProduct.isPresent()) {
            Product productToUpdate = existingProduct.get();
            productToUpdate.setName(product.getName());
            productToUpdate.setDescription(product.getDescription());
            productToUpdate.setPrice(product.getPrice());
            productToUpdate.setStock(product.getStock());
            return productRepository.save(productToUpdate);
        }
        
        return null;
    }

    /**
     * Elimina un producto por su ID
     * @param id ID del producto a eliminar
     * @return true si se eliminó, false si no existía
     */
    public boolean deleteProduct(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}


