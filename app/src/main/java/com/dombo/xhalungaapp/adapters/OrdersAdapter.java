package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.Order;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.ViewHolder> {

    private List<Order> orders;
    private OnOrderClickListener orderClickListener;
    private OnReorderClickListener reorderClickListener;
    private OnRateOrderClickListener rateOrderClickListener;

    public interface OnOrderClickListener {
        void onOrderClick(Order order);
    }

    public interface OnReorderClickListener {
        void onReorderClick(Order order);
    }

    public interface OnRateOrderClickListener {
        void onRateOrderClick(Order order);
    }

    public OrdersAdapter(List<Order> orders, OnOrderClickListener orderClickListener,
                         OnReorderClickListener reorderClickListener) {
        this.orders = orders;
        this.orderClickListener = orderClickListener;
        this.reorderClickListener = reorderClickListener;
    }

    public OrdersAdapter(List<Order> orders, OnOrderClickListener orderClickListener,
                         OnReorderClickListener reorderClickListener,
                         OnRateOrderClickListener rateOrderClickListener) {
        this.orders = orders;
        this.orderClickListener = orderClickListener;
        this.reorderClickListener = reorderClickListener;
        this.rateOrderClickListener = rateOrderClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_order, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Order order = orders.get(position);

        // Configurar dados básicos do pedido
        holder.tvOrderNumber.setText("Pedido #" + formatOrderId(order.getId()));
        holder.tvOrderDate.setText(formatOrderDate(order.getDataPedido()));
        holder.tvOrderTotal.setText(formatOrderTotal(order.getTotal()));
        holder.tvOrderStatus.setText(getStatusText(order.getStatus()));

        // Configurar cor e background baseado no status
        holder.tvOrderStatus.setBackgroundResource(getStatusBackground(order.getStatus()));
        holder.tvOrderStatus.setTextColor(holder.itemView.getContext().getColor(getStatusTextColor(order.getStatus())));

        // Configurar nome do restaurante
        setupRestaurantInfo(holder, order);

        // Configurar botões de ação baseados no status
        setupActionButtons(holder, order);

        // Configurar clique no card
        setupCardClickListener(holder, order);

        // Configurar informações adicionais
        setupAdditionalInfo(holder, order);
    }

    private String formatOrderId(String orderId) {
        if (orderId != null && orderId.length() >= 8) {
            return orderId.substring(0, 8).toUpperCase();
        }
        return orderId != null ? orderId.toUpperCase() : "00000000";
    }

    private String formatOrderDate(java.util.Date date) {
        if (date == null) {
            return "--/--/---- --:--";
        }
        return new SimpleDateFormat("dd/MM/yyyy 'às' HH:mm", Locale.getDefault()).format(date);
    }

    private String formatOrderTotal(Double total) {
        if (total == null) {
            return "MT 0,00";
        }
        return String.format(Locale.getDefault(), "MT %.2f", total).replace('.', ',');
    }

    private void setupRestaurantInfo(ViewHolder holder, Order order) {
        if (order.getRestauranteId() != null && !order.getRestauranteId().isEmpty()) {
            // TODO: Buscar nome do restaurante do banco de dados ou cache
            String restaurantId = order.getRestauranteId();
            String displayId = restaurantId.length() > 6 ? restaurantId.substring(0, 6) : restaurantId;
            holder.tvRestaurantName.setText("Restaurante #" + displayId.toUpperCase());
            holder.tvRestaurantName.setVisibility(View.VISIBLE);
        } else {
            holder.tvRestaurantName.setVisibility(View.GONE);
        }
    }

    private void setupActionButtons(ViewHolder holder, Order order) {
        String status = order.getStatus();

        // Resetar visibilidade de todos os botões
        holder.btnTrackOrder.setVisibility(View.GONE);
        holder.btnReorder.setVisibility(View.GONE);
        holder.btnRateOrder.setVisibility(View.GONE);
        holder.btnCancelOrder.setVisibility(View.GONE);

        switch (status) {
            case "PENDENTE":
                holder.btnTrackOrder.setVisibility(View.VISIBLE);
                holder.btnCancelOrder.setVisibility(View.VISIBLE);
                break;

            case "CONFIRMADO":
            case "PREPARANDO":
            case "PRONTO":
            case "SAIU_PARA_ENTREGA":
                holder.btnTrackOrder.setVisibility(View.VISIBLE);
                break;

            case "ENTREGUE":
                holder.btnReorder.setVisibility(View.VISIBLE);
                holder.btnRateOrder.setVisibility(View.VISIBLE);
                break;

            case "CANCELADO":
                holder.btnReorder.setVisibility(View.VISIBLE);
                break;
        }

        // Configurar listeners dos botões
        holder.btnTrackOrder.setOnClickListener(v -> {
            if (orderClickListener != null) {
                orderClickListener.onOrderClick(order);
            }
        });

        holder.btnReorder.setOnClickListener(v -> {
            if (reorderClickListener != null) {
                reorderClickListener.onReorderClick(order);
            }
        });

        holder.btnRateOrder.setOnClickListener(v -> {
            if (rateOrderClickListener != null) {
                rateOrderClickListener.onRateOrderClick(order);
            }
        });

        holder.btnCancelOrder.setOnClickListener(v -> {
            // TODO: Implementar cancelamento de pedido
            // Mostrar diálogo de confirmação antes de cancelar
        });
    }

    private void setupCardClickListener(ViewHolder holder, Order order) {
        holder.cardOrder.setOnClickListener(v -> {
            if (orderClickListener != null) {
                orderClickListener.onOrderClick(order);
            }
        });

        // Clique longo para ações adicionais
        holder.cardOrder.setOnLongClickListener(v -> {
            // TODO: Implementar menu de contexto para ações rápidas
            return true;
        });
    }

    /*
    private void setupAdditionalInfo(ViewHolder holder, Order order) {
        // Configurar informações adicionais se disponíveis
        if (order.getItensCount() != null && order.getItensCount() > 0) {
            holder.tvItemsCount.setText(order.getItensCount() + " itens");
            holder.tvItemsCount.setVisibility(View.VISIBLE);
        } else {
            holder.tvItemsCount.setVisibility(View.GONE);
        }

        // Mostrar estimativa de tempo para pedidos ativos
        if (isActiveOrder(order.getStatus()) && order.getTempoEstimado() != null) {
            holder.tvEstimatedTime.setText("Entrega em ~" + order.getTempoEstimado() + " min");
            holder.tvEstimatedTime.setVisibility(View.VISIBLE);
        } else {
            holder.tvEstimatedTime.setVisibility(View.GONE);
        }
    }
    */


    private void setupAdditionalInfo(ViewHolder holder, Order order) {
        // Configurar informações adicionais se disponíveis
        if (order.getItensCount() != null && order.getItensCount() > 0) {
            holder.tvItemsCount.setText(order.getItensCount() + " itens");
            holder.tvItemsCount.setVisibility(View.VISIBLE);
        } else {
            holder.tvItemsCount.setVisibility(View.GONE);
        }

        // CORREÇÃO: Remover a verificação de null para tempoEstimado (é int primitivo)
        if (isActiveOrder(order.getStatus())) {
            holder.tvEstimatedTime.setText("Entrega em ~" + order.getTempoEstimado() + " min");
            holder.tvEstimatedTime.setVisibility(View.VISIBLE);
        } else {
            holder.tvEstimatedTime.setVisibility(View.GONE);
        }
    }


    private boolean isActiveOrder(String status) {
        return !status.equals("ENTREGUE") && !status.equals("CANCELADO");
    }

    private String getStatusText(String status) {
        if (status == null) return "Desconhecido";

        switch (status.toUpperCase()) {
            case "PENDENTE": return "Pendente";
            case "CONFIRMADO": return "Confirmado";
            case "PREPARANDO": return "Preparando";
            case "PRONTO": return "Pronto para Entrega";
            case "SAIU_PARA_ENTREGA": return "Saiu para Entrega";
            case "ENTREGUE": return "Entregue";
            case "CANCELADO": return "Cancelado";
            default: return status;
        }
    }

    private int getStatusBackground(String status) {
        if (status == null) return R.drawable.bg_status_pending;

        switch (status.toUpperCase()) {
            case "PENDENTE": return R.drawable.bg_status_pending;
            case "CONFIRMADO": return R.drawable.bg_status_confirmed;
            case "PREPARANDO": return R.drawable.bg_status_preparing;
            case "PRONTO": return R.drawable.bg_status_ready;
            case "SAIU_PARA_ENTREGA": return R.drawable.bg_status_delivering;
            case "ENTREGUE": return R.drawable.bg_status_delivered;
            case "CANCELADO": return R.drawable.bg_status_cancelled;
            default: return R.drawable.bg_status_pending;
        }
    }

    private int getStatusTextColor(String status) {
        if (status == null) return R.color.white;

        switch (status.toUpperCase()) {
            case "PENDENTE":
            case "CONFIRMADO":
            case "PREPARANDO":
            case "PRONTO":
            case "SAIU_PARA_ENTREGA":
            case "ENTREGUE":
            case "CANCELADO":
                return R.color.white;
            default:
                return R.color.white;
        }
    }

    @Override
    public int getItemCount() {
        return orders != null ? orders.size() : 0;
    }

    public void updateOrders(List<Order> newOrders) {
        this.orders = newOrders;
        notifyDataSetChanged();
    }

    public void addOrder(Order order) {
        if (this.orders != null) {
            this.orders.add(0, order); // Adiciona no início para pedidos mais recentes
            notifyItemInserted(0);
        }
    }

    public void removeOrder(String orderId) {
        if (this.orders != null) {
            for (int i = 0; i < orders.size(); i++) {
                if (orders.get(i).getId().equals(orderId)) {
                    orders.remove(i);
                    notifyItemRemoved(i);
                    break;
                }
            }
        }
    }

    public void updateOrderStatus(String orderId, String newStatus) {
        if (this.orders != null) {
            for (int i = 0; i < orders.size(); i++) {
                Order order = orders.get(i);
                if (order.getId().equals(orderId)) {
                    order.setStatus(newStatus);
                    notifyItemChanged(i);
                    break;
                }
            }
        }
    }

    public void clearOrders() {
        if (this.orders != null) {
            int size = orders.size();
            orders.clear();
            notifyItemRangeRemoved(0, size);
        }
    }

    public List<Order> getOrders() {
        return orders;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public MaterialCardView cardOrder;
        public TextView tvOrderNumber;
        public TextView tvOrderDate;
        public TextView tvOrderTotal;
        public TextView tvOrderStatus;
        public TextView tvRestaurantName;
        public TextView tvItemsCount;
        public TextView tvEstimatedTime;
        public MaterialButton btnTrackOrder;
        public MaterialButton btnReorder;
        public MaterialButton btnRateOrder;
        public MaterialButton btnCancelOrder;

        public ViewHolder(View view) {
            super(view);
            cardOrder = view.findViewById(R.id.cardOrder);
            tvOrderNumber = view.findViewById(R.id.tvOrderNumber);
            tvOrderDate = view.findViewById(R.id.tvOrderDate);
            tvOrderTotal = view.findViewById(R.id.tvOrderTotal);
            tvOrderStatus = view.findViewById(R.id.tvOrderStatus);
            tvRestaurantName = view.findViewById(R.id.tvRestaurantName);
            tvItemsCount = view.findViewById(R.id.tvItemsCount);
            tvEstimatedTime = view.findViewById(R.id.tvEstimatedTime);
            btnTrackOrder = view.findViewById(R.id.btnTrackOrder);
            btnReorder = view.findViewById(R.id.btnReorder);
            btnRateOrder = view.findViewById(R.id.btnRateOrder);
            btnCancelOrder = view.findViewById(R.id.btnCancelOrder);
        }
    }
}
