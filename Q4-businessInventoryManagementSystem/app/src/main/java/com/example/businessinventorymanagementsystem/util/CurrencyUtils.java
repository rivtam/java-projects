package com.example.businessinventorymanagementsystem.util;

import java.util.Locale;

public final class CurrencyUtils {
    private CurrencyUtils() {
    }

    public static String format(String currencySymbol, double value) {
        return String.format(Locale.getDefault(), "%s%,.2f", currencySymbol, value);
    }
}
