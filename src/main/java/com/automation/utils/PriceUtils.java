package com.automation.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;

public final class PriceUtils {

    private PriceUtils() {

        // Prevent utility class instantiation
    }

    public static BigDecimal parsePrice(
            String priceText) {

        String amount = priceText
                .replace("$", "")
                .replace(",", "")
                .trim();

        return new BigDecimal(amount);
    }

    public static BigDecimal parseSummaryAmount(
            String summaryText) {

        int separator = summaryText.indexOf(":");

        if (separator == -1) {

            throw new IllegalArgumentException(
                    "Invalid summary amount: "
                            + summaryText);
        }

        String amount =
                summaryText.substring(separator + 1);

        return parsePrice(amount);
    }

    public static BigDecimal calculateSubtotal(
            Collection<BigDecimal> prices) {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (BigDecimal price : prices) {

            subtotal = subtotal.add(price);
        }

        return subtotal.setScale(
                2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateTax(
            BigDecimal subtotal,
            BigDecimal taxRate) {

        return subtotal
                .multiply(taxRate)
                .setScale(
                        2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateTotal(
            BigDecimal subtotal,
            BigDecimal tax) {

        return subtotal
                .add(tax)
                .setScale(
                        2, RoundingMode.HALF_UP);
    }
}
