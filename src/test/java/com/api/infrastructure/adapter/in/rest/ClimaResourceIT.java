package com.api.infrastructure.adapter.in.rest;

import com.github.tomakehurst.wiremock.client.WireMock;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

@QuarkusTest
@ConnectWireMock
class ClimaResourceIT {

    WireMock wiremock;

    @Test
    void testObtenerClima_DatosDelClima() {
        wiremock.register(get(urlPathEqualTo("/data/2.5/weather"))
                .willReturn(okJson("""
                        {
                            "coord": {"lon": -90.51, "lat": 14.64},
                            "weather": [{"id": 803, "main": "Clouds", "description": "nubes", "icon": "04d"}],
                            "main": {"temp": 22.5, "feels_like": 23.0, "temp_min": 20.0, "temp_max": 25.0, "pressure": 1014, "humidity": 89},
                            "visibility": 10000,
                            "wind": {"speed": 3.13, "deg": 93, "gust": 6.71},
                            "clouds": {"all": 53},
                            "dt": 1684929490,
                            "sys": {"country": "GT", "sunrise": 1684926645, "sunset": 1684977332},
                            "timezone": -21600,
                            "name": "Guatemala City"
                        }
                        """)));

        given()
                .queryParam("lat", 14.64)
                .queryParam("lon", -90.51)
                .when()
                .get("/v1/clima")
                .then()
                .statusCode(200)
                .body("ciudad", is("Guatemala City"))
                .body("pais", is("GT"))
                .body("coordenadas.latitud", is(14.64f))
                .body("coordenadas.longitud", is(-90.51f))
                .body("temperatura.actual", is(22.5f))
                .body("temperatura.sensacionTermica", is(23.0f))
                .body("presion", is(1014))
                .body("humedad", is(89))
                .body("viento.velocidad", is(3.13f))
                .body("nubes", is(53))
                .body("condiciones[0].principal", is("Clouds"))
                .body("condiciones[0].descripcion", is("nubes"));
    }

    @Test
    void testObtenerClima_SinParametros() {
        given()
                .when()
                .get("/v1/clima")
                .then()
                .statusCode(400);
    }

    @Test
    void testObtenerClima_LatitudFueraDeRango() {
        given()
                .queryParam("lat", 200)
                .queryParam("lon", -90.51)
                .when()
                .get("/v1/clima")
                .then()
                .statusCode(400);
    }

    @Test
    void testObtenerClima_ServicioExternoFalla() {
        wiremock.register(get(urlPathEqualTo("/data/2.5/weather"))
                .willReturn(serverError()));

        given()
                .queryParam("lat", 14.64)
                .queryParam("lon", -90.51)
                .when()
                .get("/v1/clima")
                .then()
                .statusCode(502)
                .body("codigo", is(502))
                .body("mensaje", containsString("servicio externo"));
    }
}
