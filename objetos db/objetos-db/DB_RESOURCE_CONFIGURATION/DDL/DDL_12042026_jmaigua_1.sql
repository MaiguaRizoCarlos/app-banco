/**
 *
 * DDL para creación de tablas - Microservicio Clientes
 *
 * @author jmaigua
 * @version 1.0 12-04-2026
 */

-- DDL para crear el esquema DB_MS_CLIENTES
CREATE SCHEMA IF NOT EXISTS DB_MS_CLIENTES;

-- Establecer esquema
SET schema 'DB_MS_CLIENTES';

-- Tabla INFO_USUARIO
CREATE TABLE DB_MS_CLIENTES.INFO_USUARIO (
    id_usuario                          INT4 NOT NULL,
    nombre                              VARCHAR(100) NOT NULL,
    apellido                            VARCHAR(100) NOT NULL,
    genero                              VARCHAR(20) NOT NULL,
    edad                                INT4 NOT NULL,
    cedula                              VARCHAR(10) UNIQUE NOT NULL,
    direccion                           VARCHAR(300) NOT NULL,
    telefono                            VARCHAR(20) NOT NULL,
    estado                              VARCHAR(10) NOT NULL,
    fecha_creacion                      TIMESTAMP NOT NULL,
    usuario_creacion                    VARCHAR(50) NOT NULL,
    fecha_modificacion                  TIMESTAMP,
    usuario_modificacion                VARCHAR(50),
    PRIMARY KEY (id_usuario)
);

-- Secuencia para INFO_USUARIO
CREATE SEQUENCE DB_MS_CLIENTES.seq_usuario START 1 OWNED BY DB_MS_CLIENTES.INFO_USUARIO.id_usuario;

-- Tabla INFO_CLIENTE
CREATE TABLE DB_MS_CLIENTES.INFO_CLIENTE (
    id_cliente                          INT4 NOT NULL,
    usuario_id                          INT4 NOT NULL,
    contrasena                          VARCHAR(200) NOT NULL,
    estado                              VARCHAR(10) NOT NULL,
    fecha_creacion                      TIMESTAMP NOT NULL,
    usuario_creacion                    VARCHAR(50) NOT NULL,
    fecha_modificacion                  TIMESTAMP,
    usuario_modificacion                VARCHAR(50),
    PRIMARY KEY (id_cliente),
    CONSTRAINT fk_cliente_usuario FOREIGN KEY (usuario_id) REFERENCES DB_MS_CLIENTES.INFO_USUARIO(id_usuario)
);

-- Secuencia para INFO_CLIENTE
CREATE SEQUENCE DB_MS_CLIENTES.seq_cliente START 1 OWNED BY DB_MS_CLIENTES.INFO_CLIENTE.id_cliente;

-- Índice único para usuario_id (relación 1:1)
CREATE UNIQUE INDEX idx_cliente_usuario ON DB_MS_CLIENTES.INFO_CLIENTE(usuario_id);

-- COMENTARIOS DE LOS CAMPOS DE LAS TABLAS

-- Tabla: INFO_USUARIO
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.id_usuario IS 'Identificación numérica del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.nombre IS 'Nombre del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.apellido IS 'Apellido del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.genero IS 'Género del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.edad IS 'Edad del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.cedula IS 'Cédula del usuario (10 caracteres)';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.direccion IS 'Dirección domiciliaria del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.telefono IS 'Número de teléfono del usuario';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.estado IS 'Estado del registro (True/False)';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.fecha_creacion IS 'Fecha de creación del registro';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.usuario_creacion IS 'Usuario que creó el registro';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.fecha_modificacion IS 'Fecha de última modificación del registro';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_USUARIO.usuario_modificacion IS 'Usuario que realizó la última modificación';

-- Tabla: INFO_CLIENTE
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.id_cliente IS 'Identificación numérica del cliente';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.usuario_id IS 'FK de la identificación numérica del usuario asociado';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.contrasena IS 'Contraseña del cliente';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.estado IS 'Estado del registro (True/False)';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.fecha_creacion IS 'Fecha de creación del registro';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.usuario_creacion IS 'Usuario que creó el registro';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.fecha_modificacion IS 'Fecha de última modificación del registro';
COMMENT ON COLUMN DB_MS_CLIENTES.INFO_CLIENTE.usuario_modificacion IS 'Usuario que realizó la última modificación';