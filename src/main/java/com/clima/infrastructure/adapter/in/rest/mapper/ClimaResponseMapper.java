package com.clima.infrastructure.adapter.in.rest.mapper;

import com.clima.domain.model.CondicionClimatica;
import com.clima.domain.model.InformacionClima;
import com.clima.infrastructure.adapter.in.rest.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "jakarta-cdi")
public interface ClimaResponseMapper {

    @Mapping(target = "ciudad", source = "nombreCiudad")
    @Mapping(target = "pais", source = "pais")
    @Mapping(target = "coordenadas", expression = "java(toCoordenadasDto(domain))")
    @Mapping(target = "temperatura", expression = "java(toTemperaturaDto(domain))")
    @Mapping(target = "presion", source = "presion")
    @Mapping(target = "humedad", source = "humedad")
    @Mapping(target = "visibilidad", source = "visibilidad")
    @Mapping(target = "viento", expression = "java(toVientoDto(domain))")
    @Mapping(target = "nubes", source = "nubes")
    @Mapping(target = "sol", expression = "java(toSolDto(domain))")
    @Mapping(target = "condiciones", source = "condiciones")
    ClimaResponseDto toResponse(InformacionClima domain);

    @Mapping(target = "principal", source = "principal")
    @Mapping(target = "descripcion", source = "descripcion")
    @Mapping(target = "icono", source = "icono")
    CondicionResponseDto toResponse(CondicionClimatica domain);

    default CoordenadasDto toCoordenadasDto(InformacionClima domain) {
        return CoordenadasDto.builder()
                .latitud(domain.coordenadas().latitud())
                .longitud(domain.coordenadas().longitud())
                .build();
    }

    default TemperaturaDto toTemperaturaDto(InformacionClima domain) {
        return TemperaturaDto.builder()
                .actual(domain.temperatura())
                .sensacionTermica(domain.sensacionTermica())
                .minima(domain.temperaturaMinima())
                .maxima(domain.temperaturaMaxima())
                .build();
    }

    default VientoResponseDto toVientoDto(InformacionClima domain) {
        return VientoResponseDto.builder()
                .velocidad(domain.viento().velocidad())
                .direccion(domain.viento().direccion())
                .rafaga(domain.viento().rafaga())
                .build();
    }

    default SolDto toSolDto(InformacionClima domain) {
        return SolDto.builder()
                .amanecer(domain.amanecer() != null ? domain.amanecer().toString() : null)
                .atardecer(domain.atardecer() != null ? domain.atardecer().toString() : null)
                .build();
    }
}
