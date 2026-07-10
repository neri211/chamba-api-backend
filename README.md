# Chamba API — Backend

API REST para la aplicación Chamba App, un marketplace que conecta clientes con prestadores de servicios (oficios) a domicilio.

> 🔗 Frontend de este proyecto: [chamba-app-mobile](https://github.com/neri211/chamba-app-mobile)

## Funcionalidades

- Autenticación con JWT
- Gestión de clientes y profesionales/oficios
- Solicitudes de servicio y servicios rápidos
- Sistema de mensajería entre cliente y prestador
- Gestión de pagos

## Stack técnico

- **Framework:** Spring Boot
- **Lenguaje:** Java
- **Seguridad:** JWT (JSON Web Tokens)
- **Base de datos:** PostgreSQL
- **Contenedores:** Docker, Docker Compose

## Cómo correr el proyecto

1. Clona el repositorio
```bash
   git clone https://github.com/neri211/chamba-api-backend.git
   cd chamba-api-backend
```

2. Levanta la base de datos con Docker
```bash
   docker-compose up -d
```

3. Corre la aplicación
```bash
   ./mvnw spring-boot:run
```

## Estado del proyecto

🚧 En desarrollo activo.

## Autor

**Neri Alberto Rubio Galicia**
[LinkedIn](https://www.linkedin.com/in/neri-rubio) · [GitHub](https://github.com/neri211)git remote add origin https://github.com/neri211/chamba-app-mobile.git
git push -u origin master