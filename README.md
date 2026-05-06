# UsuarioControlador — API REST de ejemplo

Breve documentación del proyecto y ejemplos para probar la API desde la línea de comandos con `curl`.

Requisitos
- Java 21+ (el POM tiene `<java.version>21</java.version>`, aunque las pruebas se ejecutaron con Java 25 en el entorno de desarrollo).
- Maven (se incluye `mvnw` para envolver Maven).

Cómo ejecutar la aplicación

Desde la raíz del proyecto:

```cmd
cd C:\Users\nestor.a.molina\eclipse-workspace\UsuarioControlador
mvnw.cmd spring-boot:run
```

Esto iniciará el servidor en http://localhost:8080 por defecto.

Cómo ejecutar los tests

```cmd
mvnw.cmd test
```

Endpoints disponibles

- GET /usuarios
  - Devuelve la lista de usuarios almacenados (JSON array de objetos `UsuarioDto`).

- POST /usuarios
  - Crea un nuevo usuario.
  - Request body: JSON con la propiedad `nombre` (obligatorio, no vacío).
  - Response: 201 Created, header `Location` apuntando a `/usuarios/{id}`, y body JSON con el `UsuarioDto` creado:
    ```json
    {
      "id": "<uuid>",
      "nombre": "Juan"
    }
    ```

- GET /usuarios/{usuarioId}
  - Devuelve el `UsuarioDto` con ese id si existe, o `null` si no existe (la implementación actual devuelve el valor del mapa, sin manejo adicional de 404).

- DELETE /usuarios/{usuarioId}
  - Elimina el usuario (implementado en el servicio; el controlador no expone explícitamente un endpoint DELETE en este ejemplo, puedes añadirlo si lo deseas).

Validaciones

- `nombre` está anotado con `@NotBlank`. Si envías un `POST /usuarios` con `"nombre":""` o sin `nombre`, la respuesta será 400 Bad Request con un body JSON estructurado por el `ApiExceptionHandler`:

```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": {
    "nombre": "must not be blank"
  }
}
```

Ejemplos con curl (Windows cmd.exe)

- Crear usuario válido:

```cmd
curl -i -X POST ^
  -H "Content-Type: application/json" ^
  -d "{\"nombre\":\"Juan\"}" ^
  http://localhost:8080/usuarios
```

Respuesta esperada (ejemplo):

HTTP/1.1 201 Created
Location: /usuarios/0f8fad5b-d9cb-469f-a165-70867728950e
Content-Type: application/json

{"id":"0f8fad5b-d9cb-469f-a165-70867728950e","nombre":"Juan"}

- Crear usuario inválido (nombre vacío):

```cmd
curl -i -X POST ^
  -H "Content-Type: application/json" ^
  -d "{\"nombre\":\"\"}" ^
  http://localhost:8080/usuarios
```

Respuesta esperada: 400 Bad Request con un body JSON que contiene el mapa `errors`.

Documentación automática (OpenAPI / Swagger)

Tras añadir Springdoc, la API expone documentación OpenAPI y una interfaz Swagger UI:

- OpenAPI JSON: http://localhost:8080/v3/api-docs
- Swagger UI: http://localhost:8080/swagger-ui/index.html

Abre el Swagger UI en tu navegador para explorar los endpoints y probar las operaciones desde la interfaz web.

Notas de implementación importantes

- `UsuarioDto` es un `record` con campos `UUID id` y `String nombre`. Jackson está configurado mediante `@JsonCreator` y `@JsonProperty` para deserializar correctamente.
- `UsuarioServicio` mantiene un `Map<UUID, UsuarioDto>` en memoria. `crear` genera un id, crea un `UsuarioDto` con id y nombre y lo almacena.
- `UsuarioControlador` devuelve `ResponseEntity<UsuarioDto>` con `Location` y el DTO creado en el body.
- `ApiExceptionHandler` formatea errores de validación y errores JSON malformados en respuestas JSON consistentes.

Qué puedes mejorar o añadir

- Manejar 404 en `GET /usuarios/{id}` devolviendo 404 Not Found cuando no exista.
- Añadir persistencia real (base de datos) en lugar del mapa en memoria.
- Añadir endpoints para DELETE y PUT y sus validaciones.
- Añadir OpenAPI/Swagger para documentación automática.

Si quieres que implemente alguno de estos cambios (404, persistencia, documento OpenAPI, etc.) dímelo y lo hago.
