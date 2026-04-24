package com.example.businessinventorymanagementsystem.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.businessinventorymanagementsystem.R;
import com.example.businessinventorymanagementsystem.model.Sale;
import com.example.businessinventorymanagementsystem.util.CurrencyUtils;
import com.example.businessinventorymanagementsystem.util.PreferenceManager;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class SaleAdapter extends RecyclerView.Adapter<SaleAdapter.SaleViewHolder> {
    public interface SaleActionListener {
        void onEdit(Sale sale);
        void onDelete(Sale sale);
    }

    private final PreferenceManager preferenceManager;
    private final SaleActionListener listener;
    private final boolean showActions;
    private List<Sale> sales = new ArrayList<>();

    public SaleAdapter(PreferenceManager preferenceManager, SaleActionListener listener, boolean showActions) {
        this.preferenceManager = preferenceManager;
        this.listener = listener;
        this.showActions = showActions;
    }

    public void submitList(List<Sale> sales) {
        this.sales = sales;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SaleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sale, parent, false);
        return new SaleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SaleViewHolder holder, int position) {
        Sale sale = sales.get(position);
        holder.productText.setText(sale.getProductName());
        holder.dateText.setText(sale.getSaleDate());
        holder.quantityText.setText(holder.itemView.getContext().getString(R.string.quantity_count, sale.getQuantity()));
        holder.totalText.setText(CurrencyUtils.format(preferenceManager.getCurrencySymbol(), sale.getTotalValue()));
        holder.profitText.setText(holder.itemView.getContext().getString(
                R.string.profit_value,
                CurrencyUtils.format(preferenceManager.getCurrencySymbol(), sale.getProfit())
        ));
        holder.editButton.setVisibility(showActions ? View.VISIBLE : View.GONE);
        holder.deleteButton.setVisibility(showActions ? View.VISIBLE : View.GONE);
        holder.editButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEdit(sale);
            }
        });
        holder.deleteButton.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(sale);
            }
        });
    }

    @Override
    public int getItemCount() {
        return sales.size();
    }

    static class SaleViewHolder extends RecyclerView.ViewHolder {
        final TextView productText;
        final TextView dateText;
        final TextView quantityText;
        final TextView totalText;
        final TextView profitText;
        final MaterialButton editButton;
        final MaterialButton deleteButton;

        SaleViewHolder(@NonNull View itemView) {
            super(itemView);
            productText = itemView.findViewById(R.id.text_sale_product);
            dateText = itemView.findViewById(R.id.text_sale_date);
            quantityText = itemView.findViewById(R.id.text_sale_quantity);
            totalText = itemView.findViewById(R.id.text_sale_total);
            profitText = itemView.findViewById(R.id.text_sale_profit);
            editButton = itemView.findViewById(R.id.button_edit_sale);
            deleteButton = itemView.findViewById(R.id.button_delete_sale);
        }
    }
}
