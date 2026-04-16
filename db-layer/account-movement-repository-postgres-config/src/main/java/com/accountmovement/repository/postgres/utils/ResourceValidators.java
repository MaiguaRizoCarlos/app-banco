package com.accountmovement.repository.postgres.utils;

import java.util.Calendar;
import java.util.Date;

import org.springframework.stereotype.Component;

import com.personclientaccountmovement.cons.PersonClientAccountMovementConfigConstants;
import com.personclientaccountmovement.dto.PageDTO;
import com.personclientaccountmovement.exception.GenericException;

/**
* Validaciones transversales de recursos y paginación.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Component
public class ResourceValidators {

	public void validarMaximoDataList(long count) throws GenericException {
		if (count > AccountMovementConstants.MAXIMO_DATA_LIST) {
			throw new GenericException(
					String.format(AccountMovementConstants.MSG_DATOS_LISTA_MAXIMO_SUPERADO,
							AccountMovementConstants.MAXIMO_DATA_LIST),
					PersonClientAccountMovementConfigConstants.ERROR_PARSE_VALUES);
		}
	}

	public void validarPagina(PageDTO<?> request) throws GenericException {
		if (request.getPage() == null) {
			throw new GenericException(AccountMovementConstants.MSG_PAGE_REQUERIDO,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if (request.getPage() < 0) {
			throw new GenericException(AccountMovementConstants.MSG_PAGE_POSITIVO,
					PersonClientAccountMovementConfigConstants.INFORMATIVE_VALUES);
		}
		if (request.getSize() == null) {
			throw new GenericException(AccountMovementConstants.MSG_SIZE_REQUERIDO,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if (request.getSize() < 0) {
			throw new GenericException(AccountMovementConstants.MSG_SIZE_POSITIVO,
					PersonClientAccountMovementConfigConstants.INFORMATIVE_VALUES);
		}
		if (request.getTabla() == null) {
			throw new GenericException(AccountMovementConstants.MSG_TABLA_REQUERIDO,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
		if (request.getOrder() != null && !(request.getOrder().equals("ASC") || request.getOrder().equals("DESC"))) {
			throw new GenericException(AccountMovementConstants.MSG_ORDER_ASC_DESC,
					PersonClientAccountMovementConfigConstants.MISSING_VALUES);
		}
	}

	public Date setTimeToStartOfDay(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);
		return calendar.getTime();
	}

	public Date setTimeToEndOfDay(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.HOUR_OF_DAY, 23);
		calendar.set(Calendar.MINUTE, 59);
		calendar.set(Calendar.SECOND, 59);
		calendar.set(Calendar.MILLISECOND, 999);
		return calendar.getTime();
	}
}
