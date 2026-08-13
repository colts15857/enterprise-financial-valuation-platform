package com.portfolio.efvp.provider;

import com.fasterxml.jackson.databind.JsonNode;
import com.portfolio.efvp.api.FmpApiClient;
import com.portfolio.efvp.api.TreasuryClient;
import com.portfolio.efvp.exception.ApiException;
import com.portfolio.efvp.exception.ApiResponseException;
import com.portfolio.efvp.model.BalanceSheet;
import com.portfolio.efvp.model.CashFlowStatement;
import com.portfolio.efvp.model.CompanyProfile;
import com.portfolio.efvp.model.EnterpriseValue;
import com.portfolio.efvp.model.IncomeStatement;
import com.portfolio.efvp.model.TreasuryRate;
import com.portfolio.efvp.util.TickerUtils;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Financial-data provider backed by Financial Modeling Prep.
 *
 * <p>This class converts FMP-specific JSON responses into EFVP domain
 * models.</p>
 */
public final class FmpProvider
        implements FinancialDataProvider {

    private final FmpApiClient fmpApiClient;
    private final TreasuryClient treasuryClient;

    /**
     * Creates an FMP-backed financial data provider.
     *
     * @param fmpApiClient FMP company-data client
     * @param treasuryClient Treasury-rate client
     */
    public FmpProvider(
            FmpApiClient fmpApiClient,
            TreasuryClient treasuryClient) {

        if (fmpApiClient == null) {
            throw new IllegalArgumentException(
                    "FmpApiClient cannot be null."
            );
        }

        if (treasuryClient == null) {
            throw new IllegalArgumentException(
                    "TreasuryClient cannot be null."
            );
        }

        this.fmpApiClient = fmpApiClient;
        this.treasuryClient = treasuryClient;
    }

    @Override
    public CompanyProfile getCompanyProfile(
            String ticker) {

        String symbol =
                TickerUtils.normalize(ticker);

        JsonNode root =
                fmpApiClient.getCompanyProfile(symbol);

        JsonNode node =
                firstRecord(
                        root,
                        "company profile",
                        symbol
                );

        return new CompanyProfile(
                symbol,
                requiredText(
                        node,
                        "companyName"
                ),
                requiredDecimal(
                        node,
                        "price"
                ),
                requiredDouble(
                        node,
                        "beta"
                )
        );
    }

    @Override
    public EnterpriseValue getEnterpriseValue(
            String ticker) {

        String symbol =
                TickerUtils.normalize(ticker);

        JsonNode root =
                fmpApiClient.getEnterpriseValues(symbol);

        JsonNode node =
                firstRecord(
                        root,
                        "enterprise values",
                        symbol
                );

        return new EnterpriseValue(
                symbol,
                requiredDecimal(
                        node,
                        "numberOfShares"
                ),
                requiredDecimal(
                        node,
                        "minusCashAndCashEquivalents"
                ),
                requiredDecimal(
                        node,
                        "addTotalDebt"
                )
        );
    }

    @Override
    public CashFlowStatement getCashFlowStatement(
            String ticker) {

        String symbol =
                TickerUtils.normalize(ticker);

        JsonNode root =
                fmpApiClient.getCashFlowStatements(symbol);

        JsonNode node =
                firstRecord(
                        root,
                        "cash-flow statement",
                        symbol
                );

        return new CashFlowStatement(
                symbol,
                requiredDate(
                        node,
                        "date"
                ),
                requiredDecimal(
                        node,
                        "netCashProvidedByOperatingActivities"
                ),
                requiredDecimal(
                        node,
                        "capitalExpenditure"
                )
        );
    }

    @Override
    public IncomeStatement getIncomeStatement(
            String ticker) {

        String symbol =
                TickerUtils.normalize(ticker);

        JsonNode root =
                fmpApiClient.getIncomeStatements(symbol);

        JsonNode node =
                firstRecord(
                        root,
                        "income statement",
                        symbol
                );

        return new IncomeStatement(
                symbol,
                requiredDate(
                        node,
                        "date"
                ),
                requiredDecimal(
                        node,
                        "revenue"
                ),
                requiredDecimal(
                        node,
                        "operatingIncome"
                ),
                requiredDecimal(
                        node,
                        "netIncome"
                ),
                requiredDecimal(
                        node,
                        "epsDiluted"
                )
        );
    }

    @Override
    public BalanceSheet getBalanceSheet(
            String ticker) {

        String symbol =
                TickerUtils.normalize(ticker);

        JsonNode root =
                fmpApiClient.getBalanceSheetStatements(symbol);

        JsonNode node =
                firstRecord(
                        root,
                        "balance sheet",
                        symbol
                );

        return new BalanceSheet(
                symbol,
                requiredDate(
                        node,
                        "date"
                ),
                requiredDecimal(
                        node,
                        "cashAndCashEquivalents"
                ),
                requiredDecimal(
                        node,
                        "totalDebt"
                ),
                requiredDecimal(
                        node,
                        "totalAssets"
                ),
                requiredDecimal(
                        node,
                        "totalLiabilities"
                )
        );
    }

    @Override
    public TreasuryRate getTreasuryRate() {

        return treasuryClient
                .getLatestTenYearRate();
    }

    /**
     * Returns the first record from an FMP array response.
     */
    private JsonNode firstRecord(
            JsonNode root,
            String dataType,
            String ticker) {

        if (root == null
                || !root.isArray()
                || root.isEmpty()) {

            throw new ApiException(
                    "FMP returned no "
                    + dataType
                    + " data for ticker "
                    + ticker
                    + "."
            );
        }

        return root.get(0);
    }

    /**
     * Reads a required text field.
     */
    private String requiredText(
            JsonNode node,
            String fieldName) {

        JsonNode field =
                node.get(fieldName);

        if (field == null
                || field.isNull()
                || field.asText().isBlank()) {

            throw missingField(fieldName);
        }

        return field.asText();
    }

    /**
     * Reads a required BigDecimal field.
     */
    private BigDecimal requiredDecimal(
            JsonNode node,
            String fieldName) {

        JsonNode field =
                node.get(fieldName);

        if (field == null
                || field.isNull()
                || !field.isNumber()) {

            throw missingField(fieldName);
        }

        return field.decimalValue();
    }

    /**
     * Reads a required double field.
     */
    private double requiredDouble(
            JsonNode node,
            String fieldName) {

        JsonNode field =
                node.get(fieldName);

        if (field == null
                || field.isNull()
                || !field.isNumber()) {

            throw missingField(fieldName);
        }

        return field.asDouble();
    }

    /**
     * Reads a required ISO date field.
     */
    private LocalDate requiredDate(
            JsonNode node,
            String fieldName) {

        String text =
                requiredText(
                        node,
                        fieldName
                );

        try {
            return LocalDate.parse(text);

        } catch (RuntimeException ex) {

            throw new ApiResponseException(
                    "Unable to parse FMP date field '"
                    + fieldName
                    + "'.",
                    ex
            );
        }
    }

    /**
     * Creates a standard missing-field exception.
     */
    private ApiResponseException missingField(
            String fieldName) {

        return new ApiResponseException(
                "FMP response is missing required field '"
                + fieldName
                + "'."
        );
    }
}