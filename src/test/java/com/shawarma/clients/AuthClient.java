package com.shawarma.clients;

import com.shawarma.models.LoginRequest;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static com.shawarma.config.Constants.API_VERSION;
import static io.restassured.RestAssured.given;

public class AuthClient {

    private static final String LOGIN_PATH = API_VERSION + "/auth/login";

    private final RequestSpecification spec;

    public AuthClient(RequestSpecification spec) {
        this.spec = spec;
    }

    public Response login(LoginRequest loginRequest) {
        return given()
                .spec(spec)
                .body(loginRequest)
                .when()
                .post(LOGIN_PATH);
    }
}