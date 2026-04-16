package com.personclientaccountmovement.comp.communication.support;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.personclientaccountmovement.comp.cons.CompPersonClientAccountMovementConstants;
import com.personclientaccountmovement.integration.interfaces.IGenericProducer;

/**
* Acceso tipado al productor del núcleo AccountMovement.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Component
public class AccountMovementProducerAccessor {

	@Autowired
	private BeanFactory beanFactory;

	public IGenericProducer getProducer() {
		return beanFactory.getBean(CompPersonClientAccountMovementConstants.ACCOUNT_MOVEMENT_HANDLER,
				IGenericProducer.class);
	}
}
