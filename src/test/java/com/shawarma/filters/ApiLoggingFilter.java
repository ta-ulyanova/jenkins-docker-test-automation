package com.shawarma.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;

import java.net.URI;
import java.util.UUID;

@Slf4j
public class ApiLoggingFilter implements Filter {

    @Override
    public Response filter(FilterableRequestSpecification request,
                           FilterableResponseSpecification response,
                           FilterContext context) {

        MDC.put("requestId", UUID.randomUUID().toString());

        try {
            String method = request.getMethod();
            String path = URI.create(request.getURI()).getRawPath();

            Response result = context.next(request, response);

            log.info("{} {} | Status: {} | Time: {} ms",
                    method,
                    path,
                    result.getStatusCode(),
                    result.getTime());

            return result;

        } finally {
            MDC.remove("requestId");
        }
    }
}