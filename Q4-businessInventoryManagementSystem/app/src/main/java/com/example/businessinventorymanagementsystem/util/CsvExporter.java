package com.example.businessinventorymanagementsystem.util;

import android.content.Context;
import android.os.Environment;

import com.example.businessinventorymanagementsystem.model.ReportMetrics;
import com.example.businessinventorymanagementsystem.model.Sale;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class CsvExporter {
    private CsvExporter() {
    }

    public static File exportSalesReport(Context context, String dateRangeLabel, ReportMetrics metrics,
                                         List<Sale> sales) throws IOException {
        File directory = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
        if (directory == null) {
            throw new IOException("Unable to access document directory");
        }
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Unable to create export directory");
        }

        String fileName = "sales_report_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
                .format(new Date()) + ".csv";
        File file = new File(directory, fileName);
        try (FileWriter writer = new FileWriter(file)) {
            writer.append("Business Inventory Report\n");
            writer.append("Range,").append(dateRangeLabel).append("\n");
            writer.append("Sales Total,").append(String.valueOf(metrics.getSalesTotal())).append("\n");
            writer.append("Profit Total,").append(String.valueOf(metrics.getProfitTotal())).append("\n");
            writer.append("Inventory Value,").append(String.valueOf(metrics.getInventoryValue())).append("\n");
            writer.append("Transactions,").append(String.valueOf(metrics.getTransactions())).append("\n\n");
            writer.append("Sale ID,Product,Quantity,Unit Price,Profit,Date\n");
            for (Sale sale : sales) {
                writer.append(String.valueOf(sale.getId())).append(",")
                        .append(escape(sale.getProductName())).append(",")
                        .append(String.valueOf(sale.getQuantity())).append(",")
                        .append(String.valueOf(sale.getUnitPrice())).append(",")
                        .append(String.valueOf(sale.getProfit())).append(",")
                        .append(escape(sale.getSaleDate())).append("\n");
            }
        }
        return file;
    }

    private static String escape(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
