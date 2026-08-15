package com.portfolio.efvp.app;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.HttpService;
import com.portfolio.efvp.provider.FinancialDataProvider;
import com.portfolio.efvp.service.FinancialDataService;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Guards important API integration architecture boundaries.
 */
class ApiArchitectureTest {

    @Test
    void financialDataServiceShouldDependOnProviderAbstraction() {

        Field[] fields =
                FinancialDataService.class
                        .getDeclaredFields();

        assertEquals(
                1,
                fields.length
        );

        assertEquals(
                FinancialDataProvider.class,
                fields[0].getType()
        );
    }

    @Test
    void financialDataServiceShouldNotDependOnFmpClient() {

        assertNoFieldOfType(
                FinancialDataService.class,
                FmpApiClient.class
        );
    }

    @Test
    void financialDataServiceShouldNotDependOnHttpService() {

        assertNoFieldOfType(
                FinancialDataService.class,
                HttpService.class
        );
    }

    @Test
    void financialDataServiceShouldNotDependOnJsonNode() {

        assertNoFieldOfType(
                FinancialDataService.class,
                JsonNode.class
        );
    }

    private void assertNoFieldOfType(
            Class<?> target,
            Class<?> forbiddenType) {

        for (Field field
                : target.getDeclaredFields()) {

            assertFalse(
                    field.getType()
                            .equals(
                                    forbiddenType
                            ),
                    target.getSimpleName()
                            + " must not depend on "
                            + forbiddenType.getSimpleName()
                            + "."
            );
        }
    }
}