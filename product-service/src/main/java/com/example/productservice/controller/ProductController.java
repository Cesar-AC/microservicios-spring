package com.example.productservice.controller;

import com.example.productservice.entity.Product;
import com.example.productservice.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * PRODUCT CONTROLLER
 * 
 * Controlador REST que expone los endpoints HTTP para gestionar productos.
 * 
 * Este controlador recibe las peticiones HTTP y las delega al ProductService.
 * 
 * Endpoints disponibles:
 * - GET    /products       -> Lista todos los productos
 * - GET    /products/{id}  -> Obtiene un producto por ID
 * - POST   /products       -> Crea un nuevo producto
 * - PUT    /products/{id}  -> Actualiza un producto
 * - DELETE /products/{id}  -> Elimina un producto
 * 
 * Nota: Estos endpoints también están disponibles a través del API Gateway
 * en la ruta /api/products/**
 */
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    /**
     * GET /products
     * Lista todos los productos
     */
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /products/{id}
     * Obtiene un producto por su ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * POST /products
     * Crea un nuevo producto
     * 
     * @Valid: Valida que el producto cumpla con las restricciones (@NotBlank, @NotNull, etc.)
     */
    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        Product createdProduct = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdProduct);
    }

    /**
     * PUT /products/{id}
     * Actualiza un producto existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, 
                                                  @Valid @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);
        
        if (updatedProduct != null) {
            return ResponseEntity.ok(updatedProduct);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /products/{id}
     * Elimina un producto
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productService.deleteProduct(id);
        
        if (deleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}


