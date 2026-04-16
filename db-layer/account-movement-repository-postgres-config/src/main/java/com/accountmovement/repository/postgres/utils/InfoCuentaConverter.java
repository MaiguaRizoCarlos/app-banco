package com.accountmovement.repository.postgres.utils;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.stereotype.Service;

import com.personclientaccountmovement.dto.InfoCuentaReqDTO;
import com.personclientaccountmovement.dto.InfoCuentaResDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.accountmovement.repository.postgres.entity.InfoCuenta;

/**
* Conversión entre InfoCuenta y DTOs.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class InfoCuentaConverter {

        public InfoCuenta mappingInfoCuentaReqDTOtoInfoCuentaEntity(
                        InfoCuentaReqDTO requestDTO) {
                InfoCuenta infoCuenta = new InfoCuenta();
                infoCuenta.setIdCuenta((requestDTO.getIdCuenta() != null
                                && requestDTO.getIdCuenta() != 0) ? requestDTO.getIdCuenta(): null);

                infoCuenta.setUsuarioId((requestDTO.getUsuarioId() != null
                                && requestDTO.getUsuarioId() != 0)
                                                ? requestDTO.getUsuarioId()
                                                : null);

                infoCuenta.setTipoCuentaId((requestDTO.getTipoCuentaId() != null
                                && requestDTO.getTipoCuentaId() != 0)
                                                ? requestDTO.getTipoCuentaId()
                                                : null);

                infoCuenta.setNumeroCuenta((requestDTO.getNumeroCuenta() == null || requestDTO.getNumeroCuenta().isEmpty()
                                || requestDTO.getNumeroCuenta().trim().isEmpty()) ? null : requestDTO.getNumeroCuenta());

                
                infoCuenta.setSaldoActual(
                                (requestDTO.getSaldoInicial() != null 
                                        && requestDTO.getSaldoInicial().compareTo(BigDecimal.ZERO) != 0)
                                        ? requestDTO.getSaldoInicial()
                                        : BigDecimal.ZERO
                                );
                
                infoCuenta.setSaldoInicial(
                                (requestDTO.getSaldoInicial() != null 
                                        && requestDTO.getSaldoInicial().compareTo(BigDecimal.ZERO) != 0)
                                        ? requestDTO.getSaldoInicial()
                                        : BigDecimal.ZERO
                                );

                infoCuenta.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
                                || requestDTO.getEstado().trim().isEmpty()) ?  EnumStatus.ACTIVE.toString(): 
                                requestDTO.getEstado());

                infoCuenta.setUsuarioCreacion(
                                (requestDTO.getUsuarioCreacion() == null || requestDTO.getUsuarioCreacion().isEmpty()
                                                || requestDTO.getUsuarioCreacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioCreacion());
                                                                
                infoCuenta.setFechaCreacion(requestDTO.getFechaCreacion());

                infoCuenta.setUsuarioModificacion(
                                (requestDTO.getUsuarioModificacion() == null || requestDTO.getUsuarioModificacion().isEmpty()
                                                || requestDTO.getUsuarioModificacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioModificacion());

                infoCuenta.setFechaModificacion(requestDTO.getFechaModificacion());

                return infoCuenta;
        }


        public InfoCuenta mappingInfoCuentaReqDTOtoInfoCuentaEntityList(
                        InfoCuentaReqDTO requestDTO) {
                InfoCuenta infoCuenta = new InfoCuenta();
                infoCuenta.setIdCuenta((requestDTO.getIdCuenta() != null
                                && requestDTO.getIdCuenta() != 0) ? requestDTO.getIdCuenta(): null);

                infoCuenta.setUsuarioId((requestDTO.getUsuarioId() != null
                                && requestDTO.getUsuarioId() != 0)
                                                ? requestDTO.getUsuarioId()
                                                : null);

                infoCuenta.setTipoCuentaId((requestDTO.getTipoCuentaId() != null
                                && requestDTO.getTipoCuentaId() != 0)
                                                ? requestDTO.getTipoCuentaId()
                                                : null);

                infoCuenta.setNumeroCuenta((requestDTO.getNumeroCuenta() == null || requestDTO.getNumeroCuenta().isEmpty()
                                || requestDTO.getNumeroCuenta().trim().isEmpty()) ? null : requestDTO.getNumeroCuenta());


                infoCuenta.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
                                || requestDTO.getEstado().trim().isEmpty()) ?  EnumStatus.ACTIVE.toString(): 
                                requestDTO.getEstado());

                infoCuenta.setUsuarioCreacion(
                                (requestDTO.getUsuarioCreacion() == null || requestDTO.getUsuarioCreacion().isEmpty()
                                                || requestDTO.getUsuarioCreacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioCreacion());
                                                                
                infoCuenta.setFechaCreacion(requestDTO.getFechaCreacion());

                infoCuenta.setUsuarioModificacion(
                                (requestDTO.getUsuarioModificacion() == null || requestDTO.getUsuarioModificacion().isEmpty()
                                                || requestDTO.getUsuarioModificacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioModificacion());

                infoCuenta.setFechaModificacion(requestDTO.getFechaModificacion());

                return infoCuenta;
        }

        public InfoCuentaReqDTO mappingInfoCuentaEntitytoInfoCuentaReqDTO(
                        InfoCuenta response) {
                InfoCuentaReqDTO infoCuentaDTO = new InfoCuentaReqDTO();
                infoCuentaDTO
                                .setIdCuenta((response.getIdCuenta() != null
                                                && response.getIdCuenta() != 0) ? response.getIdCuenta()
                                                                : null);

                infoCuentaDTO.setNumeroCuenta(response.getNumeroCuenta());

                infoCuentaDTO
                                .setUsuarioId((response.getUsuarioId() != null
                                                && response.getUsuarioId() != 0) ? response.getUsuarioId()
                                                                : null);

                infoCuentaDTO
                                .setTipoCuentaId((response.getTipoCuentaId() != null
                                                && response.getTipoCuentaId() != 0) ? response.getTipoCuentaId()
                                                                : null);
                infoCuentaDTO.setSaldoActual(
                        (response.getSaldoActual() != null 
                                && response.getSaldoActual().compareTo(BigDecimal.ZERO) != 0)
                                ? response.getSaldoActual()
                                : BigDecimal.ZERO
                        );

                infoCuentaDTO.setSaldoInicial(
                        (response.getSaldoInicial() != null 
                                && response.getSaldoInicial().compareTo(BigDecimal.ZERO) != 0)
                                ? response.getSaldoInicial()
                                : BigDecimal.ZERO
                        );

                infoCuentaDTO.setEstado(response.getEstado());
                infoCuentaDTO.setUsuarioCreacion(response.getUsuarioCreacion());
                infoCuentaDTO.setFechaCreacion(response.getFechaCreacion());
                infoCuentaDTO.setUsuarioModificacion(response.getUsuarioModificacion());
                infoCuentaDTO.setFechaModificacion(response.getFechaModificacion());
                return infoCuentaDTO;
        }

        public InfoCuentaResDTO mappingInfoCuentaEntitytoInfoCuentaResDTO(
                        InfoCuenta response) {
                InfoCuentaResDTO infoCuentaDTO = new InfoCuentaResDTO();
                infoCuentaDTO
                                .setIdCuenta((response.getIdCuenta() != null
                                                && response.getIdCuenta() != 0) ? response.getIdCuenta()
                                                                : null);

                infoCuentaDTO.setNumeroCuenta(response.getNumeroCuenta());

                infoCuentaDTO
                                .setUsuarioId((response.getUsuarioId() != null
                                                && response.getUsuarioId() != 0) ? response.getUsuarioId()
                                                                : null);

                infoCuentaDTO
                                .setTipoCuentaId((response.getTipoCuentaId() != null
                                                && response.getTipoCuentaId() != 0) ? response.getTipoCuentaId()
                                                                : null);
                if (response.getAdmiTipoCuenta() != null) {
                        infoCuentaDTO.setTipoCuentaNombre(response.getAdmiTipoCuenta().getNombreCuenta());
                }
                infoCuentaDTO.setSaldoActual(
                        (response.getSaldoActual() != null 
                                && response.getSaldoActual().compareTo(BigDecimal.ZERO) != 0)
                                ? response.getSaldoActual()
                                : BigDecimal.ZERO
                        );

                infoCuentaDTO.setSaldoInicial(
                        (response.getSaldoInicial() != null 
                                && response.getSaldoInicial().compareTo(BigDecimal.ZERO) != 0)
                                ? response.getSaldoInicial()
                                : BigDecimal.ZERO
                        );

                infoCuentaDTO.setEstado(response.getEstado());
                infoCuentaDTO.setUsuarioCreacion(response.getUsuarioCreacion());
                infoCuentaDTO.setFechaCreacion(response.getFechaCreacion());
                infoCuentaDTO.setUsuarioModificacion(response.getUsuarioModificacion());
                infoCuentaDTO.setFechaModificacion(response.getFechaModificacion());
                return infoCuentaDTO;
        }

        public InfoCuenta mappingInfoCuentaReqDTOInfoCuentatoInfoCuentaEntity(InfoCuenta infoCuenta, InfoCuentaReqDTO requestDTO) {
                
                infoCuenta.setTipoCuentaId((requestDTO.getTipoCuentaId() != null
                                && requestDTO.getTipoCuentaId() != 0)
                                                ? requestDTO.getTipoCuentaId()
                                                : null);
                infoCuenta.setNumeroCuenta((requestDTO.getNumeroCuenta() == null || requestDTO.getNumeroCuenta().isEmpty()
                                || requestDTO.getNumeroCuenta().trim().isEmpty()) ? null : requestDTO.getNumeroCuenta());
                infoCuenta.setSaldoInicial((requestDTO.getSaldoInicial() != null 
                                && requestDTO.getSaldoInicial().compareTo(BigDecimal.ZERO) != 0)
                                ? requestDTO.getSaldoInicial()
                                : BigDecimal.ZERO);
                infoCuenta.setSaldoActual((requestDTO.getSaldoActual() != null 
                                && requestDTO.getSaldoActual().compareTo(BigDecimal.ZERO) != 0)
                                ? requestDTO.getSaldoActual()
                                : BigDecimal.ZERO);
                infoCuenta.setUsuarioModificacion((requestDTO.getUsuarioModificacion() == null || requestDTO.getUsuarioModificacion().isEmpty()
                                || requestDTO.getUsuarioModificacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioModificacion());
                infoCuenta.setFechaModificacion(new Date());
                return infoCuenta;
        }
        

}
