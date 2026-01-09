package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.Order;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class DeliveryOrdersAdapter extends RecyclerView.Adapter<DeliveryOrdersAdapter.ViewHolder> {

    private List<Order> orders;
    private OnOrderClickListener listener;

    public interface OnOrderClickListener {
        void onOrderClick(Order order);
        void onOrderLongClick(Order order);
    }

    public DeliveryOrdersAdapter(List<Order> orders, OnOrderClickListener listener) {
        this.orders = orders;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_delivery_order, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Order order = orders.get(position);

        holder.tvOrderNumber.setText("Pedido #" + order.getId().substring(0, 8));
        holder.tvOrderStatus.setText(order.getStatus());
        holder.tvOrderTotal.setText(String.format("MT %.2f", order.getTotal()));
        holder.tvOrderDate.setText(new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(order.getDataPedido()));
        holder.tvDeliveryAddress.setText(order.getEnderecoEntrega());

        // Destacar por status
        switch (order.getStatus()) {
            case "PRONTO":
                holder.itemView.setBackgroundColor(holder.itemView.getContext().getColor(android.R.color.holo_green_light));
                break;
            case "SAIU_PARA_ENTREGA":
                holder.itemView.setBackgroundColor(holder.itemView.getContext().getColor(android.R.color.holo_orange_light));
                break;
            case "ENTREGUE":
                holder.itemView.setBackgroundColor(holder.itemView.getContext().getColor(android.R.color.holo_blue_light));
                break;
            default:
                holder.itemView.setBackgroundColor(holder.itemView.getContext().getColor(android.R.color.transparent));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onOrderClick(order);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (listener != null) {
                listener.onOrderLongClick(order);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return orders != null ? orders.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderNumber, tvOrderStatus, tvOrderTotal, tvOrderDate, tvDeliveryAddress;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderNumber = itemView.findViewById(R.id.tvOrderNumber);
            tvOrderStatus = itemView.findViewById(R.id.tvOrderStatus);
            tvOrderTotal = itemView.findViewById(R.id.tvOrderTotal);
            tvOrderDate = itemView.findViewById(R.id.tvOrderDate);
            tvDeliveryAddress = itemView.findViewById(R.id.tvDeliveryAddress);
        }
    }
}
