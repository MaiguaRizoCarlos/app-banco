package com.accountmovement.repository.postgres.utils;

/**
* Variables constantes del modulo Resource Configuration
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicials
* @since 15/04/2026
*/
public abstract class AccountMovementConstants {
	private AccountMovementConstants() {
	}

	public static final String SCHEMA_RESOURCE_CONFIGURATION = "DB_RESOURCE_CONFIGURATION";
	public static final String TIMEZONE_DATE = "America/Guayaquil";
	public static final Integer MAXIMO_DATA_LIST = 5000;

	//Constantes de los mensajes 

    public static final String MSG_MISSING_CREATION_USER = "El valor 'CreationUser' es obligatorio.";
    public static final String MSG_MISSING_CREATION_DATE = "La fecha de creación es obligatoria.";
    public static final String MSG_STATUS_REQUIRED = "El estado es obligatorio.";
    public static final String MSG_ID_REQUIRED_SAVE = "El ID debe ser nulo o 0 para continuar con la operación de guardar.";
    public static final String MSG_ID_REQUIRED = "El ID es obligatorio.";
    public static final String MSG_ID_REQUIRED_ENTITY = "El ID %s es obligatorio.";
    public static final String MSG_DESCRIPTION_REQUIRED = "La descripción es obligatoria.";
    public static final String MSG_DESCRIPTION_LENGTH = "El tamaño de la descripción debe ser menor a 300 caracteres.";
    public static final String MSG_US_LENGTH = "El tamaño del usuario debe ser menor a 100 caracteres.";
    public static final String MSG_PASS_LENGTH = "El tamaño de la contraseña debe ser menor a 100 caracteres.";
    public static final String MSG_COMMANDS_REGISTER = "Ya existen comandos registrados en la relación de los ID de la marca, modelo y sistema operativo.";
    public static final String MSG_COMMANDS_NO_REGISTER = "No existen comandos registrados en la relación de los ID de la marca, modelo y sistema operativo.";
    public static final String MSG_ID_NO_EXISTE = "El ID %d no existe.";
    public static final String MSG_ID_NO_EXISTE_STRING = "El ID %s no existe.";
    public static final String MSG_ERROR_COMMAND = "Error en el comando '%s'. ";
    public static final String MSG_ERROR_RELATION_SO_MODEL_BRAND = "No existe relación entre los ID de la marca, modelo y sistema operativo.";
    public static final String MSG_VOID_COMMAND = "No existen comandos para registrar.";
    public static final String MSG_COMMAND_REQUIRED = "El comando es obligatorio.";
    public static final String MSG_COMMAND_DUPLICATE = "Existen comandos duplicados.";
    public static final String MSG_STATUS_ACTIVE_DELETE = "El estado del comando debe ser activo (ACTIVE) o eliminado (DELETE).";
    public static final String MSG_STATUS_COMMAND = "No se puede actualizar, se requiere al menos un comando registrado.";
    public static final String MSG_TO_USER = " del usuario";
    public static final String MSG_TO_COMMAND = " del comando";
    public static final String MSG_TO_EXECUTION_TYPE = " del tipo de ejecución";
    public static final String MSG_TO_DOCUMENT = " del documento";
    public static final String MSG_TO_COMMUNICATION_PROTOCOL = " del protocolo de comunicación";
    public static final String MSG_PARAMETER_REQUIRED = "Se deben declarar variables para filtrar la lista de detalles de parámetros.";
    public static final String MSG_PARAMETER_REQUIRED_BRAND = "Hay demasiados datos. Por favor, aplique un filtro por marca para segmentarlos.";
    public static final String MSG_MISSING_DOCUMENT_NAME = "El nombre del documento es obligatorio.";
    public static final String MSG_NAME = "El nombre ";
    public static final String MSG_EXIST = "  ya existe.";
    public static final String MSG_MISSING_LOGIN = "El login del usuario es obligatorio.";
    public static final String MSG_MISSING_PATH = "La URL del archivo guardado en el NFS es obligatoria.";
    public static final String MSG_INVALID_EXTENSION = "El archivo debe tener la extensión .cert.";
    public static final String MSG_MISSING_START_DATE = "La fecha de inicio del certificado es obligatoria.";
    public static final String MSG_MISSING_END_DATE = "La fecha de fin del certificado es obligatoria.";
    public static final String MSG_INVALID_DATE_RANGE = "La fecha de inicio no puede ser posterior a la fecha de fin.";
    public static final String MSG_INVALID_END_DATE = "La fecha de fin del certificado indica que está expirado.";
    public static final String MSG_MISSING_MODIFICATION_USER = "El usuario de modificación es obligatorio.";
    public static final String MSG_MISSING_MODIFICATION_DATE = "La fecha de modificación es obligatoria.";
    public static final String MSG_MISSING_ID = "El ID del documento es obligatorio.";
    public static final String MSG_NON_EXISTENT_ID_DOCUMENT = "El ID %d del documento no existe.";
    public static final String MSG_INVALID_DATE_FORMAT = "Las fechas deben seguir el formato yyyy-MM-dd HH:mm:ss";
    public static final String MSG_INVALID_ID_TYPE = "El ID del documento debe ser un valor numérico válido.";
    public static final String MSG_DATOS_LISTA_MAXIMO_SUPERADO = "El número de datos que responde la lista supera los %d datos permitidos. Por favor, utilice el proceso de filtrado.";
    public static final String MSG_PAGE_REQUERIDO = "El valor 'page' es requerido.";
    public static final String MSG_PAGE_POSITIVO = "El valor 'page' debe ser positivo o comenzar desde 0.";
    public static final String MSG_SIZE_REQUERIDO = "El valor 'size' es requerido.";
    public static final String MSG_SIZE_POSITIVO = "El valor 'size' debe ser positivo o comenzar desde 0.";
    public static final String MSG_TABLA_REQUERIDO = "El valor 'tabla' es requerido.";
    public static final String MSG_ORDER_ASC_DESC = "El valor 'order' debe ser 'ASC' o 'DESC'.";
    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String MSG_NO_EXTENSION = "No existen extensiones configuradas para realizar validación.";
    public static final String CONST_PHYSICAL = "PHYSICAL";
    


}
