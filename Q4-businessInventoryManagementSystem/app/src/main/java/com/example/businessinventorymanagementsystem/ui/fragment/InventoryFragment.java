package com.example.businessinventorymanagementsystem.ui.fragment;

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
import com.example.businessinventorymanagementsystem.ui.adapter.ProductAdapter;
import com.example.businessinventorymanagementsystem.util.NotificationHelper;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class InventoryFragment extends Fragment {

    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;
    private ProductAdapter productAdapter;
    private EditText nameInput;
    private EditText priceInput;
    private EditText stockInput;
    private Spinner categorySpinner;
    private TextView formTitle;
    private MaterialButton saveButton;
    private MaterialButton cancelButton;
    private Integer editingProductId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_inventory, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        formTitle = view.findViewById(R.id.text_inventory_form_title);
        nameInput = view.findViewById(R.id.input_product_name);
        priceInput = view.findViewById(R.id.input_product_price);
        stockInput = view.findViewById(R.id.input_product_stock);
        categorySpinner = view.findViewById(R.id.spinner_product_category);
        saveButton = view.findViewById(R.id.button_save_product);
        cancelButton = view.findViewById(R.id.button_cancel_product);

        List<String> categories = Arrays.asList("Electronics", "Furniture", "Stationery", "Breakroom", "General");
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_dropdown_item, categories);
        categorySpinner.setAdapter(categoryAdapter);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_products);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        productAdapter = new ProductAdapter(preferenceManager, new ProductAdapter.ProductActionListener() {
            @Override
            public void onEdit(Product product) {
                bindProductForEdit(product);
            }

            @Override
            public void onDelete(Product product) {
                confirmDeleteProduct(product);
            }
        }, true);
        recyclerView.setAdapter(productAdapter);

        saveButton.setOnClickListener(v -> saveProduct());
        cancelButton.setOnClickListener(v -> clearForm());

        loadProducts(view);
    }

    @Override
    public void onResume() {
        super.onResume();
        View view = getView();
        if (view != null) {
            loadProducts(view);
        }
    }

    private void loadProducts(View view) {
        LinearProgressIndicator progressIndicator = view.findViewById(R.id.progress_inventory);
        progressIndicator.setVisibility(View.VISIBLE);
        productAdapter.submitList(databaseHelper.getAllProducts());
        progressIndicator.setVisibility(View.GONE);
    }

    private void saveProduct() {
        String name = nameInput.getText().toString().trim();
        String priceText = priceInput.getText().toString().trim();
        String stockText = stockInput.getText().toString().trim();
        String category = String.valueOf(categorySpinner.getSelectedItem());

        if (TextUtils.isEmpty(name)) {
            nameInput.setError(getString(R.string.validation_required));
            return;
        }
        if (TextUtils.isEmpty(priceText)) {
            priceInput.setError(getString(R.string.validation_required));
            return;
        }
        if (TextUtils.isEmpty(stockText)) {
            stockInput.setError(getString(R.string.validation_required));
            return;
        }

        double price = Double.parseDouble(priceText);
        int stock = Integer.parseInt(stockText);

        if (editingProductId == null) {
            long id = databaseHelper.addProduct(name, price, stock, category);
            if (id > 0) {
                Toast.makeText(requireContext(), R.string.product_added, Toast.LENGTH_SHORT).show();
            }
        } else {
            databaseHelper.updateProduct(editingProductId, name, price, stock, category);
            Toast.makeText(requireContext(), R.string.product_updated, Toast.LENGTH_SHORT).show();
        }

        if (stock <= preferenceManager.getLowStockThreshold()) {
            NotificationHelper.showLowStockAlert(requireContext(), name, stock);
        }
        clearForm();
        loadProducts(requireView());
    }

    private void bindProductForEdit(Product product) {
        editingProductId = product.getId();
        formTitle.setText(getString(R.string.edit_product_title, product.getName()));
        nameInput.setText(product.getName());
        priceInput.setText(String.format(Locale.getDefault(), "%.2f", product.getPrice()));
        stockInput.setText(String.valueOf(product.getStock()));
        @SuppressWarnings("unchecked")
        ArrayAdapter<String> adapter = (ArrayAdapter<String>) categorySpinner.getAdapter();
        int position = adapter.getPosition(product.getCategory());
        categorySpinner.setSelection(Math.max(position, 0));
        saveButton.setText(R.string.update_product);
        cancelButton.setVisibility(View.VISIBLE);
    }

    private void confirmDeleteProduct(Product product) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.delete_product_title)
                .setMessage(getString(R.string.delete_product_message, product.getName()))
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    databaseHelper.deleteProduct(product.getId());
                    Toast.makeText(requireContext(), R.string.product_deleted, Toast.LENGTH_SHORT).show();
                    if (editingProductId != null && editingProductId == product.getId()) {
                        clearForm();
                    }
                    loadProducts(requireView());
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void clearForm() {
        editingProductId = null;
        formTitle.setText(R.string.add_product_title);
        nameInput.setText("");
        priceInput.setText("");
        stockInput.setText("");
        categorySpinner.setSelection(0);
        saveButton.setText(R.string.save_product);
        cancelButton.setVisibility(View.GONE);
    }
}
