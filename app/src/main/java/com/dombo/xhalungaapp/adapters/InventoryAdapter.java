/*
package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.models.InventoryItem;
import com.dombo.xhalungaapp.R;
import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.ViewHolder> {
    private List<InventoryItem> inventoryItems;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(InventoryItem item);
        void onEditClick(InventoryItem item);
        void onDeleteClick(InventoryItem item);
    }

    public InventoryAdapter(List<InventoryItem> inventoryItems, OnItemClickListener listener) {
        this.inventoryItems = inventoryItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_inventory, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InventoryItem item = inventoryItems.get(position);
        holder.bind(item, listener);
    }

    @Override
    public int getItemCount() {
        return inventoryItems != null ? inventoryItems.size() : 0;
    }

    public void updateData(List<InventoryItem> newItems) {
        this.inventoryItems = newItems;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private TextView tvItemName, tvCategory, tvQuantity, tvPrice, tvStockStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            tvStockStatus = itemView.findViewById(R.id.tvStockStatus);
        }

        public void bind(final InventoryItem item, final OnItemClickListener listener) {
            tvItemName.setText(item.getName());
            tvCategory.setText(item.getCategory());
            tvQuantity.setText(String.format("%d %s", item.getQuantity(), item.getUnit()));
            tvPrice.setText(String.format("MT %.2f", item.getPrice()));

            if (item.isLowStock()) {
                tvStockStatus.setText("Stock Baixo");
                tvStockStatus.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));
            } else {
                tvStockStatus.setText("Stock Normal");
                tvStockStatus.setTextColor(itemView.getContext().getResources().getColor(android.R.color.holo_green_dark));
            }

            itemView.setOnClickListener(v -> listener.onItemClick(item));
            itemView.findViewById(R.id.btnEdit).setOnClickListener(v -> listener.onEditClick(item));
            itemView.findViewById(R.id.btnDelete).setOnClickListener(v -> listener.onDeleteClick(item));
        }
    }
}


 */

package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.InventoryItem;
import java.util.List;

public class InventoryAdapter extends RecyclerView.Adapter<InventoryAdapter.ViewHolder> {

    private List<InventoryItem> inventoryItems;
    private OnInventoryItemClickListener listener;

    public interface OnInventoryItemClickListener {
        void onItemClick(InventoryItem item);
        void onItemLongClick(InventoryItem item);
    }

    public InventoryAdapter(List<InventoryItem> inventoryItems, OnInventoryItemClickListener listener) {
        this.inventoryItems = inventoryItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_inventory, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        InventoryItem item = inventoryItems.get(position);

        holder.tvItemName.setText(item.getNome());
        holder.tvCategory.setText(item.getCategoria());
        holder.tvQuantity.setText(String.format("%d %s", item.getQuantidade(), item.getUnidadeMedida()));
        holder.tvCost.setText(String.format("Custo: %.2f MT", item.getCustoUnitario()));
        holder.tvTotalValue.setText(String.format("Total: %.2f MT", item.getValorTotal()));

        // Destacar itens com stock baixo
        if (item.getQuantidade() <= item.getQuantidadeMinima()) {
            holder.itemView.setBackgroundColor(holder.itemView.getContext().getColor(android.R.color.holo_red_light));
        } else {
            holder.itemView.setBackgroundColor(holder.itemView.getContext().getColor(android.R.color.transparent));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onItemLongClick(item);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return inventoryItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvCategory, tvQuantity, tvCost, tvTotalValue;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvCost = itemView.findViewById(R.id.tvCost);
            tvTotalValue = itemView.findViewById(R.id.tvTotalValue);
        }
    }
}