package com.shawarma.tests;

import com.shawarma.clients.RecipeClient;
import com.shawarma.specs.RequestSpecFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;
import java.util.UUID;

import static org.hamcrest.Matchers.*;

public class RecipesTests extends BaseTest {

    private static final int DEFAULT_PAGE_SIZE = 10;

    private RecipeClient recipeClient;

    @BeforeEach
    void setup() {
        recipeClient = new RecipeClient(RequestSpecFactory.getDefaultSpec());
    }

    @Tag("smoke")
    @Tag("regression")
    @DisplayName("Should return the default page of recipes without query parameters")
    @Test
    public void shouldReturnDefaultPageOfRecipes() {

        recipeClient.getRecipes()
                .then()
                .statusCode(200)
                .body("pageable.pageNumber", is(0))
                .body("pageable.pageSize", is(DEFAULT_PAGE_SIZE))
                .body("content", not(empty()))
                .body("content", hasSize(lessThanOrEqualTo(DEFAULT_PAGE_SIZE)))
                .body("content.id", everyItem(notNullValue()));
    }

    @Tag("regression")
    @DisplayName("Should return recipes matching the search query")
    @ParameterizedTest(name = "[{index}] Search query: {0}")
    @ValueSource(strings = {"CUCUMBER BOSS XXL", "Комбо"})
    public void shouldReturnRecipesMatchingSearchQuery(String searchQuery) {

        recipeClient.getRecipes(Map.of("query", searchQuery))
                .then()
                .statusCode(200)
                .body("content", not(empty()))
                .body("content.name", everyItem(containsString(searchQuery)));
    }

    @Tag("regression")
    @DisplayName("Should return an empty list when no recipes match the search query")
    @Test
    public void shouldReturnEmptyListForNonMatchingQuery() {

        String nonMatchingQuery = UUID.randomUUID().toString();

        recipeClient.getRecipes(Map.of("query", nonMatchingQuery))
                .then()
                .statusCode(200)
                .body("content", empty());
    }

    @Tag("demo-failure")
    @DisplayName("Should return 20 recipes per page by default")
    @Test
    public void shouldReturnTwentyRecipesPerPageByDefault() {

        recipeClient.getRecipes()
                .then()
                .statusCode(200)
                .body("pageable.pageSize", is(20));
    }
}