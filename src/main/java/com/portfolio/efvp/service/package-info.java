/**
 * Provides application services that orchestrate EFVP business operations.
 *
 * <p>Services depend on domain abstractions such as
 * {@link com.portfolio.efvp.provider.FinancialDataProvider} rather than
 * external API implementations.</p>
 *
 * <p>Provider-specific HTTP, JSON, authentication, and endpoint details
 * must remain outside this package.</p>
 */
package com.portfolio.efvp.service;