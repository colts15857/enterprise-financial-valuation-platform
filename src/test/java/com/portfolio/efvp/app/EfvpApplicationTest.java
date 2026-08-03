package com.portfolio.efvp.app;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

/**
 * Basic startup test for the application entry point.
 */
class EfvpApplicationTest {

    @Test
    void mainShouldRunWithoutThrowingAnException() {
        assertDoesNotThrow(() ->
                EfvpApplication.main(new String[0])
        );
    }
}