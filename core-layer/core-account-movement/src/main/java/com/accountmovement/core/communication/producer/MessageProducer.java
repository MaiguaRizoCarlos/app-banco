package com.accountmovement.core.communication.producer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.accountmovement.core.config.AccountMovementAppConfig;
import com.personclientaccountmovement.exception.GenericException;
import com.personclientaccountmovement.integration.communication.IGenericMessageProducer;
import com.personclientaccountmovement.integration.config.CommonConfig;
import com.personclientaccountmovement.integration.dto.request.InternalRequestDTO;
import com.personclientaccountmovement.integration.dto.response.GenericResponseDTO;
import com.personclientaccountmovement.integration.interfaces.IGenericProducer;
import com.personclientaccountmovement.integration.model.GenericProducerModel;
import com.personclientaccountmovement.integration.util.CommonUtil;

/**
* Productor de mensajes salientes (contexto local del módulo).
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Component("MessageProducer")
@SuppressWarnings("unchecked")
public class MessageProducer implements IGenericProducer {

    private static final Logger log = LogManager.getLogger(MessageProducer.class);

    @SuppressWarnings("rawtypes")
    private IGenericMessageProducer<InternalRequestDTO, GenericResponseDTO> producer;
    @Autowired
    private BeanFactory factory;
    @Autowired
    private AccountMovementAppConfig config;   

    

    /**
    * Procesa el modelo de productor y devuelve la respuesta.
    * 
    * @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
    * @version 1.0 - Version Inicial
    * @since 15/04/2026
    */
    @Override
    public <P, R> R process(GenericProducerModel<P> request) throws GenericException {
        producer = factory.getBean(CommonConfig.DELIVERY_CHANNEL.get(request.getType()), IGenericMessageProducer.class);
        if (producer == null)  {
            throw new GenericException(this.getClass(), Thread.currentThread().getStackTrace()[1].getMethodName(),
                    null, null, "Not found producer component for the request type");
        }

        try {
            return (R) producer.sendMessage(InternalRequestDTO.<P>builder()
                    .transactionId(request.getTransactionId())
                    .payload(request.getPayload())
                    .origin(request.getOrigin())
                    .requestType(request.getType())
                    .topicName(config.getKafkaTopicMap().get(request.getService()))
                    .blockingStub(CommonUtil.getBlockingStub(
                            config.getGrpcServerMap().get(request.getService()),
                            config.getGrpcIdleTimeout(),
                            (request.getRequestTimeoutSeconds() > 0) ?  request.getRequestTimeoutSeconds()
                                    : config.getGrpcDeadlineTimeout(),
                            config.getInboundMessageSize(),
                            config.getOutboundMessageSize()
                    ))
                    .option(request.getOption())
                    .build());
        } catch (GenericException e) {
            log.error("[core-account-movement MessageProducer] Fallo option={} service={} type={} transactionId={}",
                    request.getOption(), request.getService(), request.getType(), request.getTransactionId(), e);
            throw e;
        }
    }

}
