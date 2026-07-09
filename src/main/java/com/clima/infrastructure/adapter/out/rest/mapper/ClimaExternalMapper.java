package com.clima.infrastructure.adapter.out.rest.mapper;

import com.clima.domain.model.CondicionClimatica;
import com.clima.domain.model.Coordenadas;
import com.clima.domain.model.InformacionClima;
import com.clima.domain.model.Viento;
import com.clima.infrastructure.adapter.out.rest.dto.WeatherConditionDto;
import com.clima.infrastructure.adapter.out.rest.dto.WeatherResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.Instant;

@Mapper(componentModel = "jakarta-cdi")
public interface ClimaExternalMapper {

    @Mapping(target = "coordenadas", expression = "java(toCoordenadas(dto))")
    @Mapping(target = "nombreCiudad", source = "name")
    @Mapping(target = "pais", source = "sys.country")
    @Mapping(target = "zonaHoraria", source = "timezone")
    @Mapping(target = "fechaHora", expression = "java(toInstant(dto.dt()))")
    @Mapping(target = "amanecer", expression = "java(toInstant(dto.sys().sunrise()))")
    @Mapping(target = "atardecer", expression = "java(toInstant(dto.sys().sunset()))")
    @Mapping(target = "temperatura", source = "main.temp")
    @Mapping(target = "sensacionTermica", source = "main.feelsLike")
    @Mapping(target = "temperaturaMinima", source = "main.tempMin")
    @Mapping(target = "temperaturaMaxima", source = "main.tempMax")
    @Mapping(target = "presion", source = "main.pressure")
    @Mapping(target = "humedad", source = "main.humidity")
    @Mapping(target = "visibilidad", source = "visibility")
    @Mapping(target = "viento", expression = "java(toViento(dto))")
    @Mapping(target = "nubes", source = "clouds.all")
    @Mapping(target = "condiciones", source = "weather")
    InformacionClima toDomain(WeatherResponseDto dto);

    @Mapping(target = "principal", source = "main")
    @Mapping(target = "descripcion", source = "description")
    @Mapping(target = "icono", source = "icon")
    CondicionClimatica toDomain(WeatherConditionDto dto);

    default Instant toInstant(Long epoch) {
        return epoch != null ? Instant.ofEpochSecond(epoch) : null;
    }

    default Coordenadas toCoordenadas(WeatherResponseDto dto) {
        return new Coordenadas(dto.coord().lat(), dto.coord().lon());
    }

    default Viento toViento(WeatherResponseDto dto) {
        return new Viento(
                dto.wind().speed(),
                dto.wind().deg(),
                dto.wind().gust()
        );
    }
}
