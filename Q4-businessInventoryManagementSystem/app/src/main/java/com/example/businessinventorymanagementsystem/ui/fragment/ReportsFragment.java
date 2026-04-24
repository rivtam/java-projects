package com.example.businessinventorymanagementsystem.ui.fragment;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.businessinventorymanagementsystem.R;
import com.example.businessinventorymanagementsystem.data.DatabaseHelper;
import com.example.businessinventorymanagementsystem.model.ReportMetrics;
import com.example.businessinventorymanagementsystem.model.Sale;
import com.example.businessinventorymanagementsystem.ui.adapter.SaleAdapter;
import com.example.businessinventorymanagementsystem.util.CsvExporter;
import com.example.businessinventorymanagementsystem.util.CurrencyUtils;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class ReportsFragment extends Fragment {

    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;
    private SaleAdapter reportSalesAdapter;
    private TextView startDateInput;
    private TextView endDateInput;
    private TextView salesTotalText;
    private TextView profitTotalText;
    private TextView inventoryValueText;
    private TextView transactionsText;
    private TextView marginText;
    private LinearProgressIndicator salesIndicator;
    private LinearProgressIndicator profitIndicator;
    private List<Sale> currentSales;
    private ReportMetrics currentMetrics;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_reports, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        startDateInput = view.findViewById(R.id.input_report_start_date);
        endDateInput = view.findViewById(R.id.input_report_end_date);
        salesTotalText = view.findViewById(R.id.text_report_sales_total);
        profitTotalText = view.findViewById(R.id.text_report_profit_total);
        inventoryValueText = view.findViewById(R.id.text_report_inventory_value);
        transactionsText = view.findViewById(R.id.text_report_transactions);
        marginText = view.findViewById(R.id.text_report_margin);
        salesIndicator = view.findViewById(R.id.progress_sales_visual);
        profitIndicator = view.findViewById(R.id.progress_profit_visual);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_report_sales);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        reportSalesAdapter = new SaleAdapter(preferenceManager, null, false);
        recyclerView.setAdapter(reportSalesAdapter);

        startDateInput.setOnClickListener(v -> openDatePicker(startDateInput));
        endDateInput.setOnClickListener(v -> openDatePicker(endDateInput));

        view.findViewById(R.id.button_daily_report).setOnClickListener(v -> applyQuickRange(1));
        view.findViewById(R.id.button_weekly_report).setOnClickListener(v -> applyQuickRange(7));
        view.findViewById(R.id.button_refresh_reports).setOnClickListener(v -> loadReports());
        view.findViewById(R.id.button_export_csv).setOnClickListener(v -> exportCsv());
        view.findViewById(R.id.button_preferences).setOnClickListener(v -> showPreferencesDialog());

        applyQuickRange(7);
    }

    @Override
    public void onResume() {
        super.onResume();
        if (startDateInput != null && endDateInput != null) {
            loadReports();
        }
    }

    private void applyQuickRange(int days) {
        Calendar end = Calendar.getInstance();
        Calendar start = Calendar.getInstance();
        start.add(Calendar.DAY_OF_YEAR, -(days - 1));
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        startDateInput.setText(formatter.format(start.getTime()));
        endDateInput.setText(formatter.format(end.getTime()));
        loadReports();
    }

    private void loadReports() {
        String startDate = startDateInput.getText().toString().trim();
        String endDate = endDateInput.getText().toString().trim();
        if (TextUtils.isEmpty(startDate) || TextUtils.isEmpty(endDate)) {
            Toast.makeText(requireContext(), R.string.validation_choose_date, Toast.LENGTH_SHORT).show();
            return;
        }

        LinearProgressIndicator loading = requireView().findViewById(R.id.progress_reports);
        loading.setVisibility(View.VISIBLE);

        currentSales = databaseHelper.getSalesBetweenDates(startDate, endDate);
        currentMetrics = databaseHelper.getReportMetrics(startDate, endDate);
        String symbol = preferenceManager.getCurrencySymbol();

        salesTotalText.setText(CurrencyUtils.format(symbol, currentMetrics.getSalesTotal()));
        profitTotalText.setText(CurrencyUtils.format(symbol, currentMetrics.getProfitTotal()));
        inventoryValueText.setText(CurrencyUtils.format(symbol, currentMetrics.getInventoryValue()));
        transactionsText.setText(String.valueOf(currentMetrics.getTransactions()));
        marginText.setText(getString(R.string.margin_value, currentMetrics.getProfitMarginPercent()));

        int salesProgress = currentMetrics.getInventoryValue() <= 0 ? 0 :
                (int) Math.min(100, (currentMetrics.getSalesTotal() / currentMetrics.getInventoryValue()) * 100);
        int profitProgress = (int) Math.min(100, currentMetrics.getProfitMarginPercent());
        salesIndicator.setProgress(salesProgress);
        profitIndicator.setProgress(profitProgress);
        reportSalesAdapter.submitList(currentSales);
        loading.setVisibility(View.GONE);
    }

    private void exportCsv() {
        if (currentMetrics == null || currentSales == null) {
            loadReports();
        }
        try {
            File file = CsvExporter.exportSalesReport(
                    requireContext(),
                    startDateInput.getText() + " to " + endDateInput.getText(),
                    currentMetrics,
                    currentSales
            );
            Toast.makeText(requireContext(),
                    getString(R.string.csv_export_success, file.getAbsolutePath()),
                    Toast.LENGTH_LONG).show();
        } catch (IOException e) {
            Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void showPreferencesDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_preferences, null);
        EditText currencyInput = dialogView.findViewById(R.id.input_currency_symbol);
        EditText thresholdInput = dialogView.findViewById(R.id.input_low_stock_threshold);
        currencyInput.setText(preferenceManager.getCurrencySymbol());
        thresholdInput.setText(String.valueOf(preferenceManager.getLowStockThreshold()));

        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.preferences_title)
                .setView(dialogView)
                .setPositiveButton(R.string.save_preferences, (dialog, which) -> {
                    String currency = currencyInput.getText().toString().trim();
                    String threshold = thresholdInput.getText().toString().trim();
                    if (!TextUtils.isEmpty(currency)) {
                        preferenceManager.setCurrencySymbol(currency);
                    }
                    if (!TextUtils.isEmpty(threshold)) {
                        preferenceManager.setLowStockThreshold(Integer.parseInt(threshold));
                    }
                    loadReports();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void openDatePicker(TextView target) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, dayOfMonth);
            target.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(selected.getTime()));
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }
}
