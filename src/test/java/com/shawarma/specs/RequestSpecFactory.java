package com.shawarma.specs;

import com.shawarma.config.Environments;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import com.shawarma.filters.ApiLoggingFilter;

public final class RequestSpecFactory {

    private RequestSpecFactory() {
    }

    public static RequestSpecification getDefaultSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(Environments.TEST.getBaseUrl())
                .addFilter(new ApiLoggingFilter())
                .build();
    }

    public static RequestSpecification getJsonSpec() {
        return new RequestSpecBuilder()
                .addRequestSpecification(getDefaultSpec())
                .setContentType(ContentType.JSON)
                .build();
    }
}