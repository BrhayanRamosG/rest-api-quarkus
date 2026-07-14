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
class UserResourceIT {

    WireMock wiremock;

    @Test
    void listAll_shouldReturn200WithUserList() throws JSONException, IOException {
        wiremock.register(get(urlPathEqualTo("/public/v2/users"))
                .willReturn(okJson(loadJson("user/user-list.json"))));

        String responseBody = given()
        .when()
                .get("/v1/users")
        .then()
                .statusCode(200)
                .extract().body().asString();

        JSONAssert.assertEquals(loadJson("expected/user-list-response.json"), responseBody, JSONCompareMode.LENIENT);
    }

    @Test
    void findById_shouldReturn200WithUser() throws JSONException, IOException {
        wiremock.register(get(urlPathEqualTo("/public/v2/users/1"))
                .willReturn(okJson(loadJson("user/user-single.json"))));

        String responseBody = given()
        .when()
                .get("/v1/users/1")
        .then()
                .statusCode(200)
                .extract().body().asString();

        JSONAssert.assertEquals(loadJson("expected/user-single-response.json"), responseBody, JSONCompareMode.STRICT);
    }

    @Test
    void create_shouldReturn201WithCreatedUser() throws JSONException, IOException {
        wiremock.register(post(urlPathEqualTo("/public/v2/users"))
                .willReturn(okJson(loadJson("user/user-created.json"))));

        String responseBody = given()
                .contentType("application/json")
                .body("""
                        {"name": "Pedro Garcia", "email": "pedro@example.com", "gender": "male", "status": "active"}
                        """)
        .when()
                .post("/v1/users")
        .then()
                .statusCode(201)
                .header("Location", containsString("/api/v1/users/10"))
                .extract().body().asString();

        JSONAssert.assertEquals(loadJson("expected/user-created-response.json"), responseBody, JSONCompareMode.STRICT);
    }

    @Test
    void create_withInvalidData_shouldReturn400() {
        given()
                .contentType("application/json")
                .body("""
                        {"name": "", "email": "invalid", "gender": "other", "status": ""}
                        """)
        .when()
                .post("/v1/users")
        .then()
                .statusCode(400);
    }

    @Test
    void update_shouldReturn200WithUpdatedUser() throws JSONException, IOException {
        wiremock.register(put(urlPathEqualTo("/public/v2/users/5"))
                .willReturn(okJson(loadJson("user/user-updated.json"))));

        String responseBody = given()
                .contentType("application/json")
                .body("""
                        {"name": "Pedro Updated", "email": "pedro@example.com", "gender": "male", "status": "inactive"}
                        """)
        .when()
                .put("/v1/users/5")
        .then()
                .statusCode(200)
                .extract().body().asString();

        JSONAssert.assertEquals(loadJson("expected/user-updated-response.json"), responseBody, JSONCompareMode.STRICT);
    }

    @Test
    void delete_shouldReturn204() {
        wiremock.register(delete(urlPathEqualTo("/public/v2/users/3"))
                .willReturn(noContent()));

        given()
        .when()
                .delete("/v1/users/3")
        .then()
                .statusCode(204);
    }

    @Test
    void listAll_whenExternalServiceFails_shouldReturn502() {
        wiremock.register(get(urlPathEqualTo("/public/v2/users"))
                .willReturn(serverError()));

        given()
        .when()
                .get("/v1/users")
        .then()
                .statusCode(502)
                .body("code", is(502));
    }

    private String loadJson(String path) throws IOException {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("__files/" + path)) {
            assert is != null : "File not found: __files/" + path;
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        }
    }
}
