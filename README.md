# Kata 3: servicio web y JSON

Ingeniería de Software 2 (ULPGC) · HOUYAME LIAZIDI DAOUDI

## Objetivo

Consumir un servicio web con `HttpClient`, convertir la respuesta JSON en objetos Java con Gson, guardar las fotos de los usuarios y escribir un resumen transformado en un fichero JSON UTF-8.

## Vídeo explicativo

https://youtu.be/c2Ke6jNXc2I

## Dependencias

- JDK 21 o superior (compilación para la versión 21)
- Maven
- Gson 2.14.0
- Conexión a internet para `Main`

## Compilar y ejecutar

1. Abrir el proyecto en IntelliJ IDEA y recargar Maven (`Ctrl+Shift+O`).
2. Ejecutar `software.ulpgc.katas.Main`. Argumento opcional: `all` (por defecto), `female` o `male`.
3. Resultado: fotos en `users/` y resumen en `summary.json`.

## Servicio y contrato

`GET https://randomuser.me/api?results=20&nat=us,gb&seed=kata3`

Ejemplo de entrada (solo los campos usados):

```json
{"results": [{"gender": "female",
  "name": {"first": "Ana", "last": "Test"},
  "dob": {"date": "2000-01-01T00:00:00Z"},
  "picture": {"large": "http://.../photo"}}]}
```

Ejemplo de salida:

```json
{"names": ["Ana Test"], "total": 1}
```

## Estructura (`software.ulpgc.katas`)

- `domain.model`: `User`, `Gender`, `UsersSummary`.
- `domain.UserSummarizer`: filtra, ordena y cuenta.
- `ports`: `UserReader` y `UserWriter`.
- `adapters.JsonRandomUserReader`: petición HTTP, tiempo de espera, estado y deserialización.
- `adapters.UserDto`: campos del JSON externo.
- `adapters.FileUserWriter`, `adapters.JsonSummaryWriter`: escritura de fotos y JSON.
- `adapters.ErrorMessages`: mensajes según el tipo de error.
- `Main`: configuración y coordinación.
- `LocalServerDemo`: pruebas con un servidor local.

## Repetir las comprobaciones

Ejecutar `LocalServerDemo` (no necesita internet). Comprueba respuesta conocida, HTTP 500, JSON inválido, tiempo de espera agotado y fallo de conexión en el puerto 1.

## Flujo Git

Trabajo en `develop` e integración en `main` con merge `--no-ff`.

## Repeticiones

| Repetición | Variación |
|---|---|
| 1 | Resumen de todos los usuarios |
| 2 | Resumen solo de mujeres |
| 3 | Resumen de todos los usuarios; versión final |
