# 🛒 E-Commerce Microservicios - Ejemplo Educativo

Este proyecto es un ejemplo **educativo y sencillo** de arquitectura de microservicios usando **Spring Boot** y **Spring Cloud**. Está diseñado para ser fácil de entender y ejecutar en una laptop normal, sin requerir Docker, Kubernetes u otras herramientas pesadas.

## 📋 Arquitectura

El proyecto consta de **3 microservicios** y un **frontend simple**:

```
┌─────────────┐
│  Frontend   │  (HTML/CSS/JS)
│  (Puerto -) │
└──────┬──────┘
       │ HTTP
       ▼
┌─────────────────┐
│   API Gateway   │  (Puerto 8080)
│  Spring Gateway │
└──────┬──────────┘
       │ Consulta Eureka
       ▼
┌─────────────────┐
│ Discovery Server│  (Puerto 8761)
│  Eureka Server  │
└──────┬──────────┘
       │ Registro
       ▼
┌─────────────────┐
│ Product Service │  (Puerto 8081)
│  Spring Boot    │  + JPA + H2
└─────────────────┘
```

### Componentes

1. **discovery-server** (Puerto 8761)
   - Servidor Eureka que registra y descubre microservicios
   - Dashboard disponible en: http://localhost:8761

2. **api-gateway** (Puerto 8080)
   - Punto de entrada único para todas las peticiones
   - Enruta peticiones a los microservicios usando Eureka
   - Expone rutas: `/api/products/**` → `PRODUCT-SERVICE`

3. **product-service** (Puerto 8081)
   - Microservicio que gestiona productos (CRUD completo)
   - Base de datos H2 (en memoria, no requiere instalación)
   - Endpoints REST: `/products`

4. **frontend** (Sin servidor)
   - HTML/CSS/JavaScript vanilla
   - Consume la API a través del gateway
   - Abrir `index.html` directamente en el navegador

## 🚀 Requisitos Previos

- **Java 17** o superior
- **Maven 3.6+** (o usar el wrapper incluido)
- Un navegador web moderno

## 📦 Estructura del Proyecto

```
micro/
├── discovery-server/          # Servidor Eureka
│   ├── pom.xml
│   └── src/main/java/...
│
├── api-gateway/               # API Gateway
│   ├── pom.xml
│   └── src/main/java/...
│
├── product-service/           # Microservicio de productos
│   ├── pom.xml
│   └── src/main/java/...
│
├── frontend/                  # Frontend simple
│   ├── index.html
│   ├── css/styles.css
│   └── js/app.js
│
└── README.md
```

## 🏃 Orden de Arranque

### 🚀 Método Rápido (Recomendado)

**Windows:**
```powershell
# Ejecuta el script PowerShell (inicia todos los servicios automáticamente)
powershell -ExecutionPolicy Bypass -File .\start-all.ps1

# O ejecuta el script batch
.\start-all.bat
```

El script:
- ✅ Verifica que Java y Maven estén instalados
- ✅ Inicia los servicios en el orden correcto
- ✅ Espera el tiempo necesario entre cada servicio
- ✅ Abre el frontend en el navegador automáticamente

**Para detener todos los servicios:**
```powershell
.\stop-all.ps1
# o
.\stop-all.bat
```

---

### 📝 Método Manual

Si prefieres iniciar los servicios manualmente:

**IMPORTANTE:** Debes iniciar los servicios en este orden:

### 1️⃣ Discovery Server (Primero)

```bash
cd discovery-server
mvn spring-boot:run
```

Espera a que veas el mensaje: `Started DiscoveryServerApplication`

**Verificar:** Abre http://localhost:8761 en tu navegador. Deberías ver el dashboard de Eureka.

---

### 2️⃣ Product Service (Segundo)

En una **nueva terminal**:

```bash
cd product-service
mvn spring-boot:run
```

Espera a que veas: `Started ProductServiceApplication`

**Verificar:** 
- Ve a http://localhost:8761 y deberías ver `PRODUCT-SERVICE` registrado
- Prueba directamente: http://localhost:8081/products (deberías ver productos de ejemplo)

---

### 3️⃣ API Gateway (Tercero)

En una **nueva terminal**:

```bash
cd api-gateway
mvn spring-boot:run
```

Espera a que veas: `Started ApiGatewayApplication`

**Verificar:**
- Ve a http://localhost:8761 y deberías ver `API-GATEWAY` registrado
- Prueba: http://localhost:8080/api/products (debería funcionar igual que el endpoint directo)

---

### 4️⃣ Frontend (Opcional, pero recomendado)

Simplemente abre el archivo `frontend/index.html` en tu navegador.

**Nota:** Si tienes problemas de CORS, puedes usar un servidor HTTP simple:

```bash
# Con Python 3
cd frontend
python -m http.server 3000

# Luego abre: http://localhost:3000
```

O usa la extensión "Live Server" de VS Code.

## 🧪 Probar la Aplicación

### Scripts de Prueba

**Probar la API automáticamente:**
```powershell
# Windows PowerShell
powershell -ExecutionPolicy Bypass -File .\test-api.ps1

# O con batch
.\test-api.bat
```

Este script prueba:
- ✅ Product Service directamente
- ✅ API Gateway
- ✅ Creación de productos
- ✅ Listado de productos

---

### Pruebas Manuales

### 1. Ver Eureka Dashboard

Abre: **http://localhost:8761**

Deberías ver:
- `PRODUCT-SERVICE` registrado
- `API-GATEWAY` registrado

### 2. Probar API directamente en Product Service

```bash
# Listar productos
curl http://localhost:8081/products

# Obtener un producto por ID
curl http://localhost:8081/products/1

# Crear un producto
curl -X POST http://localhost:8081/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Nuevo Producto",
    "description": "Descripción del producto",
    "price": 99.99,
    "stock": 10
  }'
```

### 3. Probar API a través del Gateway

```bash
# Listar productos (a través del gateway)
curl http://localhost:8080/api/products

# Crear producto (a través del gateway)
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Producto desde Gateway",
    "description": "Creado vía gateway",
    "price": 149.99,
    "stock": 5
  }'
```

### 4. Usar el Frontend

1. Abre `frontend/index.html` en tu navegador
2. Deberías ver una tabla con productos de ejemplo
3. Puedes agregar nuevos productos usando el formulario
4. Puedes eliminar productos usando el botón "Eliminar"

## 📚 Explicación de Componentes

### Discovery Server (Eureka)

**¿Qué hace?**
- Actúa como un "directorio telefónico" de microservicios
- Los servicios se registran automáticamente cuando inician
- Otros servicios consultan Eureka para encontrar dónde están los microservicios

**Configuración clave:**
```properties
server.port=8761
eureka.client.register-with-eureka=false  # No se registra a sí mismo
eureka.client.fetch-registry=false       # No necesita obtener el registro
```

### API Gateway

**¿Qué hace?**
- Punto de entrada único para todas las peticiones
- Enruta peticiones a los microservicios correctos
- Usa Eureka para descubrir dónde están los servicios

**Configuración clave:**
```properties
server.port=8080
spring.cloud.gateway.routes[0].uri=lb://PRODUCT-SERVICE  # lb:// = load balancer (usa Eureka)
spring.cloud.gateway.routes[0].predicates[0]=Path=/api/products/**
```

**Flujo de una petición:**
1. Cliente: `GET http://localhost:8080/api/products`
2. Gateway recibe la petición
3. Gateway consulta Eureka: "¿Dónde está PRODUCT-SERVICE?"
4. Eureka responde: "En http://localhost:8081"
5. Gateway reenvía: `GET http://localhost:8081/products`
6. Gateway devuelve la respuesta al cliente

### Product Service

**¿Qué hace?**
- Gestiona productos (CRUD completo)
- Usa H2 como base de datos (en memoria)
- Se registra en Eureka al iniciar

**Capas del microservicio:**
- **Entity (Product)**: Clase JPA que representa un producto
- **Repository (ProductRepository)**: Interfaz para acceso a datos
- **Service (ProductService)**: Lógica de negocio
- **Controller (ProductController)**: Endpoints REST

**Endpoints:**
- `GET /products` → Lista todos
- `GET /products/{id}` → Obtiene uno por ID
- `POST /products` → Crea uno nuevo
- `PUT /products/{id}` → Actualiza uno existente
- `DELETE /products/{id}` → Elimina uno

**Base de datos H2:**
- Consola disponible en: http://localhost:8081/h2-console
- JDBC URL: `jdbc:h2:mem:productdb`
- Usuario: `sa`
- Contraseña: (vacía)

## 🔧 Dependencias Principales

### discovery-server
- `spring-cloud-starter-netflix-eureka-server`: Servidor Eureka

### api-gateway
- `spring-cloud-starter-gateway`: Spring Cloud Gateway
- `spring-cloud-starter-netflix-eureka-client`: Cliente Eureka

### product-service
- `spring-boot-starter-web`: Endpoints REST
- `spring-boot-starter-data-jpa`: Persistencia con JPA
- `h2`: Base de datos en memoria
- `spring-cloud-starter-netflix-eureka-client`: Cliente Eureka
- `spring-boot-starter-validation`: Validación de datos

## 🐛 Solución de Problemas

### El servicio no se registra en Eureka

1. Verifica que el Discovery Server esté corriendo primero
2. Verifica que la URL de Eureka en `application.properties` sea correcta
3. Espera unos segundos, el registro puede tardar

### Error de CORS en el frontend

- El gateway ya tiene CORS habilitado para `*`
- Si persiste, verifica que estés accediendo al gateway en `localhost:8080`

### Puerto ya en uso

- Cambia el puerto en `application.properties` del servicio que da error
- O cierra la aplicación que está usando ese puerto

### No se ven productos

- Verifica que `product-service` esté corriendo
- Verifica que el gateway pueda comunicarse con el servicio (revisa Eureka)
- Prueba acceder directamente a `http://localhost:8081/products`

## 📖 Conceptos Clave Aprendidos

1. **Microservicios**: Servicios independientes que se comunican entre sí
2. **Service Discovery (Eureka)**: Los servicios se registran y descubren automáticamente
3. **API Gateway**: Punto de entrada único que enruta peticiones
4. **Load Balancing**: Eureka permite balanceo de carga automático
5. **Separación de responsabilidades**: Cada servicio tiene una función específica

## 🎓 Próximos Pasos (Opcional)

Si quieres extender este ejemplo:

1. Agregar más microservicios (ej: `order-service`, `user-service`)
2. Implementar autenticación y autorización
3. Agregar circuit breakers (Resilience4j)
4. Implementar logging centralizado
5. Agregar tests unitarios e integración

## 📝 Notas

- Este es un ejemplo **educativo**, no para producción
- H2 es una base de datos en memoria (los datos se pierden al reiniciar)
- No hay autenticación ni seguridad implementada
- El frontend es muy básico, solo para demostración

## 👨‍💻 Autor

Ejemplo creado para fines educativos en cursos de arquitectura de microservicios.

---

**¡Disfruta aprendiendo sobre microservicios! 🚀**

