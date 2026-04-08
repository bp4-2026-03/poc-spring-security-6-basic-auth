# poc-spring-security-6-basic-auth - v1.0.1

## Descripcion

Se agrega la dependencia de Spring Security sin configuracion adicional.

Spring Security protege automaticamente todos los endpoints de la aplicacion.

---

## Ejecucion

Para levantar la aplicacion, ejecutar:

`mvn spring-boot:run`

La aplicacion quedara disponible en: http://localhost:8080

---

## Credenciales por defecto

Al iniciar la aplicacion, Spring Security genera una password aleatoria en consola:

Using generated security password: xxxxxxxx-xxxx-xxxx-xxxx-xxxxxxxxxxxx

- Usuario: user
- Password: generado en cada ejecucion

---

## Pruebas

### Sin autenticacion

`curl -v http://localhost:8080/api/v1/public`

Resultado esperado:

- HTTP 401 Unauthorized

---

### Con autenticacion

`curl -v -u user:<password> http://localhost:8080/api/v1/public`

Resultado esperado:

- HTTP 200 OK

---

## Conceptos

- Todos los endpoints quedan protegidos por defecto
- Se utiliza HTTP Basic Authentication
- Spring Security aplica seguridad automaticamente sin configuracion explicita