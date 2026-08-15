/**
 * Provides HTTP and external API infrastructure for EFVP.
 *
 * <p>The API layer separates transport concerns from provider and
 * financial-domain logic.</p>
 *
 * <p>{@link com.portfolio.efvp.api.HttpTransport} defines the
 * replaceable network boundary. Production code uses
 * {@link com.portfolio.efvp.api.HttpService}, while automated tests
 * can use deterministic test transports without accessing external
 * networks.</p>
 */
package com.portfolio.efvp.api;