package com.api.application.usecase;

import com.api.application.port.out.ClimaProviderPort;
import com.api.domain.model.*;
import io.smallrye.mutiny.Uni;
import io.smallrye.mutiny.helpers.test.UniAssertSubscriber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ConsultarClimaUseCaseImplTest {

    private ClimaProviderPort climaProvider;
    private ConsultarClimaUseCaseImpl useCase;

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
        climaProvider = Mockito.mock(ClimaProviderPort.class);
        useCase = new ConsultarClimaUseCaseImpl(climaProvider);
    }

    @Test
    void testConsultarPorCoordenadas_RetornarInformacionClima() {
        var coordenadas = new Coordenadas(14.64, -90.51);
        var climaEsperado = crearInformacionClima();

        when(climaProvider.obtenerClima(coordenadas)).thenReturn(Uni.createFrom().item(climaEsperado));

        var resultado = useCase.consultarPorCoordenadas(coordenadas)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted()
                .getItem();

        assertNotNull(resultado);
        assertEquals("Guatemala City", resultado.nombreCiudad());
        assertEquals(25.0, resultado.temperatura());
        verify(climaProvider).obtenerClima(coordenadas);
    }

    @Test
    void testConsultarPorCoordenadas_PropagarError() {
        var coordenadas = new Coordenadas(14.64, -90.51);
        var error = new RuntimeException("Error de conexión");

        when(climaProvider.obtenerClima(coordenadas)).thenReturn(Uni.createFrom().failure(error));

        useCase.consultarPorCoordenadas(coordenadas)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertFailedWith(RuntimeException.class, "Error de conexión");

        verify(climaProvider).obtenerClima(coordenadas);
    }

    @Test
    void testConsultarPorCoordenadas_InvocarProviderConCoordenadasCorrectas() {
        var coordenadas = new Coordenadas(40.41, -3.70);
        var clima = crearInformacionClima();

        when(climaProvider.obtenerClima(any())).thenReturn(Uni.createFrom().item(clima));

        useCase.consultarPorCoordenadas(coordenadas)
                .subscribe().withSubscriber(UniAssertSubscriber.create())
                .assertCompleted();

        verify(climaProvider).obtenerClima(coordenadas);
        verifyNoMoreInteractions(climaProvider);
    }
}
