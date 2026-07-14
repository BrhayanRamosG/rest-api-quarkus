package com.api.infrastructure.adapter.in.rest;

import com.github.tomakehurst.wiremock.client.WireMock;
import io.quarkiverse.wiremock.devservice.ConnectWireMock;
import io.quarkus.test.junit.QuarkusTest;
import org.json.JSONException;
import org.junit.jupiter.api.Test;
import org.skyscreamer.jsonassert.JSONAssert;
import org.skyscreamer.jsonassert.JSONCompareMode;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

@QuarkusTest
@ConnectWireMock
class WeatherResourceIT {

    WireMock wiremock;

    @Test
    void getWeather_shouldReturn200WithWeatherData() throws JSONException, IOException {
        wiremock.register(get(urlPathEqualTo("/data/2.5/weather"))
                .willReturn(okJson(loadJson("clima/weather-guatemala.json"))));

        String responseBody = given()
        .when()
                .get("/v1/weather/14.64/-90.51")
        .then()
                .statusCode(200)
                .extract().body().asString();

        JSONAssert.assertEquals(loadJson("expected/weather-response.json"), responseBody, JSONCompareMode.LENIENT);
    }

    @Test
    void getWeather_withInvalidLatitude_shouldReturn400() {
        given()
        .when()
                .get("/v1/weather/200/-90.51")
        .then()
                .statusCode(400);
    }

    @Test
    void getWeather_whenExternalServiceFails_shouldReturn502() {
        wiremock.register(get(urlPathEqualTo("/data/2.5/weather"))
                .willReturn(serverError()));

        given()
        .when()
                .get("/v1/weather/14.64/-90.51")
        .then()
                .statusCode(502)
                .body("code", is(502))
                .body("message", containsString("external service"));
    }

    private String loadJson(String path) throws IOException {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("__files/" + path)) {
            assert is != null : "File not found: __files/" + path;
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
