# TECHLAB – Proyecto Final Back-End Java

Proyecto e-commerce con API REST en Java 17 + Spring Boot + Spring Data JPA + MySQL y frontend HTML/CSS/JavaScript.

## Requisitos
- JDK 17
- Maven 3.6+
- MySQL 8+
- Navegador moderno

## Base de datos
1. Iniciar MySQL.
2. Crear la base (opcional, Hibernate la crea si el usuario tiene permisos): `CREATE DATABASE techlab_db;`
3. Revisar `backend/src/main/resources/application.properties`. Por defecto usa usuario `root` y contraseña vacía. También se puede configurar `DB_URL`, `DB_USER`, `DB_PASSWORD` como variables de entorno.

## Ejecutar backend
Desde la carpeta `backend`:

```bash
mvn spring-boot:run
```

La API queda en `http://localhost:8080`.

## Ejecutar frontend
Abrir `frontend/index.html` con Live Server (VS Code) o un servidor estático. El frontend consume `http://localhost:8080/api`.

## Endpoints principales
- `GET /api/productos`, `GET /api/productos/{id}`, `GET /api/productos/buscar?nombre=...`
- `POST /api/productos`, `PUT /api/productos/{id}`, `DELETE /api/productos/{id}`
- `GET /api/categorias`, `POST /api/categorias`, `DELETE /api/categorias/{id}`
- `GET /api/usuarios`, `POST /api/usuarios`, `GET /api/usuarios/{id}`, `GET /api/usuarios/{id}/pedidos`
- `GET /api/pedidos`, `POST /api/pedidos`, `PATCH /api/pedidos/{id}/estado`
- `GET /api/admin/stock-bajo`

### Crear pedido (JSON)
```json
{"usuarioId":1,"productos":{"1":2,"3":1}}
```
El pedido se crea en estado `PENDIENTE`. Al cambiarlo a `CONFIRMADO`, se valida el stock y se descuenta. Si se cancela un pedido confirmado/enviado, el stock se reintegra.

### Cambiar estado
```json
{"estado":"CONFIRMADO"}
```
Estados: `PENDIENTE`, `CONFIRMADO`, `ENVIADO`, `ENTREGADO`, `CANCELADO`.

## Orden sugerido para probar
1. Crear una categoría por `POST /api/categorias` con `{"nombre":"Accesorios","descripcion":"Accesorios tecnológicos"}`.
2. Crear un usuario desde el frontend o `POST /api/usuarios` con `{"nombre":"Usuario Demo","email":"demo@techlab.com"}`.
3. Crear productos desde Administración o Postman.
4. Agregar al carrito y confirmar un pedido.
5. Consultar historial y alertas de stock.

## Notas de entrega
Este proyecto es una base académica funcional y extensible. No implementa autenticación/autorización ni pagos reales. Configurar credenciales locales de MySQL antes de ejecutar. El frontend se entrega incluido en este ZIP como interfaz compatible con la API.
