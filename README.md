# poc-spring-security-6-basic-auth - v1.0.3

## Descripcion

Integracion con base de datos (MySQL):

- Usuarios persistidos
- UserDetailsService personalizado
- Registro de usuarios

---

## Ejemplo de registro de usuario

```bash
curl -v http://localhost:8080/register/user \
--header "Content-Type: application/json" \
--data '{
  "username": "juan",
  "password": "1234",
  "role": "USER"
}'
```

---

## Reglas de acceso

| Endpoint        | Acceso  |
|----------------|--------|
| /api/v1/public | Publico |
| /api/v1/user   | USER    |
| /api/v1/admin  | ADMIN   |

---

## Conceptos

- UserDetailsService carga usuarios desde base de datos
- Passwords almacenadas con hashing (BCrypt)
- DaoAuthenticationProvider integra la autenticacion

---

## Consideraciones

- El endpoint de registro permite asignar roles libremente
- Los roles se almacenan como texto