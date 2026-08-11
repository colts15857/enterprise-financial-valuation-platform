package com.portfolio.efvp.api;

/**
 * Stable FMP endpoint identifiers used by EFVP.
 */
public enum FmpEndpoint {

    PROFILE("profile"),

    ENTERPRISE_VALUES(
            "enterprise-values"
    ),

    CASH_FLOW_STATEMENT(
            "cash-flow-statement"
    ),

    INCOME_STATEMENT(
            "income-statement"
    ),

    BALANCE_SHEET_STATEMENT(
            "balance-sheet-statement"
    );

    private final String path;

    FmpEndpoint(
            String path) {

        this.path = path;
    }

    /**
     * Returns the stable FMP endpoint path.
     *
     * @return endpoint path
     */
    public String path() {
        return path;
    }
}