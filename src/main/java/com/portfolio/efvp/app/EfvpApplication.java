package com.portfolio.efvp.app;

/**
 * Main entry point for the Enterprise Financial Valuation Platform.
 *
 * @author Matthew
 */
public final class EfvpApplication {

    /**
     * Prevents this utility-style application class from being instantiated.
     */
    private EfvpApplication() {
    }

    /**
     * Starts the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        System.out.println(
                "Enterprise Financial Valuation Platform v0.1.1"
        );
    }
}