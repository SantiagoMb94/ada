# DOCUMENTACIÓN DE LA API REST

## Base URL
```
http://localhost:8080/api
```

## 1. COMPANY API (PUNTO 4 JUNIOR)

### Endpoints CRUD para Company

#### Crear Company
```http
POST /api/companies
Content-Type: application/json

{
    "codigoCompany": "EMP001",
    "nameCompany": "Empresa Ejemplo",
    "descriptionCompany": "Descripción de la empresa"
}
```

#### Obtener todas las Companies
```http
GET /api/companies
```

#### Obtener Company por ID
```http
GET /api/companies/{id}
```

#### Obtener información de Company por código (REQUERIMIENTO ESPECÍFICO)
```http
GET /api/companies/codigo/{codigoCompany}
```

**Respuesta:**
```json
{
    "codigoCompany": "EMP001",
    "nameCompany": "Empresa Ejemplo",
    "appName": "Aplicación Web",
    "version": "1.0.0"
}
```

#### Actualizar Company
```http
PUT /api/companies/{id}
Content-Type: application/json

{
    "codigoCompany": "EMP001",
    "nameCompany": "Empresa Actualizada",
    "descriptionCompany": "Nueva descripción"
}
```

#### Eliminar Company
```http
DELETE /api/companies/{id}
```

## 2. DATA PROCESSING API (PUNTO 3 JUNIOR)

### Procesar datos temporales
```http
POST /api/data-processing/process-temporary-data
```

### Llenar datos temporales de prueba
```http
POST /api/data-processing/fill-temp-data
```

### Eliminar duplicados
```http
POST /api/data-processing/remove-duplicates
```

## 3. SENIOR TEST API

### 3.1 Eliminación de Datos Duplicados (PUNTO 1 SENIOR)
```http
POST /api/senior-test/remove-duplicates
```

### 3.2 Calculadora (PUNTO 2 SENIOR)

#### Suma
```http
POST /api/senior-test/calculator/add?a=10&b=5
```

#### Resta
```http
POST /api/senior-test/calculator/subtract?a=10&b=5
```

#### Multiplicación
```http
POST /api/senior-test/calculator/multiply?a=10&b=5
```

#### División
```http
POST /api/senior-test/calculator/divide?a=10&b=5
```

#### Raíz Cuadrada
```http
POST /api/senior-test/calculator/sqrt?number=16
```

#### Módulo
```http
POST /api/senior-test/calculator/modulo?a=10&b=3
```

#### Potencia
```http
POST /api/senior-test/calculator/power?base=2&exponent=3
```

### 3.3 Generador de Palabras (PUNTO 3 SENIOR)

#### Generar palabras válidas
```http
GET /api/senior-test/word-generator/words
```

#### Obtener estadísticas de caracteres
```http
GET /api/senior-test/word-generator/statistics
```

#### Obtener explicación del enfoque
```http
GET /api/senior-test/word-generator/explanation
```

## Códigos de Respuesta HTTP

- **200 OK**: Operación exitosa
- **201 Created**: Recurso creado exitosamente
- **400 Bad Request**: Error en la solicitud
- **404 Not Found**: Recurso no encontrado
- **500 Internal Server Error**: Error interno del servidor

## Ejemplos de Uso

### Crear una nueva empresa
```bash
curl -X POST http://localhost:8080/api/companies \
  -H "Content-Type: application/json" \
  -d '{
    "codigoCompany": "TECH001",
    "nameCompany": "Tech Solutions",
    "descriptionCompany": "Empresa de tecnología"
  }'
```

### Obtener información por código
```bash
curl http://localhost:8080/api/companies/codigo/TECH001
```

### Realizar operación matemática
```bash
curl -X POST "http://localhost:8080/api/senior-test/calculator/add?a=15.5&b=7.3"
```

### Generar palabras
```bash
curl http://localhost:8080/api/senior-test/word-generator/words
```

## Notas Importantes

1. **Validaciones**: Todos los endpoints incluyen validaciones de entrada
2. **Manejo de Errores**: Errores manejados con códigos HTTP apropiados
3. **Transacciones**: Operaciones de base de datos protegidas con transacciones
4. **Logging**: Operaciones importantes registradas en consola
5. **CORS**: API configurada para permitir acceso desde cualquier origen
