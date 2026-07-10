package com.api.infrastructure.adapter.out.rest.mapper;

import com.api.domain.model.InformacionClima;
import com.api.infrastructure.adapter.out.rest.dto.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClimaExternalMapperTest {

    private ClimaExternalMapper mapper;

    private WeatherResponseDto crearWeatherResponseDto() {
        return new WeatherResponseDto(
                new CoordDto(-90.51, 14.64),
                List.of(new WeatherConditionDto(803, "Clouds", "broken clouds", "04d")),
                new MainDto(25.5, 27.0, 20.0, 30.0, 1014, 89),
                10000,
                new WindDto(3.13, 93, 6.71),
                new CloudsDto(53),
                1684929490L,
                new SysDto("GT", 1684926645L, 1684977332L),
                -21600,
                "Guatemala City"
        );
    }

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ClimaExternalMapper.class);
    }

    @Test
    void testToDomain_MapearTodosLosCampos() {
        var dto = crearWeatherResponseDto();
        var resultado = mapper.toDomain(dto);

        assertNotNull(resultado);
        assertEquals("Guatemala City", resultado.nombreCiudad());
        assertEquals("GT", resultado.pais());
        assertEquals(-21600, resultado.zonaHoraria());
        assertEquals(25.5, resultado.temperatura());
        assertEquals(27.0, resultado.sensacionTermica());
        assertEquals(20.0, resultado.temperaturaMinima());
        assertEquals(30.0, resultado.temperaturaMaxima());
        assertEquals(1014, resultado.presion());
        assertEquals(89, resultado.humedad());
        assertEquals(10000, resultado.visibilidad());
        assertEquals(53, resultado.nubes());
    }

    @Test
    void testToDomain_MapearCoordenadasCorrectamente() {
        var dto = crearWeatherResponseDto();
        var resultado = mapper.toDomain(dto);

        assertNotNull(resultado.coordenadas());
        assertEquals(14.64, resultado.coordenadas().latitud());
        assertEquals(-90.51, resultado.coordenadas().longitud());
    }

    @Test
    void testToDomain_MapearVientoCorrectamente() {
        var dto = crearWeatherResponseDto();
        var resultado = mapper.toDomain(dto);

        assertNotNull(resultado.viento());
        assertEquals(3.13, resultado.viento().velocidad());
        assertEquals(93, resultado.viento().direccion());
        assertEquals(6.71, resultado.viento().rafaga());
    }

    @Test
    void testToDomain_ConvertirEpochAInstant() {
        var dto = crearWeatherResponseDto();
        var resultado = mapper.toDomain(dto);

        assertEquals(Instant.ofEpochSecond(1684929490L), resultado.fechaHora());
        assertEquals(Instant.ofEpochSecond(1684926645L), resultado.amanecer());
        assertEquals(Instant.ofEpochSecond(1684977332L), resultado.atardecer());
    }

    @Test
    void testToDomain_MapearCondicionesClimaticas() {
        var dto = crearWeatherResponseDto();
        var resultado = mapper.toDomain(dto);

        assertNotNull(resultado.condiciones());
        assertEquals(1, resultado.condiciones().size());
        assertEquals(803, resultado.condiciones().get(0).id());
        assertEquals("Clouds", resultado.condiciones().get(0).principal());
        assertEquals("broken clouds", resultado.condiciones().get(0).descripcion());
        assertEquals("04d", resultado.condiciones().get(0).icono());
    }

    @Test
    void testToInstant_RetornarNull() {
        assertNull(mapper.toInstant(null));
    }

    @Test
    void testToInstant_RetornarInstant() {
        Instant resultado = mapper.toInstant(1684929490L);
        assertEquals(Instant.ofEpochSecond(1684929490L), resultado);
    }
}
