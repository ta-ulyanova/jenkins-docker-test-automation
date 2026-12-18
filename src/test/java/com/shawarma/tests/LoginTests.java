package com.shawarma.tests;

import com.shawarma.clients.AuthClient;
import com.shawarma.config.CredentialsProvider;
import com.shawarma.models.LoginRequest;
import com.shawarma.specs.RequestSpecFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class LoginTests extends BaseTest {

    private static final String JWT_PATTERN =
            "^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$";

    private AuthClient authClient;

    @BeforeEach
    void setup() {
        authClient = new AuthClient(RequestSpecFactory.getJsonSpec());
    }

    @Tag("smoke")
    @Tag("regression")
    @DisplayName("Should return a JWT for valid credentials")
    @Test
    public void userShouldBeAbleToLoginWithValidCreds() {

        String username = CredentialsProvider.getUsername();

        LoginRequest loginRequest = new LoginRequest(
                username,
                CredentialsProvider.getPassword()
        );

        authClient.login(loginRequest)
                .then()
                .statusCode(200)
                .body("token", matchesPattern(JWT_PATTERN))
                .body("username", is(username));
    }
}