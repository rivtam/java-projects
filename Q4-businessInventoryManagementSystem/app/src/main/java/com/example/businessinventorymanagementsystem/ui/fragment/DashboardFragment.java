package com.example.businessinventorymanagementsystem.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.businessinventorymanagementsystem.MainActivity;
import com.example.businessinventorymanagementsystem.R;
import com.example.businessinventorymanagementsystem.data.DatabaseHelper;
import com.example.businessinventorymanagementsystem.model.DashboardMetrics;
import com.example.businessinventorymanagementsystem.ui.adapter.ProductAdapter;
import com.example.businessinventorymanagementsystem.util.CurrencyUtils;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public class DashboardFragment extends Fragment {

    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;
    private ProductAdapter lowStockAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        RecyclerView recyclerView = view.findViewById(R.id.recycler_low_stock);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        lowStockAdapter = new ProductAdapter(preferenceManager, null, false);
        recyclerView.setAdapter(lowStockAdapter);

        MaterialButton inventoryButton = view.findViewById(R.id.button_manage_inventory);
        inventoryButton.setOnClickListener(v -> ((MainActivity) requireActivity()).navigateToInventory());

        loadDashboard(view);
    }

    @Override
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            loadDashboard(view);
        }
    }

    private void loadDashboard(View view) {
        LinearProgressIndicator progressIndicator = view.findViewById(R.id.progress_dashboard);
        progressIndicator.setVisibility(View.VISIBLE);

        DashboardMetrics metrics = databaseHelper.getDashboardMetrics(preferenceManager.getLowStockThreshold());
        ((TextView) view.findViewById(R.id.text_total_products)).setText(String.valueOf(metrics.getTotalProducts()));
        ((TextView) view.findViewById(R.id.text_total_sales)).setText(
                CurrencyUtils.format(preferenceManager.getCurrencySymbol(), metrics.getTotalSales()));
        ((TextView) view.findViewById(R.id.text_inventory_value)).setText(
                CurrencyUtils.format(preferenceManager.getCurrencySymbol(), metrics.getInventoryValue()));
        ((TextView) view.findViewById(R.id.text_low_stock_total)).setText(String.valueOf(metrics.getLowStockCount()));

        lowStockAdapter.submitList(databaseHelper.getLowStockProducts(preferenceManager.getLowStockThreshold()));
        progressIndicator.setVisibility(View.GONE);
    }
}
