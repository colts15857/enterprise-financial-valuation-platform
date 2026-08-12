/**
 * Provides abstractions and implementations for external financial-data
 * providers used by EFVP.
 *
 * <p>The provider layer converts provider-specific responses into EFVP
 * domain models.</p>
 *
 * <p>Application services should depend on
 * {@link com.portfolio.efvp.provider.FinancialDataProvider}
 * rather than directly depending on a specific API client.</p>
 */
package com.portfolio.efvp.provider;