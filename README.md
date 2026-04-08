
# poc-spring-security-6-basic-auth - v1.0.0

## Descripcion

Version inicial del proyecto sin ningun mecanismo de seguridad implementado.

Todos los endpoints son publicos y pueden ser accedidos libremente, sin autenticacion ni autorizacion.

---

## Ejecucion

Para levantar la aplicacion, ejecutar:

`mvn spring-boot:run`

La aplicacion quedara disponible en: http://localhost:8080

---

## Endpoints disponibles

``` bash
curl http://localhost:8080/api/v1/public
curl http://localhost:8080/api/v1/user
curl http://localhost:8080/api/v1/admin
```

---

## Comportamiento esperado

- Todos los endpoints responden con HTTP 200 OK
- No se requiere autenticacion
- No existe control de acceso
- Cualquier usuario puede acceder a todos los recursos
