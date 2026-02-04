API Gateway
Punto de entrada único del sistema que actúa como proxy inverso, centralizando la seguridad, el enrutamiento dinámico y la observabilidad de todo el ecosistema.

Stack Tecnológico
Java: 21

Framework: Spring Cloud Gateway (Reactivo)

Seguridad: Spring Security WebFlux + JWT

Service Discovery: Cliente Eureka con LoadBalancer

Trazabilidad: Micrometer Tracing + Brave

Enrutamiento Dinámico (Routes)
El Gateway utiliza Load Balancing (lb://) para redirigir el tráfico basándose en los nombres de servicios registrados en Eureka:

Auth Service: /api/auth/** -> lb://authService

Order Service: /api/order/** -> lb://orderService

Product Service: /api/product/** -> lb://productService

User Service: /api/user/** -> lb://userService

Seguridad Global
Implementa una capa de seguridad reactiva mediante SecurityWebFilterChain:

Acceso Público: /auth/login y /auth/register.

Acceso Protegido: Cualquier otra ruta requiere un token JWT válido.

Filtros Personalizados:

FilterLoggin: Registro inicial de peticiones entrantes.

FilterJwt: Validación de firma y expiración de tokens antes de despachar a los microservicios.

Observabilidad y Trazabilidad
Distributed Tracing: Generación y propagación automática de traceId y spanId.

Sampling: Configurado al 100% (probability=1.0) para capturar todas las trazas durante el desarrollo.

Logstash: Formateo de logs compatible con ELK/Loki para centralización.

Configuración de Infraestructura
Puerto: 8080 (Puerto principal de la API)

Eureka: Integración activa para descubrir microservicios sin IPs estáticas.

Clave Secreta: Firma de JWT sincronizada mediante la variable ${JWT_SECRET_KEY}.
