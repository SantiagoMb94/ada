# SCRIPTS SQL - CREACIÓN DE TABLAS

## Script para crear la tabla VERSION_COMPANY

```sql
-- Creación de la tabla VERSION_COMPANY
CREATE TABLE VERSION_COMPANY (
    version_company_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id NUMBER NOT NULL,
    version_id NUMBER NOT NULL,
    version_company_description VARCHAR2(500),
    
    -- Foreign Keys
    CONSTRAINT fk_version_company_company 
        FOREIGN KEY (company_id) REFERENCES COMPANY(id_company),
    CONSTRAINT fk_version_company_version 
        FOREIGN KEY (version_id) REFERENCES VERSION(version_id),
    
    -- Unique constraint para garantizar una aplicación por compañía
    CONSTRAINT uk_version_company_unique 
        UNIQUE (company_id, version_id)
);

-- Crear índices para mejorar el rendimiento
CREATE INDEX idx_version_company_company ON VERSION_COMPANY(company_id);
CREATE INDEX idx_version_company_version ON VERSION_COMPANY(version_id);

-- Comentarios de la tabla
COMMENT ON TABLE VERSION_COMPANY IS 'Tabla que relaciona versiones de aplicaciones con compañías';
COMMENT ON COLUMN VERSION_COMPANY.version_company_id IS 'Identificador único de la relación versión-compañía';
COMMENT ON COLUMN VERSION_COMPANY.company_id IS 'Referencia a la compañía';
COMMENT ON COLUMN VERSION_COMPANY.version_id IS 'Referencia a la versión de la aplicación';
COMMENT ON COLUMN VERSION_COMPANY.version_company_description IS 'Descripción adicional de la relación';
```

## Scripts para crear todas las tablas del sistema

```sql
-- 1. Crear tabla COMPANY
CREATE TABLE COMPANY (
    id_company NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    codigo_company VARCHAR2(50) NOT NULL UNIQUE,
    name_company VARCHAR2(100) NOT NULL,
    description_company VARCHAR2(500)
);

-- 2. Crear tabla APPLICATION
CREATE TABLE APPLICATION (
    app_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    app_code VARCHAR2(50) NOT NULL UNIQUE,
    app_name VARCHAR2(100) NOT NULL,
    app_description VARCHAR2(500)
);

-- 3. Crear tabla VERSION
CREATE TABLE VERSION (
    version_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    app_id NUMBER NOT NULL,
    version VARCHAR2(50) NOT NULL,
    version_description VARCHAR2(500),
    
    CONSTRAINT fk_version_application 
        FOREIGN KEY (app_id) REFERENCES APPLICATION(app_id)
);

-- 4. Crear tabla VERSION_COMPANY (ya mostrada arriba)
CREATE TABLE VERSION_COMPANY (
    version_company_id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    company_id NUMBER NOT NULL,
    version_id NUMBER NOT NULL,
    version_company_description VARCHAR2(500),
    
    CONSTRAINT fk_version_company_company 
        FOREIGN KEY (company_id) REFERENCES COMPANY(id_company),
    CONSTRAINT fk_version_company_version 
        FOREIGN KEY (version_id) REFERENCES VERSION(version_id),
    
    CONSTRAINT uk_version_company_unique 
        UNIQUE (company_id, version_id)
);

-- 5. Crear tabla temporal TMP_LLENAR_CAMPOS
CREATE TABLE TMP_LLENAR_CAMPOS (
    id NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_company NUMBER,
    codigo_company VARCHAR2(50),
    name_company VARCHAR2(100),
    description_company VARCHAR2(500),
    version_id NUMBER,
    app_id NUMBER,
    version VARCHAR2(50),
    version_description VARCHAR2(500),
    version_company_id NUMBER,
    company_id NUMBER,
    version_company_description VARCHAR2(500),
    app_code VARCHAR2(50),
    app_name VARCHAR2(100),
    app_description VARCHAR2(500)
);

-- Crear índices para mejorar el rendimiento
CREATE INDEX idx_company_codigo ON COMPANY(codigo_company);
CREATE INDEX idx_application_code ON APPLICATION(app_code);
CREATE INDEX idx_version_app ON VERSION(app_id);
CREATE INDEX idx_version_company_company ON VERSION_COMPANY(company_id);
CREATE INDEX idx_version_company_version ON VERSION_COMPANY(version_id);
```

## Comentarios sobre las Restricciones

### Primary Keys
- Todas las tablas tienen claves primarias auto-incrementales
- Garantizan identificación única de cada registro

### Foreign Keys
- `VERSION.app_id` → `APPLICATION.app_id`: Garantiza que cada versión pertenezca a una aplicación válida
- `VERSION_COMPANY.company_id` → `COMPANY.id_company`: Garantiza que cada relación versión-compañía tenga una compañía válida
- `VERSION_COMPANY.version_id` → `VERSION.version_id`: Garantiza que cada relación versión-compañía tenga una versión válida

### Unique Keys
- `COMPANY.codigo_company`: Garantiza códigos únicos para cada empresa
- `APPLICATION.app_code`: Garantiza códigos únicos para cada aplicación
- `VERSION_COMPANY(company_id, version_id)`: Garantiza que no haya duplicados en la relación versión-compañía

### NOT NULL Constraints
- Campos obligatorios marcados como NOT NULL
- Garantizan integridad de datos críticos
