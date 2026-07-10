package com.api.infrastructure.adapter.in.rest.mapper;

import com.api.domain.model.*;
import com.api.infrastructure.adapter.in.rest.dto.ClimaResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClimaResponseMapperTest {

    private ClimaResponseMapper mapper;

    private InformacionClima crearInformacionClima() {
        return new InformacionClima(
                new Coordenadas(14.64, -90.51),
                "Guatemala City",
                "GT",
                -21600,
                Instant.ofEpochSecond(1684929490L),
                Instant.ofEpochSecond(1684926645L),
                Instant.ofEpochSecond(1684977332L),
                25.0,
                27.0,
                20.0,
                30.0,
                1014,
                89,
                10000,
                new Viento(3.13, 93, 6.71),
                53,
                List.of(new CondicionClimatica(803, "Clouds", "nubes", "04d"))
        );
    }

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ClimaResponseMapper.class);
    }

    @Test
    void testToResponse_MapearCamposBasicos() {
        var domain = crearInformacionClima();

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertEquals("Guatemala City", resultado.getCiudad());
        assertEquals("GT", resultado.getPais());
        assertEquals(1014, resultado.getPresion());
        assertEquals(89, resultado.getHumedad());
        assertEquals(10000, resultado.getVisibilidad());
        assertEquals(53, resultado.getNubes());
    }

    @Test
    void testToResponse_MapearCoordenadas() {
        var domain = crearInformacionClima();

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertNotNull(resultado.getCoordenadas());
        assertEquals(14.64, resultado.getCoordenadas().getLatitud());
        assertEquals(-90.51, resultado.getCoordenadas().getLongitud());
    }

    @Test
    void testToResponse_MapearTemperatura() {
        var domain = crearInformacionClima();

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertNotNull(resultado.getTemperatura());
        assertEquals(25.0, resultado.getTemperatura().getActual());
        assertEquals(27.0, resultado.getTemperatura().getSensacionTermica());
        assertEquals(20.0, resultado.getTemperatura().getMinima());
        assertEquals(30.0, resultado.getTemperatura().getMaxima());
    }

    @Test
    void testToResponse_MapearViento() {
        var domain = crearInformacionClima();

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertNotNull(resultado.getViento());
        assertEquals(3.13, resultado.getViento().getVelocidad());
        assertEquals(93, resultado.getViento().getDireccion());
        assertEquals(6.71, resultado.getViento().getRafaga());
    }

    @Test
    void testToResponse_MapearSolComoStrings() {
        var domain = crearInformacionClima();

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertNotNull(resultado.getSol());
        assertEquals(Instant.ofEpochSecond(1684926645L).toString(), resultado.getSol().getAmanecer());
        assertEquals(Instant.ofEpochSecond(1684977332L).toString(), resultado.getSol().getAtardecer());
    }

    @Test
    void testToResponse_RetornarSolConNull() {
        var domain = new InformacionClima(
                new Coordenadas(14.64, -90.51), "City", "GT", -21600,
                Instant.now(), null, null,
                25.0, 27.0, 20.0, 30.0, 1014, 89, 10000,
                new Viento(3.0, 90, 5.0), 50, List.of()
        );

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertNull(resultado.getSol().getAmanecer());
        assertNull(resultado.getSol().getAtardecer());
    }

    @Test
    void testToResponse_MapearCondiciones() {
        var domain = crearInformacionClima();

        ClimaResponseDto resultado = mapper.toResponse(domain);

        assertNotNull(resultado.getCondiciones());
        assertEquals(1, resultado.getCondiciones().size());
        assertEquals(803, resultado.getCondiciones().getFirst().getId());
        assertEquals("Clouds", resultado.getCondiciones().getFirst().getPrincipal());
        assertEquals("nubes", resultado.getCondiciones().getFirst().getDescripcion());
        assertEquals("04d", resultado.getCondiciones().getFirst().getIcono());
    }
}
