package com.portfolio.efvp.provider;

import com.portfolio.efvp.model.BalanceSheet;
import com.portfolio.efvp.model.CashFlowStatement;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.model.EnterpriseValue;
import com.portfolio.efvp.model.IncomeStatement;
import com.portfolio.efvp.model.TreasuryRate;

/**
 * Abstraction for financial-data providers used by EFVP.
 *
 * <p>Application and valuation services depend on this interface rather
 * than directly depending on a specific provider such as Financial
 * Modeling Prep.</p>
 */
public interface FinancialDataProvider {

    /**
     * Retrieves a company profile.
     *
     * @param ticker stock ticker
     * @return company profile
     */
    CompanyProfile getCompanyProfile(String ticker);

    /**
     * Retrieves current enterprise-value and capital-structure data.
     *
     * @param ticker stock ticker
     * @return enterprise-value information
     */
    EnterpriseValue getEnterpriseValue(String ticker);

    /**
     * Retrieves the latest cash-flow statement.
     *
     * @param ticker stock ticker
     * @return latest cash-flow statement
     */
    CashFlowStatement getCashFlowStatement(String ticker);

    /**
     * Retrieves the latest income statement.
     *
     * @param ticker stock ticker
     * @return latest income statement
     */
    IncomeStatement getIncomeStatement(String ticker);

    /**
     * Retrieves the latest balance sheet.
     *
     * @param ticker stock ticker
     * @return latest balance sheet
     */
    BalanceSheet getBalanceSheet(String ticker);

    /**
     * Retrieves the latest available 10-year Treasury rate.
     *
     * @return Treasury rate
     */
    TreasuryRate getTreasuryRate();
}