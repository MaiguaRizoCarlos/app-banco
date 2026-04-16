/**
 *
 * DML para inserción de datos en tablas catálogo - Microservicio Cuentas
 *
 * @author jmaigua
 * @version 1.0 12-04-2026
 */

-- Inserts para ADMI_TIPO_CUENTA
INSERT INTO DB_MS_CUENTAS.ADMI_TIPO_CUENTA (id_tipo_cuenta, nombre_cuenta, descripcion, estado, fecha_creacion, usuario_creacion)
VALUES (nextval('DB_MS_CUENTAS.seq_tipo_cuenta'), 'Ahorros', 'Cuenta de ahorros', 'ACTIVE', CURRENT_TIMESTAMP, 'Juan Maigua');

INSERT INTO DB_MS_CUENTAS.ADMI_TIPO_CUENTA (id_tipo_cuenta, nombre_cuenta, descripcion, estado, fecha_creacion, usuario_creacion)
VALUES (nextval('DB_MS_CUENTAS.seq_tipo_cuenta'), 'Corriente', 'Cuenta corriente', 'ACTIVE', CURRENT_TIMESTAMP, 'Juan Maigua');

-- Inserts para ADMI_TIPO_MOVIMIENTO
INSERT INTO DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO (id_tipo_movimiento, nombre_movimiento, descripcion, estado, fecha_creacion, usuario_creacion)
VALUES (nextval('DB_MS_CUENTAS.seq_tipo_movimiento'), 'Deposito', 'Depósito de dinero en cuenta', 'ACTIVE', CURRENT_TIMESTAMP, 'Juan Maigua');

INSERT INTO DB_MS_CUENTAS.ADMI_TIPO_MOVIMIENTO (id_tipo_movimiento, nombre_movimiento, descripcion, estado, fecha_creacion, usuario_creacion)
VALUES (nextval('DB_MS_CUENTAS.seq_tipo_movimiento'), 'Retiro', 'Retiro de dinero de cuenta', 'ACTIVE', CURRENT_TIMESTAMP, 'Juan Maigua');