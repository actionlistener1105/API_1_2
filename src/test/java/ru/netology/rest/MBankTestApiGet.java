package ru.netology.rest;

import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.isIn;

public class MBankTestApiGet {

    @Test
    void shouldReturnDemoAccounts() {
        given()
                .baseUri("http://localhost:9999/api/v1")
                .when()
                .get("/demo/accounts")
                .then()
                .statusCode(200)
                // валидация по схеме (включая enum валют)
                .body(matchesJsonSchemaInClasspath("accounts.schema.json"))
                // явная проверка перечня валют
                .body("currency", everyItem(isIn(List.of("RUB", "USD"))));
    }

}
