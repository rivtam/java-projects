package com.example.businessinventorymanagementsystem.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.businessinventorymanagementsystem.R;
import com.example.businessinventorymanagementsystem.model.Product;
import com.example.businessinventorymanagementsystem.util.CurrencyUtils;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
    public interface ProductActionListener {
        void onEdit(Product product);
        void onDelete(Product product);
    }

    private final ProductActionListener listener;
    private final PreferenceManager preferenceManager;
    private final boolean showActions;
    private List<Product> products = new ArrayList<>();

    public ProductAdapter(PreferenceManager preferenceManager, ProductActionListener listener, boolean showActions) {
        this.preferenceManager = preferenceManager;
        this.listener = listener;
        this.showActions = showActions;
    }

    public void submitList(List<Product> products) {
        this.products = products;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = products.get(position);
        holder.nameText.setText(product.getName());
        holder.categoryText.setText(product.getCategory());
        holder.priceText.setText(CurrencyUtils.format(preferenceManager.getCurrencySymbol(), product.getPrice()));
        holder.stockText.setText(holder.itemView.getContext().getString(R.string.stock_count, product.getStock()));
        holder.editButton.setVisibility(showActions ? View.VISIBLE : View.GONE);
        holder.deleteButton.setVisibility(showActions ? View.VISIBLE : View.GONE);
        holder.editButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(product);
            }
        });
        holder.deleteButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(product);
            }
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        final TextView nameText;
        final TextView categoryText;
        final TextView priceText;
        final TextView stockText;
        final MaterialButton editButton;
        final MaterialButton deleteButton;

        ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.text_product_name);
            categoryText = itemView.findViewById(R.id.text_product_category);
            priceText = itemView.findViewById(R.id.text_product_price);
            stockText = itemView.findViewById(R.id.text_product_stock);
            editButton = itemView.findViewById(R.id.button_edit_product);
            deleteButton = itemView.findViewById(R.id.button_delete_product);
        }
    }
}
