package com.accountmovement.repository.postgres.utils;

import org.springframework.stereotype.Service;

import com.personclientaccountmovement.dto.AdmiTipoCuentaReqDTO;
import com.personclientaccountmovement.dto.AdmiTipoCuentaResDTO;
import com.personclientaccountmovement.enums.EnumStatus;
import com.accountmovement.repository.postgres.entity.AdmiTipoCuenta;

/**
* Conversión entre AdmiTipoCuenta y DTOs.
* 
* @author Juan Maigua <mailto:maiguarizocarlos@gmail.com>
* @version 1.0 - Version Inicial
* @since 15/04/2026
*/
@Service
public class AdmiTipoCuentaConverter {

        public AdmiTipoCuenta mappingAdmiTipoCuentaReqDTOtoAdmiTipoCuentaEntity(
                        AdmiTipoCuentaReqDTO requestDTO) {
                AdmiTipoCuenta admiTipoCuenta = new AdmiTipoCuenta();
                admiTipoCuenta.setIdTipoCuenta((requestDTO.getIdTipoCuenta() != null
                                && requestDTO.getIdTipoCuenta() != 0)
                                                ? requestDTO.getIdTipoCuenta()
                                                : null);

                admiTipoCuenta.setNombreCuenta((requestDTO.getNombreCuenta() == null || requestDTO.getNombreCuenta().isEmpty()
                                || requestDTO.getNombreCuenta().trim().isEmpty()) ? null : requestDTO.getNombreCuenta());

                admiTipoCuenta.setDescripcion((requestDTO.getDescripcion() == null || requestDTO.getDescripcion().isEmpty()
                                || requestDTO.getDescripcion().trim().isEmpty()) ? null : requestDTO.getDescripcion());

                admiTipoCuenta.setEstado((requestDTO.getEstado() == null || requestDTO.getEstado().isEmpty()
                                || requestDTO.getEstado().trim().isEmpty()) ?  EnumStatus.ACTIVE.toString(): 
                                requestDTO.getEstado());

                admiTipoCuenta.setUsuarioCreacion(
                                (requestDTO.getUsuarioCreacion() == null || requestDTO.getUsuarioCreacion().isEmpty()
                                                || requestDTO.getUsuarioCreacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioCreacion());
                                                                
                admiTipoCuenta.setFechaCreacion(requestDTO.getFechaCreacion());

                admiTipoCuenta.setUsuarioModificacion(
                                (requestDTO.getUsuarioModificacion() == null || requestDTO.getUsuarioModificacion().isEmpty()
                                                || requestDTO.getUsuarioModificacion().trim().isEmpty()) ? null
                                                                : requestDTO.getUsuarioModificacion());

                admiTipoCuenta.setFechaModificacion(requestDTO.getFechaModificacion());

                return admiTipoCuenta;
        }

        public AdmiTipoCuentaReqDTO mappingAdmiTipoCuentaEntitytoAdmiTipoCuentaReqDTO(
                        AdmiTipoCuenta response) {
                AdmiTipoCuentaReqDTO admiTipoCuentaDTO = new AdmiTipoCuentaReqDTO();
                admiTipoCuentaDTO
                                .setIdTipoCuenta((response.getIdTipoCuenta() != null
                                                && response.getIdTipoCuenta() != 0) ? response.getIdTipoCuenta()
                                                                : null);

                admiTipoCuentaDTO.setDescripcion(response.getDescripcion());
                admiTipoCuentaDTO.setNombreCuenta(response.getNombreCuenta());

                admiTipoCuentaDTO.setEstado(response.getEstado());
                admiTipoCuentaDTO.setUsuarioCreacion(response.getUsuarioCreacion());
                admiTipoCuentaDTO.setFechaCreacion(response.getFechaCreacion());
                admiTipoCuentaDTO.setUsuarioModificacion(response.getUsuarioModificacion());
                admiTipoCuentaDTO.setFechaModificacion(response.getFechaModificacion());
                return admiTipoCuentaDTO;
        }

        public AdmiTipoCuentaResDTO mappingAdmiTipoCuentaEntitytoAdmiTipoCuentaResDTO(
                        AdmiTipoCuenta response) {
                AdmiTipoCuentaResDTO admiTipoCuentaDTO = new AdmiTipoCuentaResDTO();
                admiTipoCuentaDTO
                                .setIdTipoCuenta((response.getIdTipoCuenta() != null
                                                && response.getIdTipoCuenta() != 0) ? response.getIdTipoCuenta()
                                                                : null);

                admiTipoCuentaDTO.setDescripcion(response.getDescripcion());
                admiTipoCuentaDTO.setNombreCuenta(response.getNombreCuenta());

                admiTipoCuentaDTO.setEstado(response.getEstado());
                admiTipoCuentaDTO.setUsuarioCreacion(response.getUsuarioCreacion());
                admiTipoCuentaDTO.setFechaCreacion(response.getFechaCreacion());
                admiTipoCuentaDTO.setUsuarioModificacion(response.getUsuarioModificacion());
                admiTipoCuentaDTO.setFechaModificacion(response.getFechaModificacion());
                return admiTipoCuentaDTO;
        }
}
