package com.example.businessinventorymanagementsystem.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.businessinventorymanagementsystem.R;
import com.example.businessinventorymanagementsystem.data.DatabaseHelper;
import com.example.businessinventorymanagementsystem.model.Product;
import com.example.businessinventorymanagementsystem.ui.adapter.ProductAdapter;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Arrays;

public class InventoryFragment extends Fragment {

    private DatabaseHelper databaseHelper;
    private PreferenceManager preferenceManager;
    private ProductAdapter productAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_inventory, container, false);

        databaseHelper = new DatabaseHelper(requireContext());
        preferenceManager = new PreferenceManager(requireContext());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        productAdapter = new ProductAdapter(preferenceManager, new ProductAdapter.ProductActionListener() {
            @Override
            public void onEdit(Product product) {
                showProductDialog(product);
            }

            @Override
            public void onDelete(Product product) {
                confirmDelete(product);
            }
        }, true);
        recyclerView.setAdapter(productAdapter);

        FloatingActionButton fab = view.findViewById(R.id.fabAddProduct);
        fab.setOnClickListener(v -> showProductDialog(null));

        loadProducts();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        productAdapter.submitList(databaseHelper.getAllProducts());
    }

    private void showProductDialog(Product product) {
        View dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_product, null);

        EditText nameInput = dialogView.findViewById(R.id.editProductName);
        EditText priceInput = dialogView.findViewById(R.id.editProductPrice);
        EditText stockInput = dialogView.findViewById(R.id.editProductStock);
        Spinner categorySpinner = dialogView.findViewById(R.id.spinnerCategory);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item,
                Arrays.asList("Electronics", "Furniture", "Stationery", "General"));
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        if (product != null) {
            nameInput.setText(product.getName());
            priceInput.setText(String.valueOf(product.getPrice()));
            stockInput.setText(String.valueOf(product.getStock()));
            int position = adapter.getPosition(product.getCategory());
            categorySpinner.setSelection(position >= 0 ? position : 0);
        }

        new AlertDialog.Builder(requireContext())
                .setTitle(product == null ? "Add Product" : "Edit Product")
                .setView(dialogView)
                .setPositiveButton("Save", (dialog, which) -> {
                    String name = nameInput.getText().toString().trim();
                    String priceText = priceInput.getText().toString().trim();
                    String stockText = stockInput.getText().toString().trim();
                    String category = categorySpinner.getSelectedItem().toString();

                    if (name.isEmpty() || priceText.isEmpty() || stockText.isEmpty()) {
                        Toast.makeText(requireContext(), "All fields required", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double price = Double.parseDouble(priceText);
                    int stock = Integer.parseInt(stockText);

                    if (product == null) {
                        databaseHelper.addProduct(name, price, stock, category);
                        Toast.makeText(requireContext(), "Product added", Toast.LENGTH_SHORT).show();
                    } else {
                        databaseHelper.updateProduct(product.getId(), name, price, stock, category);
                        Toast.makeText(requireContext(), "Product updated", Toast.LENGTH_SHORT).show();
                    }

                    loadProducts();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void confirmDelete(Product product) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Product")
                .setMessage("Delete " + product.getName() + "?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseHelper.deleteProduct(product.getId());
                    Toast.makeText(requireContext(), "Product deleted", Toast.LENGTH_SHORT).show();
                    loadProducts();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
