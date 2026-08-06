# Getting Started

### Reference Documentation
For further reference, please consider the following sections:

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/3.5.16/maven-plugin)
* [Create an OCI image](https://docs.spring.io/spring-boot/3.5.16/maven-plugin/build-image.html)
* [Spring Web](https://docs.spring.io/spring-boot/3.5.16/reference/web/servlet.html)
* [Thymeleaf](https://docs.spring.io/spring-boot/3.5.16/reference/web/servlet.html#web.servlet.spring-mvc.template-engines)
* [Spring Data JPA](https://docs.spring.io/spring-boot/3.5.16/reference/data/sql.html#data.sql.jpa-and-spring-data)
* [Validation](https://docs.spring.io/spring-boot/3.5.16/reference/io/validation.html)

### Guides
The following guides illustrate how to use some features concretely:

* [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service/)
* [Serving Web Content with Spring MVC](https://spring.io/guides/gs/serving-web-content/)
* [Building REST services with Spring](https://spring.io/guides/tutorials/rest/)
* [Handling Form Submission](https://spring.io/guides/gs/handling-form-submission/)
* [Accessing Data with JPA](https://spring.io/guides/gs/accessing-data-jpa/)
* [Validation](https://spring.io/guides/gs/validating-form-input/)

### Maven Parent overrides

Due to Maven's design, elements are inherited from the parent POM to the project POM.
While most of the inheritance is fine, it also inherits unwanted elements like `<license>` and `<developers>` from the parent.
To prevent this, the project POM contains empty overrides for these elements.
If you manually switch to a different parent and actually want the inheritance, you need to remove those overrides.

### Servicios Web propios

**1. Interfaz con WS Público de Tasa Cambiaria**
`POST /monedas/actualizar-tasas` (botón en la pantalla de Monedas) — consume
`https://open.er-api.com/v6/latest/USD` y actualiza la "Última Tasa Cambiaria"
de cada moneda registrada, respecto al Peso Dominicano (DOP).

**2. WS de registro automático de Asiento Contable (para los Auxiliares)**

`POST /api/entradas`

Estructura acordada con el profesor ("Forma 2"): una sola línea con la cuenta
a debitar, la cuenta a acreditar y el monto. Contabilidad genera
automáticamente el número de asiento, la fecha del sistema y el estado — el
grupo auxiliar **no** debe enviar esos tres datos.

```json
{
  "auxiliarId": 2,
  "cuentaDebitoId": 3,
  "cuentaCreditoId": 1,
  "descripcion": "Pago nómina quincena Agosto",
  "monto": 50000.00
}
```

Respuesta (`201 Created`):

```json
{
  "numeroAsiento": 7,
  "fecha": "2026-08-06",
  "descripcion": "Pago nómina quincena Agosto",
  "auxiliar": "Nóminas",
  "cuentaDebito": "Caja Chica",
  "cuentaCredito": "Caja General",
  "monto": 50000.00,
  "estado": "ACTIVO",
  "mensaje": "Asiento contable registrado correctamente"
}
```

En caso de error (auxiliar/cuenta inexistente o inactiva, cuenta que no
permite transacciones, o cuenta débito == cuenta crédito) responde
`400 Bad Request` con el detalle en `errores`.

**3. Consulta por criterios**
`GET /entradas/buscar?cuentaId=&auxiliarId=&fechaDesde=&fechaHasta=&estado=`
— todos los parámetros son opcionales.

