/**
 *
 * Rollback DDL - Eliminación de tablas, secuencias, índices y esquemas
 *
 * @author jmaigua
 * @version 1.0 12-04-2026
 */

-- Rollback DDL - Microservicio Cuentas (DB_MS_CUENTAS)

-- Eliminar índices
DROP INDEX IF EXISTS DB_MS_CUENTAS.idx_movimiento_fecha;
DROP INDEX IF EXISTS DB_MS_CUENTAS.idx_movimiento_cuenta;
DROP INDEX IF EXISTS DB_MS_CUENTAS.idx_cuenta_cliente;

-- Eliminar secuencias
DROP SEQUENCE IF EXISTS DB_MS_CUENTAS.seq_movimiento;
DROP SEQUENCE IF EXISTS DB_MS_CUENTAS.seq_cuenta;
DROP SEQUENCE IF EXISTS DB_MS_CUENTAS.seq_tipo_movimiento;
DROP SEQUENCE IF EXISTS DB_MS_CUENTAS.seq_tipo_cuenta;

-- Eliminar tablas (orden inverso por dependencias)
DROP TABLE IF EXISTS DB_MS_CUENTAS.INFO_MOVIMIENTO;
DROP TABLE IF EXISTS DB_MS_CUENTAS.INFO_CUENTA;
DROP TABLE IF EXISTS DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO;
DROP TABLE IF EXISTS DB_MS_CUENTAS.ADMI_TIPO_CUENTA;

-- Eliminar esquema
DROP SCHEMA IF EXISTS DB_MS_CUENTAS;

-- Rollback DDL - Microservicio Clientes (DB_MS_CLIENTES)

-- Eliminar índices
DROP INDEX IF EXISTS DB_MS_CLIENTES.idx_cliente_usuario;

-- Eliminar secuencias
DROP SEQUENCE IF EXISTS DB_MS_CLIENTES.seq_cliente;
DROP SEQUENCE IF EXISTS DB_MS_CLIENTES.seq_usuario;

-- Eliminar tablas (orden inverso por dependencias)
DROP TABLE IF EXISTS DB_MS_CLIENTES.INFO_CLIENTE;
DROP TABLE IF EXISTS DB_MS_CLIENTES.INFO_USUARIO;

-- Eliminar esquema
DROP SCHEMA IF EXISTS DB_MS_CLIENTES;