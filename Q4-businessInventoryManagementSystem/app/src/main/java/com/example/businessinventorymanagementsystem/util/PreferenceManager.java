package com.example.businessinventorymanagementsystem.util;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private static final String PREFS_NAME = "business_inventory_prefs";
    private static final String KEY_CURRENCY_SYMBOL = "currency_symbol";
    private static final String KEY_LOW_STOCK_THRESHOLD = "low_stock_threshold";

    private final SharedPreferences sharedPreferences;

    public PreferenceManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public String getCurrencySymbol() {
        return sharedPreferences.getString(KEY_CURRENCY_SYMBOL, "R");
    }

    public void setCurrencySymbol(String currencySymbol) {
        sharedPreferences.edit().putString(KEY_CURRENCY_SYMBOL, currencySymbol).apply();
    }

    public int getLowStockThreshold() {
        return sharedPreferences.getInt(KEY_LOW_STOCK_THRESHOLD, 5);
    }

    public void setLowStockThreshold(int threshold) {
        sharedPreferences.edit().putInt(KEY_LOW_STOCK_THRESHOLD, threshold).apply();
    }
}
