package br.desafio.resource;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
@DisplayName("Testes de integração para o recurso de financiamento")
public class FinanciamentoResourceIT {

    @Test
    @DisplayName("Deve criar uma simulação de financiamento com sucesso")
    void testCriarSimulacaoComSucesso() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": 12,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("valorTotalFinal", notNullValue())
            .body("valorTotalJuros", notNullValue())
            .body("memoriaCalculo", hasSize(12));
    }

    @Test
    @DisplayName("Deve criar simulação com prazo de 1 mês")
    void testCriarSimulacao_UmMes() {
        String requestBody = """
            {
                "valorInicial": 5000,
                "prazoMeses": 1,
                "taxaJurosMensal": 2.0
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("memoriaCalculo", hasSize(1));
    }

    @Test
    @DisplayName("Deve criar simulação com múltiplas parcelas")
    void testCriarSimulacao_MuitasParcelas() {
        String requestBody = """
            {
                "valorInicial": 50000,
                "prazoMeses": 60,
                "taxaJurosMensal": 1.2
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("memoriaCalculo", hasSize(60));
    }

    @Test
    @DisplayName("Deve retornar 400 quando prazo é nulo")
    void testCriarSimulacao_PrazoNulo() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": null,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400)
            .body("tipoRetorno", equalTo("Erro"))
            .body("status", equalTo("400"))
            .body("mensagem", containsString("Prazo em meses"));
    }

    @Test
    @DisplayName("Deve retornar 400 quando prazo é zero")
    void testCriarSimulacao_PrazoZero() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": 0,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400)
            .body("tipoRetorno", equalTo("Erro"))
            .body("status", equalTo("400"));
    }

    @Test
    @DisplayName("Deve retornar 400 quando prazo é negativo")
    void testCriarSimulacao_PrazoNegativo() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": -12,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400);
    }

    @Test
    @DisplayName("Deve retornar 400 quando taxa de juros é nula")
    void testCriarSimulacao_TaxaJurosNula() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": 12,
                "taxaJurosMensal": null
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400)
            .body("tipoRetorno", equalTo("Erro"))
            .body("mensagem", containsString("Taxa de juros"));
    }

    @Test
    @DisplayName("Deve retornar 400 quando taxa de juros é zero")
    void testCriarSimulacao_TaxaJurosZero() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": 12,
                "taxaJurosMensal": 0
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400);
    }

    @Test
    @DisplayName("Deve retornar 400 quando valor inicial é nulo")
    void testCriarSimulacao_ValorInicialNulo() {
        String requestBody = """
            {
                "valorInicial": null,
                "prazoMeses": 12,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400)
            .body("tipoRetorno", equalTo("Erro"))
            .body("mensagem", containsString("Valor de financiamento"));
    }

    @Test
    @DisplayName("Deve retornar 400 quando valor inicial é zero")
    void testCriarSimulacao_ValorInicialZero() {
        String requestBody = """
            {
                "valorInicial": 0,
                "prazoMeses": 12,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400);
    }

    @Test
    @DisplayName("Deve retornar 400 quando valor inicial é negativo")
    void testCriarSimulacao_ValorInicialNegativo() {
        String requestBody = """
            {
                "valorInicial": -10000,
                "prazoMeses": 12,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(400);
    }

    @Test
    @DisplayName("Deve criar simulação com valores decimais")
    void testCriarSimulacao_ValoresDecimais() {
        String requestBody = """
            {
                "valorInicial": 12345.67,
                "prazoMeses": 24,
                "taxaJurosMensal": 2.34
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("memoriaCalculo", hasSize(24));
    }

    @Test
    @DisplayName("Deve criar simulação com valor muito alto")
    void testCriarSimulacao_ValorMuitoAlto() {
        String requestBody = """
            {
                "valorInicial": 999999.99,
                "prazoMeses": 36,
                "taxaJurosMensal": 3.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .body("id", notNullValue())
            .body("memoriaCalculo", hasSize(36));
    }


    @Test
    @DisplayName("Deve consultar simulação criada com sucesso")
    void testConsultarSimulacao_Sucesso() {

        String requestBody = """
            {
                "valorInicial": 15000,
                "prazoMeses": 6,
                "taxaJurosMensal": 1.0
            }
        """;

        Long simulacaoId = given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .extract()
            .jsonPath()
            .getLong("id");

        given()
        .when()
            .get("/api/v1/financiamento/simulador/{id}", simulacaoId.intValue())
        .then()
            .statusCode(200)
            .body("id", equalTo(simulacaoId.intValue()))
            .body("valorTotalFinal", notNullValue())
            .body("valorTotalJuros", notNullValue())
            .body("memoriaCalculo", hasSize(6));
    }

    @Test
    @DisplayName("Deve retornar 404 quando simulação não existe")
    void testConsultarSimulacao_NaoEncontrada() {
        given()
        .when()
            .get("/api/v1/financiamento/simulador/{id}", 999999)
        .then()
            .statusCode(404)
            .body("tipoRetorno", equalTo("Erro"))
            .body("status", equalTo("404"))
            .body("mensagem", containsString("não encontrada"));
    }

    @Test
    @DisplayName("Deve retornar Content-Type JSON")
    void testCriarSimulacao_ContentTypeJSON() {
        String requestBody = """
            {
                "valorInicial": 10000,
                "prazoMeses": 12,
                "taxaJurosMensal": 1.5
            }
        """;

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/v1/financiamento/simulador/")
        .then()
            .statusCode(201)
            .contentType(ContentType.JSON);
    }

}

