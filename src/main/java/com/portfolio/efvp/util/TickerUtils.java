package com.portfolio.efvp.util;

import com.portfolio.efvp.exception.ValidationException;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Utility methods for validating and normalizing ticker symbols.
 */
public final class TickerUtils {

    private static final Pattern TICKER_PATTERN =
            Pattern.compile("[A-Z0-9.^-]{1,15}");

    private TickerUtils() {
    }

    /**
     * Normalizes a ticker symbol.
     *
     * @param ticker raw ticker
     * @return normalized uppercase ticker
     */
    public static String normalize(String ticker) {

        if (ticker == null || ticker.isBlank()) {
            throw new ValidationException(
                    "Ticker symbol cannot be null or blank."
            );
        }

        String normalized =
                ticker.trim()
                        .toUpperCase(Locale.ROOT);

        if (!TICKER_PATTERN.matcher(normalized).matches()) {
            throw new ValidationException(
                    "Ticker symbol contains invalid characters: "
                    + normalized
            );
        }

        return normalized;
    }
}