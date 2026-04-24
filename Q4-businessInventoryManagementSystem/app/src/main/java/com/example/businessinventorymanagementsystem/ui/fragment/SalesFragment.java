package com.example.businessinventorymanagementsystem.ui.fragment;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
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
import com.example.businessinventorymanagementsystem.model.Product;
import com.example.businessinventorymanagementsystem.model.Sale;
import com.example.businessinventorymanagementsystem.ui.adapter.SaleAdapter;
import com.example.businessinventorymanagementsystem.util.NotificationHelper;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class SalesFragment extends Fragment {

    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;
    private SaleAdapter saleAdapter;
    private List<Product> products = new ArrayList<>();
    private Spinner productSpinner;
    private EditText quantityInput;
    private TextView dateInput;
    private TextView formTitle;
    private MaterialButton saveButton;
    private MaterialButton cancelButton;
    private Integer editingSaleId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sales, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        formTitle = view.findViewById(R.id.text_sales_form_title);
        productSpinner = view.findViewById(R.id.spinner_sale_product);
        quantityInput = view.findViewById(R.id.input_sale_quantity);
        dateInput = view.findViewById(R.id.input_sale_date);
        saveButton = view.findViewById(R.id.button_save_sale);
        cancelButton = view.findViewById(R.id.button_cancel_sale);

        dateInput.setOnClickListener(v -> openDatePicker(dateInput));
        dateInput.setText(currentDate());

        RecyclerView recyclerView = view.findViewById(R.id.recycler_sales);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        saleAdapter = new SaleAdapter(preferenceManager, new SaleAdapter.SaleActionListener() {
            @Override
            public void onEdit(Sale sale) {
                bindSaleForEdit(sale);
            }

            @Override
            public void onDelete(Sale sale) {
                confirmDeleteSale(sale);
            }
        }, true);
        recyclerView.setAdapter(saleAdapter);

        saveButton.setOnClickListener(v -> confirmSaveSale());
        cancelButton.setOnClickListener(v -> clearForm());

        loadScreen(view);
    }

    @Override
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            loadScreen(view);
        }
    }

    private void loadScreen(View view) {
        LinearProgressIndicator progressIndicator = view.findViewById(R.id.progress_sales);
        progressIndicator.setVisibility(View.VISIBLE);
        products = databaseHelper.getAllProducts();
        ArrayAdapter<String> productAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, getProductNames(products));
        productSpinner.setAdapter(productAdapter);
        saleAdapter.submitList(databaseHelper.getAllSales());
        progressIndicator.setVisibility(View.GONE);
    }

    private List<String> getProductNames(List<Product> productList) {
        List<String> names = new ArrayList<>();
        for (Product product : productList) {
            names.add(product.getName() + " (" + product.getStock() + ")");
        }
        return names;
    }

    private void confirmSaveSale() {
        if (products.isEmpty()) {
            Toast.makeText(requireContext(), R.string.no_products_available, Toast.LENGTH_SHORT).show();
            return;
        }
        new AlertDialog.Builder(requireContext())
                .setTitle(editingSaleId == null ? R.string.record_sale_title : R.string.update_sale_title)
                .setMessage(R.string.confirm_sale_message)
                .setPositiveButton(R.string.confirm, (dialog, which) -> saveSale())
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void saveSale() {
        String quantityText = quantityInput.getText().toString().trim();
        String saleDate = dateInput.getText().toString().trim();

        if (TextUtils.isEmpty(quantityText)) {
            quantityInput.setError(getString(R.string.validation_required));
            return;
        }
        if (TextUtils.isEmpty(saleDate)) {
            Toast.makeText(requireContext(), R.string.validation_choose_date, Toast.LENGTH_SHORT).show();
            return;
        }

        Product selectedProduct = products.get(productSpinner.getSelectedItemPosition());
        int quantity = Integer.parseInt(quantityText);
        boolean success;
        if (editingSaleId == null) {
            success = databaseHelper.addSale(selectedProduct.getId(), quantity, saleDate) > 0;
        } else {
            success = databaseHelper.updateSale(editingSaleId, selectedProduct.getId(), quantity, saleDate);
        }

        if (!success) {
            Toast.makeText(requireContext(), R.string.insufficient_stock, Toast.LENGTH_SHORT).show();
            return;
        }

        Product refreshed = databaseHelper.getProductById(selectedProduct.getId());
        if (refreshed != null && refreshed.getStock() <= preferenceManager.getLowStockThreshold()) {
            NotificationHelper.showLowStockAlert(requireContext(), refreshed.getName(), refreshed.getStock());
        }

        Toast.makeText(requireContext(),
                editingSaleId == null ? R.string.sale_recorded : R.string.sale_updated,
                Toast.LENGTH_SHORT).show();
        clearForm();
        loadScreen(requireView());
    }

    private void bindSaleForEdit(Sale sale) {
        editingSaleId = sale.getId();
        formTitle.setText(getString(R.string.edit_sale_title, sale.getProductName()));
        quantityInput.setText(String.valueOf(sale.getQuantity()));
        dateInput.setText(sale.getSaleDate());
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == sale.getProductId()) {
                productSpinner.setSelection(i);
                break;
            }
        }
        saveButton.setText(R.string.update_sale);
        cancelButton.setVisibility(View.VISIBLE);
    }

    private void confirmDeleteSale(Sale sale) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.delete_sale_title)
                .setMessage(getString(R.string.delete_sale_message, sale.getProductName()))
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    if (databaseHelper.deleteSale(sale.getId())) {
                        Toast.makeText(requireContext(), R.string.sale_deleted, Toast.LENGTH_SHORT).show();
                        if (editingSaleId != null && editingSaleId == sale.getId()) {
                            clearForm();
                        }
                        loadScreen(requireView());
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void clearForm() {
        editingSaleId = null;
        formTitle.setText(R.string.record_sale_header);
        quantityInput.setText("");
        dateInput.setText(currentDate());
        if (!products.isEmpty()) {
            productSpinner.setSelection(0);
        }
        saveButton.setText(R.string.save_sale);
        cancelButton.setVisibility(View.GONE);
    }

    private void openDatePicker(TextView target) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(requireContext(), (view, year, month, dayOfMonth) -> {
            Calendar selected = Calendar.getInstance();
            selected.set(year, month, dayOfMonth);
            target.setText(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(selected.getTime()));
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    private String currentDate() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());
    }
}
