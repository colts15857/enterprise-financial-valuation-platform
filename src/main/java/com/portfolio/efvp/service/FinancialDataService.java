package com.portfolio.efvp.service;

import com.portfolio.efvp.model.BalanceSheet;
import com.portfolio.efvp.model.CashFlowStatement;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.model.EnterpriseValue;
import com.portfolio.efvp.model.IncomeStatement;
import com.portfolio.efvp.model.TreasuryRate;
import com.portfolio.efvp.provider.FinancialDataProvider;

/**
 * Application service for retrieving financial data.
 *
 * <p>This service depends only on the provider abstraction and contains
 * no knowledge of HTTP, JSON, API credentials, or specific external
 * financial-data vendors.</p>
 */
public final class FinancialDataService {

    private final FinancialDataProvider provider;

    /**
     * Creates a financial-data service.
     *
     * @param provider financial-data provider
     */
    public FinancialDataService(
            FinancialDataProvider provider) {

        if (provider == null) {
            throw new IllegalArgumentException(
                    "FinancialDataProvider cannot be null."
            );
        }

        this.provider = provider;
    }

    public CompanyProfile getCompanyProfile(
            String ticker) {

        return provider.getCompanyProfile(
                ticker
        );
    }

    public EnterpriseValue getEnterpriseValue(
            String ticker) {

        return provider.getEnterpriseValue(
                ticker
        );
    }

    public CashFlowStatement getCashFlowStatement(
            String ticker) {

        return provider.getCashFlowStatement(
                ticker
        );
    }

    public IncomeStatement getIncomeStatement(
            String ticker) {

        return provider.getIncomeStatement(
                ticker
        );
    }

    public BalanceSheet getBalanceSheet(
            String ticker) {

        return provider.getBalanceSheet(
                ticker
        );
    }

    public TreasuryRate getTreasuryRate() {

        return provider.getTreasuryRate();
    }
}