# poc-spring-security-6-basic-auth - v1.0.2

## Descripcion

Configuracion explicita de Spring Security con:

- Usuarios en memoria
- Roles
- Reglas de acceso

---

## Usuarios

| Usuario | Password | Rol   |
|--------|----------|------|
| juan   | 1234     | USER |
| maria  | 1234     | ADMIN |

---

## Reglas de acceso

| Endpoint        | Acceso  |
|----------------|--------|
| /api/v1/public | Publico |
| /api/v1/user   | USER    |
| /api/v1/admin  | ADMIN   |

---

## Pruebas

| Comando `curl`                                                   | Resultado esperado    |
|------------------------------------------------------------------|-----------------------|
| `curl -v http://localhost:8080/api/v1/public`                    | HTTP 200 OK           |
| `curl -v http://localhost:8080/api/v1/user`                      | HTTP 401 Unauthorized |
| `curl -v -u juan:1234 http://localhost:8080/api/v1/user`         | HTTP 200 OK           |
| `curl -v -u maria:1234 http://localhost:8080/api/v1/user`        | HTTP 403 Forbidden    |
| `curl -v http://localhost:8080/api/v1/admin`                     | HTTP 401 Unauthorized |
| `curl -v -u juan:1234 http://localhost:8080/api/v1/admin`        | HTTP 403 Forbidden    |
| `curl -v -u maria:1234 http://localhost:8080/api/v1/admin`       | HTTP 200 OK           |

---

## Resultados esperados

- 200 OK -> acceso permitido
- 401 Unauthorized -> no autenticado
- 403 Forbidden -> autenticado sin permisos

---

## Conceptos

- Autenticacion: quien sos
- Autorizacion: que podes hacer
- HTTP Basic envia credenciales en cada request