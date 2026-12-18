package com.shawarma.clients;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static com.shawarma.config.Constants.API_VERSION;
import static io.restassured.RestAssured.given;

public class RecipeClient {

    private static final String RECIPES_PATH = API_VERSION + "/recipes";

    private final RequestSpecification spec;

    public RecipeClient(RequestSpecification spec) {
        this.spec = spec;
    }

    public Response getRecipes() {
        return getRecipes(Map.of());
    }

    public Response getRecipes(Map<String, ?> queryParams) {
        return given()
                .spec(spec)
                .queryParams(queryParams)
                .when()
                .get(RECIPES_PATH);
    }
}