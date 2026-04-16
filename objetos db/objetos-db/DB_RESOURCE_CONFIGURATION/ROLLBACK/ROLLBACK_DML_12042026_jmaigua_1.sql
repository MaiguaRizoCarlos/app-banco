/**
 *
 * Rollback DML - Eliminación de datos en tablas catálogo
 *
 * @author jmaigua
 * @version 1.0 12-04-2026
 */

-- Rollback DML - ADMI_TIPO_MOVIMIENTO
DELETE FROM DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO WHERE nombre_movimiento = 'Retiro';
DELETE FROM DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO WHERE nombre_movimiento = 'Deposito';

-- Reiniciar secuencia
ALTER SEQUENCE DB_MS_CUENTAS.seq_tipo_movimiento RESTART WITH 1;

-- Rollback DML - ADMI_TIPO_CUENTA
DELETE FROM DB_MS_CUENTAS.ADMI_TIPO_CUENTA WHERE nombre_cuenta = 'Corriente';
DELETE FROM DB_MS_CUENTAS.ADMI_TIPO_CUENTA WHERE nombre_cuenta = 'Ahorros';

-- Reiniciar secuencia
ALTER SEQUENCE DB_MS_CUENTAS.seq_tipo_cuenta RESTART WITH 1;