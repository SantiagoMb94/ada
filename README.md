# Prueba Java Senior - Solución Completa

## Resumen Ejecutivo

He desarrollado una solución completa para la prueba técnica de Java Senior, implementando tanto los requisitos Junior (4 actividades) como Senior (3 actividades). El proyecto está construido con Spring Boot 3.5.4 y Java 17, siguiendo las mejores prácticas de arquitectura de software.

## Tecnologías Implementadas

- **Java 17** - Versión LTS para estabilidad y rendimiento
- **Spring Boot 3.5.4** - Framework principal para el desarrollo
- **Spring Data JPA** - Persistencia de datos y mapeo objeto-relacional
- **H2 Database** - Base de datos en memoria para desarrollo y pruebas
- **Gradle** - Sistema de construcción del proyecto
- **Lombok** - Reducción de código boilerplate

## Arquitectura del Sistema

El proyecto sigue una arquitectura en capas bien definida:

```
src/main/java/Proceso/ada/
├── entity/           # Entidades JPA para mapeo de base de datos
├── repository/       # Capa de acceso a datos
├── service/         # Lógica de negocio y operaciones
├── controller/      # Controladores REST para la API
└── dto/            # Objetos de transferencia de datos

docs/               # Documentación técnica completa
```

## Implementación de Requisitos Junior

### 1. Diagrama de Relaciones Entidad-Relación
He creado un diagrama ER completo que ilustra las relaciones entre las tablas COMPANY, APPLICATION, VERSION y VERSION_COMPANY. El diagrama incluye:
- Claves primarias (PK) para cada entidad
- Claves foráneas (FK) para las relaciones
- Claves únicas (UK) según los requisitos del negocio
- Restricciones de integridad referencial

Documentación completa en: `docs/DIAGRAMA_ER.md`

### 2. Script SQL para VERSION_COMPANY
Script DDL completo para la creación de la tabla VERSION_COMPANY con:
- Definición de columnas y tipos de datos
- Clave primaria auto-incremental
- Claves foráneas hacia COMPANY y VERSION
- Restricciones de unicidad apropiadas
- Índices para optimización de consultas

Script disponible en: `docs/SCRIPTS_SQL.md`

### 3. Procesamiento de Datos Temporales
Implementé un servicio (`DataProcessingService`) que:
- Lee datos desde la tabla temporal TMP_LLENAR_CAMPOS
- Valida la integridad de los datos de entrada
- Inserta o actualiza registros en las cuatro tablas principales
- Mantiene la consistencia referencial durante el proceso
- Maneja transacciones para garantizar atomicidad

Endpoint: `POST /api/data-processing/process-temporary-data`

### 4. API REST para Entidad COMPANY
API completa con operaciones CRUD y funcionalidad específica:
- **GET** `/api/companies` - Listado de todas las empresas
- **POST** `/api/companies` - Creación de nuevas empresas
- **GET** `/api/companies/{id}` - Consulta por ID
- **PUT** `/api/companies/{id}` - Actualización de empresas
- **DELETE** `/api/companies/{id}` - Eliminación de empresas
- **GET** `/api/companies/codigo/{codigo}` - Consulta especial por código

El endpoint especial devuelve exactamente los campos solicitados: `codigo_company`, `name_company`, `app_name` y `version`.

## Implementación de Requisitos Senior

### 1. Eliminación de Datos Duplicados
Servicio (`DuplicateRemovalService`) que:
- Identifica registros duplicados basándose en criterios de negocio
- Mantiene la integridad referencial durante la limpieza
- Utiliza algoritmos eficientes para el procesamiento de grandes volúmenes
- Genera reportes de limpieza para auditoría

### 2. Calculadora con Precisión Numérica
Implementación completa de operaciones matemáticas usando `BigDecimal`:
- Operaciones básicas: suma, resta, multiplicación, división
- Operaciones avanzadas: raíz cuadrada, módulo, potencia
- Validaciones robustas: operandos nulos, división por cero, números negativos
- Manejo de errores con códigos HTTP apropiados
- Precisión decimal configurable

### 3. Generador de Palabras Inteligente
Sistema que genera palabras válidas desde un array de 100 caracteres:
- Múltiples estrategias de generación: palabras cortas, patrones vocálicos
- Verificación contra diccionario español para validez
- Análisis estadístico de palabras generadas
- Explicación detallada del algoritmo implementado

## Configuración y Despliegue

### Requisitos del Sistema
- Java 17 o superior
- Gradle 7.0 o superior
- Mínimo 512MB RAM disponible

### Instalación y Ejecución
1. Clonar el repositorio
2. Navegar al directorio del proyecto
3. Ejecutar: `./gradlew bootRun`
4. La API estará disponible en: `http://localhost:8080/api`
5. Consola H2 disponible en: `http://localhost:8080/h2-console`

### Configuración de Base de Datos
- **URL**: `jdbc:h2:mem:testdb`
- **Usuario**: `sa`
- **Contraseña**: `password`
- **DDL**: `create-drop` (recrea esquema en cada inicio)

## Características Técnicas Destacadas

### Calidad del Código
- Arquitectura limpia y mantenible
- Separación clara de responsabilidades
- Implementación de patrones de diseño apropiados
- Código documentado y legible

### Seguridad y Validación
- Validaciones a nivel de servicio y controlador
- Manejo apropiado de errores y excepciones
- Códigos de respuesta HTTP estándar
- Logging detallado para debugging

### Rendimiento
- Uso de transacciones para operaciones complejas
- Consultas JPA optimizadas
- Manejo eficiente de memoria con H2
- Configuración de logging apropiada

## Documentación Técnica

El proyecto incluye documentación completa en la carpeta `docs/`:
- **API_DOCUMENTATION.md**: Especificación completa de endpoints
- **DIAGRAMA_ER.md**: Diagrama entidad-relación detallado
- **SCRIPTS_SQL.md**: Scripts DDL para todas las tablas

## Casos de Uso y Ejemplos

### Creación de Empresa
```bash
curl -X POST http://localhost:8080/api/companies \
  -H "Content-Type: application/json" \
  -d '{
    "codigoCompany": "TECH001",
    "nameCompany": "Tech Solutions",
    "descriptionCompany": "Empresa de tecnología"
  }'
```

### Consulta de Información de Empresa
```bash
curl http://localhost:8080/api/companies/codigo/TECH001
```

### Operaciones de Calculadora
```bash
curl -X POST "http://localhost:8080/api/senior-test/calculator/add?a=15.5&b=7.3"
```

### Generación de Palabras
```bash
curl http://localhost:8080/api/senior-test/word-generator/words
```

## Estructura de Base de Datos

### Tablas Principales
1. **COMPANY**: Información de empresas con códigos únicos
2. **APPLICATION**: Detalles de aplicaciones con códigos únicos
3. **VERSION**: Versiones de aplicaciones (una por aplicación)
4. **VERSION_COMPANY**: Relación empresa-versión (una aplicación por empresa)

### Tabla de Procesamiento
- **TMP_LLENAR_CAMPOS**: Almacena datos temporales para procesamiento

## Consideraciones de Diseño

### Principios Aplicados
- **SOLID**: Separación de responsabilidades y dependencias
- **DRY**: Evitación de código duplicado
- **KISS**: Simplicidad en la implementación
- **Fail Fast**: Validación temprana de errores

### Manejo de Errores
- Códigos de respuesta HTTP apropiados
- Mensajes de error descriptivos
- Logging estructurado para debugging
- Manejo de excepciones no controladas

## Conclusión

Esta implementación demuestra competencia técnica en:
- Desarrollo con Spring Boot y JPA
- Diseño de arquitectura de software
- Implementación de APIs REST
- Manejo de bases de datos relacionales
- Resolución de problemas complejos
- Documentación técnica profesional

El proyecto está listo para revisión técnica y cumple con todos los requisitos especificados en la prueba, tanto para nivel Junior como Senior.

