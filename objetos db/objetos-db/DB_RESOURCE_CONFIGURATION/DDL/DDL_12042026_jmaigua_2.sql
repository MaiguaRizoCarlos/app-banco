/**
 *
 * DDL para creación de tablas - Microservicio Cuentas
 *
 * @author jmaigua
 * @version 1.0 12-04-2026
 */

-- DDL para crear el esquema DB_MS_CUENTAS
CREATE SCHEMA IF NOT EXISTS DB_MS_CUENTAS;

-- Establecer esquema
SET schema 'DB_MS_CUENTAS';

-- Tabla ADMI_TIPO_CUENTA
CREATE TABLE DB_MS_CUENTAS.ADMI_TIPO_CUENTA (
    id_tipo_cuenta                      INT4 NOT NULL,
    nombre_cuenta                       VARCHAR(100) UNIQUE NOT NULL,
    descripcion                         VARCHAR(300),
    estado                              VARCHAR(10) NOT NULL,
    fecha_creacion                      TIMESTAMP NOT NULL,
    usuario_creacion                    VARCHAR(50) NOT NULL,
    fecha_modificacion                  TIMESTAMP,
    usuario_modificacion                VARCHAR(50),
    PRIMARY KEY (id_tipo_cuenta)
);

-- Secuencia para ADMI_TIPO_CUENTA
CREATE SEQUENCE DB_MS_CUENTAS.seq_tipo_cuenta START 1 OWNED BY DB_MS_CUENTAS.ADMI_TIPO_CUENTA.id_tipo_cuenta;

-- Tabla ADMI_TIPO_MOVIMIENTO
CREATE TABLE DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO (
    id_tipo_movimiento                  INT4 NOT NULL,
    nombre_movimiento                   VARCHAR(100) UNIQUE NOT NULL,
    descripcion                         VARCHAR(300),
    estado                              VARCHAR(10) NOT NULL,
    fecha_creacion                      TIMESTAMP NOT NULL,
    usuario_creacion                    VARCHAR(50) NOT NULL,
    fecha_modificacion                  TIMESTAMP,
    usuario_modificacion                VARCHAR(50),
    PRIMARY KEY (id_tipo_movimiento)
);

-- Secuencia para ADMI_TIPO_MOVIMIENTO
CREATE SEQUENCE DB_MS_CUENTAS.seq_tipo_movimiento START 1 OWNED BY DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.id_tipo_movimiento;

-- Tabla INFO_CUENTA
CREATE TABLE DB_MS_CUENTAS.INFO_CUENTA (
    id_cuenta                           INT4 NOT NULL,
    numero_cuenta                       VARCHAR(20) UNIQUE NOT NULL,
    tipo_cuenta_id                      INT4 NOT NULL,
    cliente_id                          INT4 NOT NULL,
    saldo_inicial                       NUMERIC(15,2) NOT NULL DEFAULT 0,
    saldo_actual                        NUMERIC(15,2) NOT NULL DEFAULT 0,
    estado                              VARCHAR(10) NOT NULL,
    fecha_creacion                      TIMESTAMP NOT NULL,
    usuario_creacion                    VARCHAR(50) NOT NULL,
    fecha_modificacion                  TIMESTAMP,
    usuario_modificacion                VARCHAR(50),
    PRIMARY KEY (id_cuenta),
    CONSTRAINT fk_cuenta_tipo_cuenta FOREIGN KEY (tipo_cuenta_id) REFERENCES DB_MS_CUENTAS.ADMI_TIPO_CUENTA(id_tipo_cuenta)
);

-- Secuencia para INFO_CUENTA
CREATE SEQUENCE DB_MS_CUENTAS.seq_cuenta START 1 OWNED BY DB_MS_CUENTAS.INFO_CUENTA.id_cuenta;

-- Índice para búsqueda por cliente
CREATE INDEX idx_cuenta_cliente ON DB_MS_CUENTAS.INFO_CUENTA(cliente_id);

-- Tabla INFO_MOVIMIENTO
CREATE TABLE DB_MS_CUENTAS.INFO_MOVIMIENTO (
    id_movimiento                       INT4 NOT NULL,
    tipo_movimiento_id                  INT4 NOT NULL,
    cuenta_id                           INT4 NOT NULL,
    valor                               NUMERIC(15,2) NOT NULL,
    saldo                               NUMERIC(15,2) NOT NULL,
    fecha_creacion                      TIMESTAMP NOT NULL,
    usuario_creacion                    VARCHAR(50) NOT NULL,
    PRIMARY KEY (id_movimiento),
    CONSTRAINT fk_movimiento_tipo FOREIGN KEY (tipo_movimiento_id) REFERENCES DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO(id_tipo_movimiento),
    CONSTRAINT fk_movimiento_cuenta FOREIGN KEY (cuenta_id) REFERENCES DB_MS_CUENTAS.INFO_CUENTA(id_cuenta)
);

-- Secuencia para INFO_MOVIMIENTO
CREATE SEQUENCE DB_MS_CUENTAS.seq_movimiento START 1 OWNED BY DB_MS_CUENTAS.INFO_MOVIMIENTO.id_movimiento;

-- Índice para búsqueda por cuenta
CREATE INDEX idx_movimiento_cuenta ON DB_MS_CUENTAS.INFO_MOVIMIENTO(cuenta_id);

-- Índice para búsqueda por fecha
CREATE INDEX idx_movimiento_fecha ON DB_MS_CUENTAS.INFO_MOVIMIENTO(fecha_creacion);

-- COMENTARIOS DE LOS CAMPOS DE LAS TABLAS

-- Tabla: ADMI_TIPO_CUENTA
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.id_tipo_cuenta IS 'Identificación numérica del tipo de cuenta';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.nombre_cuenta IS 'Nombre del tipo de cuenta (Ahorros, Corriente)';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.descripcion IS 'Descripción del tipo de cuenta';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.estado IS 'Estado del registro (True/False)';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.fecha_creacion IS 'Fecha de creación del registro';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.usuario_creacion IS 'Usuario que creó el registro';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.fecha_modificacion IS 'Fecha de última modificación del registro';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_CUENTA.usuario_modificacion IS 'Usuario que realizó la última modificación';

-- Tabla: ADMI_TIPO_MOVIMIENTO
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.id_tipo_movimiento IS 'Identificación numérica del tipo de movimiento';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.nombre_movimiento IS 'Nombre del tipo de movimiento (Depósito, Retiro)';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.descripcion IS 'Descripción del tipo de movimiento';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.estado IS 'Estado del registro (True/False)';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.fecha_creacion IS 'Fecha de creación del registro';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.usuario_creacion IS 'Usuario que creó el registro';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.fecha_modificacion IS 'Fecha de última modificación del registro';
COMMENT ON COLUMN DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO.usuario_modificacion IS 'Usuario que realizó la última modificación';

-- Tabla: INFO_CUENTA
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.id_cuenta IS 'Identificación numérica de la cuenta';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.numero_cuenta IS 'Número de cuenta visible para el cliente';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.tipo_cuenta_id IS 'FK de la identificación numérica del tipo de cuenta';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.cliente_id IS 'Identificación del cliente propietario (referencia lógica al ms-clientes)';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.saldo_inicial IS 'Saldo inicial al momento de crear la cuenta';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.saldo_actual IS 'Saldo disponible actual de la cuenta';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.estado IS 'Estado del registro (True/False)';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.fecha_creacion IS 'Fecha de creación del registro';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.usuario_creacion IS 'Usuario que creó el registro';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.fecha_modificacion IS 'Fecha de última modificación del registro';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_CUENTA.usuario_modificacion IS 'Usuario que realizó la última modificación';

-- Tabla: INFO_MOVIMIENTO
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.id_movimiento IS 'Identificación numérica del movimiento';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.tipo_movimiento_id IS 'FK de la identificación numérica del tipo de movimiento';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.cuenta_id IS 'FK de la identificación numérica de la cuenta asociada';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.valor IS 'Valor del movimiento (positivo para depósito, negativo para retiro)';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.saldo IS 'Saldo resultante después del movimiento';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.fecha_creacion IS 'Fecha de creación del movimiento';
COMMENT ON COLUMN DB_MS_CUENTAS.INFO_MOVIMIENTO.usuario_creacion IS 'Usuario que creó el registro';