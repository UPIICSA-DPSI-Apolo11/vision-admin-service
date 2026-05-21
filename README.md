# vision-admin-service

Microservicio del actor Administrador para SIGCAO.

## Headers temporales preparados para LIMBO

Mientras LIMBO termina su integracion, el servicio resuelve el actor desde:

- `X-LIMBO-SUBJECT-ID` o temporalmente `X-SUJETO`
- `X-LIMBO-ROLE-ID` o temporalmente `X-ROL`
- `X-LIMBO-BRANCH-ID` o temporalmente `X-SUCURSAL`
- `X-LIMBO-USERNAME` o temporalmente `X-USUARIO`

Cuando LIMBO entregue JWT o un gateway con contexto autenticado, solo se reemplaza `LimboActorResolver`.

## Ejecutar

Configura MySQL real:

```powershell
$env:SIGCAO_DB_URL="jdbc:mysql://host:3306/SIGCAO?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true"
$env:SIGCAO_DB_USERNAME="usuario"
$env:SIGCAO_DB_PASSWORD="password"
.\mvnw.cmd spring-boot:run
```

Pruebas:

```powershell
.\mvnw.cmd test
```

## Endpoints base

- `GET /api/admin/dashboard`
- `GET /api/admin/usuarios`
- `POST /api/admin/usuarios`
- `PUT /api/admin/usuarios/{id}`
- `PATCH /api/admin/usuarios/{id}/archivar?force=false`
- `GET /api/admin/inventario`
- `POST /api/admin/inventario/movimientos`
- `GET /api/admin/reportes/operativo?from=2026-05-01&to=2026-05-20`
- `GET /api/admin/configuracion` solo A1
- `GET /api/admin/auditoria` solo A1

Ejemplo A1:

```powershell
curl.exe -H "X-LIMBO-SUBJECT-ID: 1" -H "X-LIMBO-ROLE-ID: 1" -H "X-LIMBO-USERNAME: gerente" http://localhost:8080/api/admin/dashboard
```

Ejemplo A2:

```powershell
curl.exe -H "X-LIMBO-SUBJECT-ID: 2" -H "X-LIMBO-ROLE-ID: 2" -H "X-LIMBO-BRANCH-ID: 1" -H "X-LIMBO-USERNAME: encargado" http://localhost:8080/api/admin/usuarios/asesores
```
