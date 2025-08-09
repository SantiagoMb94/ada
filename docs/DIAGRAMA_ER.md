# DIAGRAMA ENTIDAD-RELACIÓN (ER)

## Descripción de las Tablas y Relaciones

### 1. Tabla COMPANY
- **Primary Key**: `id_company` (NUMBER, AUTO_INCREMENT)
- **Unique Key**: `codigo_company` (VARCHAR2, NOT NULL)
- **Campos**: 
  - `name_company` (VARCHAR2, NOT NULL)
  - `description_company` (VARCHAR2)

### 2. Tabla APPLICATION
- **Primary Key**: `app_id` (NUMBER, AUTO_INCREMENT)
- **Unique Key**: `app_code` (VARCHAR2, NOT NULL)
- **Campos**:
  - `app_name` (VARCHAR2, NOT NULL)
  - `app_description` (VARCHAR2)

### 3. Tabla VERSION
- **Primary Key**: `version_id` (NUMBER, AUTO_INCREMENT)
- **Foreign Key**: `app_id` → `APPLICATION.app_id` (NOT NULL)
- **Campos**:
  - `version` (VARCHAR2, NOT NULL)
  - `version_description` (VARCHAR2)

### 4. Tabla VERSION_COMPANY
- **Primary Key**: `version_company_id` (NUMBER, AUTO_INCREMENT)
- **Foreign Key**: `company_id` → `COMPANY.id_company` (NOT NULL)
- **Foreign Key**: `version_id` → `VERSION.version_id` (NOT NULL)
- **Campos**:
  - `version_company_description` (VARCHAR2)

## Reglas de Negocio Implementadas

1. **COMPANY**: 
   - ID único y no repetible
   - Código único para cada empresa

2. **APPLICATION**: 
   - ID único y no repetible
   - Código único para cada aplicación

3. **VERSION**: 
   - ID único y no repetible
   - Solo una versión por aplicación (relación 1:1 con APPLICATION)

4. **VERSION_COMPANY**: 
   - ID único y no repetible
   - Solo una aplicación por compañía (relación 1:1 entre COMPANY y VERSION)

## Relaciones

- **COMPANY** ↔ **VERSION_COMPANY**: 1:N (Una compañía puede tener múltiples versiones de aplicaciones)
- **APPLICATION** ↔ **VERSION**: 1:N (Una aplicación puede tener múltiples versiones)
- **VERSION** ↔ **VERSION_COMPANY**: 1:N (Una versión puede estar asociada a múltiples compañías)

## Restricciones de Integridad

- Todas las claves foráneas tienen restricción NOT NULL
- Las claves únicas garantizan la no duplicación de códigos
- Las relaciones están configuradas con CASCADE para mantener integridad referencial
