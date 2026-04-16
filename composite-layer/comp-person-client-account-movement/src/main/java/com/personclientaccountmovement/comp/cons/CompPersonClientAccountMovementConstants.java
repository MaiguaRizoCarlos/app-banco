package com.personclientaccountmovement.comp.cons;

/**
* Constantes de la capa compuesta.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
public class CompPersonClientAccountMovementConstants {
	
	private CompPersonClientAccountMovementConstants() {}
	
	//Definicion del Service bean name del producer
	public static final String MESSAGE_PRODUCER = "MessageProducer";
	
	//Service bean name de handlers
	public static final String PERSON_CLIENT_HANDLER    = "PersonClientHandler";
	public static final String ACCOUNT_MOVEMENT_HANDLER = "AccountMovementHandler";

	//Producer Message channel MAP ( gRPC / Kafka / ... )
	public static final String PERSON_CLIENTE_MAP   = "person-client";
	public static final String ACCOUNT_MOVEMENT_MAP = "account-movement";

	/** Mensaje cuando un retiro supera el saldo (mapeado a HTTP 400 en la capa REST). */
	public static final String MSG_SALDO_NO_DISPONIBLE = "Saldo no disponible";

}

