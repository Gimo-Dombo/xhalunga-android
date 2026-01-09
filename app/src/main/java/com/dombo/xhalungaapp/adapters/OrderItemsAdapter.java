package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.OrderItem;
import java.util.List;

public class OrderItemsAdapter extends RecyclerView.Adapter<OrderItemsAdapter.ViewHolder> {

    private List<OrderItem> orderItems;

    public OrderItemsAdapter(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        OrderItem item = orderItems.get(position);

        holder.tvProductName.setText(item.getProdutoNome());
        holder.tvQuantity.setText(String.valueOf(item.getQuantidade()));
        holder.tvUnitPrice.setText(String.format("MT %.2f", item.getPrecoUnitario()));
        holder.tvSubtotal.setText(String.format("MT %.2f", item.getSubtotal()));

        if (item.getObservacoes() != null && !item.getObservacoes().isEmpty()) {
            holder.tvObservations.setText("Obs: " + item.getObservacoes());
            holder.tvObservations.setVisibility(View.VISIBLE);
        } else {
            holder.tvObservations.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return orderItems != null ? orderItems.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvProductName, tvQuantity, tvUnitPrice, tvSubtotal, tvObservations;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            tvUnitPrice = itemView.findViewById(R.id.tvUnitPrice);
            tvSubtotal = itemView.findViewById(R.id.tvSubtotal);
            tvObservations = itemView.findViewById(R.id.tvObservations);
        }
    }
}