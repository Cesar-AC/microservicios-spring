# Informe Técnico: Arquitectura de Plataforma E-commerce B2C con Microservicios

## 1. Visión General de la Arquitectura

El sistema implementado es una plataforma de comercio electrónico B2C (Business-to-Consumer) basada en una arquitectura de **microservicios** utilizando el ecosistema **Spring Cloud**. Esta arquitectura desacoplada permite escalabilidad, mantenibilidad y despliegue independiente de componentes funcionales.

Los componentes principales del sistema son:
1.  **Discovery Server (Eureka)**: Registro y descubrimiento de servicios.
2.  **API Gateway**: Punto de entrada único, enrutamiento y balanceo de carga.
3.  **Microservicios de Negocio**:
    *   `product-service`: Gestión de catálogo e inventario.
    *   `user-service`: Gestión de identidades y autenticación.
    *   `order-service`: Gestión de transacciones y pedidos.
4.  **Frontend**: Interfaz de usuario moderna y responsiva (SPA).

---

## 2. Desglose por Microservicio

### 2.1. Servicio de Productos (Product Service)

Este servicio es el núcleo del catálogo comercial. Gestiona la información de los productos, su inventario y presentación visual.

**Responsabilidades:**
*   Gestión CRUD del catálogo de productos (Crear, Leer, Actualizar, Eliminar).
*   Provisión de detalles de productos (imágenes, descripciones, precios).
*   Control de stock (Inventario).

**Implementación Clave:**

*   **Entidad del Modelo (`Product.java`)**:
    Se actualizó la entidad para incluir `imageUrl`, permitiendo la asociación de recursos visuales para el frontend.

    ```java
    @Entity
    @Table(name = "products")
    public class Product {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer stock;
        private String imageUrl; // Campo añadido para gestión de imágenes
        
        // Constructores, Getters y Setters...
    }
    ```

*   **Inicialización de Datos (`DataInitializer.java`)**:
    Se implementó un cargador de datos (`CommandLineRunner`) que pre-carga el sistema con productos de demostración tecnológicos y sus respectivas imágenes al iniciar el servicio.

---

### 2.2. Servicio de Usuarios (User Service)

Encargado de la seguridad y la gestión de la identidad de los clientes y administradores dentro de la plataforma.

**Responsabilidades:**
*   Registro de nuevos usuarios.
*   Autenticación (Login) y validación de credenciales.
*   Gestión de roles (ADMIN vs USER) para control de acceso (ej. Panel Administrativo).

**Implementación Clave:**

*   **Lógica de Negocio (`UserService.java`)**:
    Implementa la validación de duplicados y la asignación de roles predeterminados.

    ```java
    public User registerUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("El usuario ya existe");
        }
        user.setRole("USER"); // Rol por defecto
        return userRepository.save(user);
    }
    ```

*   **Controlador REST (`UserController.java`)**:
    Expone endpoints para registro y login, devolviendo respuestas JSON estructuradas.

---

### 2.3. Servicio de Pedidos (Order Service)

Gestiona el ciclo de vida de las transacciones de compra.

**Responsabilidades:**
*   Recepción y creación de nuevos pedidos desde el carrito de compras.
*   Persistencia histórica de las ventas.
*   Consulta de pedidos por usuario (para la vista "Mis Pedidos").
*   Consulta de todas las ventas (para el Dashboard Administrativo).

**Implementación Clave:**

*   **Entidad de Pedido (`Order.java`)**:
    Almacena quién compró (`userId`), cuánto gastó (`totalAmount`) y cuándo (`orderDate`).

    ```java
    @Entity
    @Table(name = "orders")
    public class Order {
        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private Long userId;
        private BigDecimal totalAmount;
        private LocalDateTime orderDate;
        private String status; // Ej: COMPLETED
    }
    ```

---

### 2.4. API Gateway

Actúa como el guardia de tráfico del sistema. El frontend no se comunica directamente con los microservicios, sino que pasa a través de este Gateway.

**Configuración (`application.properties`):**
Define las rutas dinámicas y utiliza Eureka para localizar las instancias de los servicios (Load Balancing).

```properties
# Rutas Dinámicas
spring.cloud.gateway.routes[0].uri=lb://PRODUCT-SERVICE
spring.cloud.gateway.routes[0].predicates[0]=Path=/api/products/**

spring.cloud.gateway.routes[1].uri=lb://USER-SERVICE
spring.cloud.gateway.routes[1].predicates[0]=Path=/api/users/**
```

---

## 3. Frontend (Interfaz de Usuario)

El frontend se desarrolló utilizando tecnologías web estándar (HTML5, CSS3, JavaScript ES6+) sin frameworks pesados para demostrar el consumo puro de APIs REST.

**Características Implementadas:**
*   **Diseño Visual (Aesthetics)**: Estilo "Dark Glassmorphism" con acentos neón y tipografía moderna (Inter).
*   **Interactividad**:
    *   **Carrito de Compras**: Lógica en JS (`app.js`) usando `localStorage` para persistencia local.
    *   **Modales Dinámicos**: Visualización de detalles de productos sin recargar la página.
    *   **Seguridad**: Manejo de sesión de usuario y protección de rutas administrativas en el cliente (`auth.js`).
*   **Panel Administrativo**: Interfaz dedicada para la gestión del sistema (Agregar productos, ver ventas), accesible solo por usuarios con rol `ADMIN`.

---

## 4. Tecnologías Utilizadas

*   **Lenguaje**: Java 17
*   **Framework Backend**: Spring Boot 3.1.5
*   **Orquestación**: Spring Cloud (Eureka Server, API Gateway)
*   **Base de Datos**: H2 (In-memory, para prototipado rápido)
*   **Build Tool**: Maven 3.9
*   **Cliente Web**: Fetch API (JavaScript asíncrono)

---

Este informe detalla la construcción y funcionamiento de la plataforma **Cesar AC Tech**, demostrando una arquitectura escalable lista para entornos productivos B2C.
