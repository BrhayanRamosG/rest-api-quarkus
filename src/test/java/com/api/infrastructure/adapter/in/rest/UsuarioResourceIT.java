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
class UsuarioResourceIT {

    WireMock wiremock;

    @Test
    void testListarTodos_ListaDeUsuarios() {
        wiremock.register(get(urlPathEqualTo("/public/v2/users"))
                .willReturn(okJson("""
                        [
                            {"id": 1, "name": "Juan Pérez", "email": "juan@example.com", "gender": "male", "status": "active"},
                            {"id": 2, "name": "María López", "email": "maria@example.com", "gender": "female", "status": "active"}
                        ]
                        """)));

        given()
                .when()
                .get("/v1/usuarios")
                .then()
                .statusCode(200)
                .body("$.size()", is(2))
                .body("[0].nombre", is("Juan Pérez"))
                .body("[0].email", is("juan@example.com"))
                .body("[0].genero", is("male"))
                .body("[1].nombre", is("María López"));
    }

    @Test
    void testBuscarPorId_Usuario() {
        wiremock.register(get(urlPathEqualTo("/public/v2/users/1"))
                .willReturn(okJson("""
                        {"id": 1, "name": "Juan Pérez", "email": "juan@example.com", "gender": "male", "status": "active"}
                        """)));

        given()
                .when()
                .get("/v1/usuarios/1")
                .then()
                .statusCode(200)
                .body("id", is(1))
                .body("nombre", is("Juan Pérez"))
                .body("email", is("juan@example.com"))
                .body("genero", is("male"))
                .body("estado", is("active"));
    }

    @Test
    void testCrear_UsuarioCreado() {
        wiremock.register(post(urlPathEqualTo("/public/v2/users"))
                .willReturn(okJson("""
                        {"id": 10, "name": "Pedro García", "email": "pedro@example.com", "gender": "male", "status": "active"}
                        """)));

        given()
                .contentType("application/json")
                .body("""
                        {"nombre": "Pedro García", "email": "pedro@example.com", "genero": "male", "estado": "active"}
                        """)
                .when()
                .post("/v1/usuarios")
                .then()
                .statusCode(201)
                .header("Location", containsString("/api/v1/usuarios/10"))
                .body("id", is(10))
                .body("nombre", is("Pedro García"))
                .body("email", is("pedro@example.com"));
    }

    @Test
    void testCrear_DatosInvalidos() {
        given()
                .contentType("application/json")
                .body("""
                        {"nombre": "", "email": "invalid", "genero": "otro", "estado": ""}
                        """)
                .when()
                .post("/v1/usuarios")
                .then()
                .statusCode(400);
    }

    @Test
    void testActualizar_UsuarioActualizado() {
        wiremock.register(put(urlPathEqualTo("/public/v2/users/5"))
                .willReturn(okJson("""
                        {"id": 5, "name": "Pedro Actualizado", "email": "pedro@example.com", "gender": "male", "status": "inactive"}
                        """)));

        given()
                .contentType("application/json")
                .body("""
                        {"nombre": "Pedro Actualizado", "email": "pedro@example.com", "genero": "male", "estado": "inactive"}
                        """)
                .when()
                .put("/v1/usuarios/5")
                .then()
                .statusCode(200)
                .body("id", is(5))
                .body("nombre", is("Pedro Actualizado"))
                .body("estado", is("inactive"));
    }

    @Test
    void testEliminar_UsuarioEliminado() {
        wiremock.register(delete(urlPathEqualTo("/public/v2/users/3"))
                .willReturn(noContent()));

        given()
                .when()
                .delete("/v1/usuarios/3")
                .then()
                .statusCode(204);
    }

    @Test
    void testListarUsuarios_ServicioExternoFalla() {
        wiremock.register(get(urlPathEqualTo("/public/v2/users"))
                .willReturn(serverError()));

        given()
                .when()
                .get("/v1/usuarios")
                .then()
                .statusCode(502)
                .body("codigo", is(502));
    }
}
