/*

package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<Object> cartItems;

    public CartAdapter(List<Object> cartItems) {
        this.cartItems = cartItems;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // TODO: Substituir por modelo real de item do carrinho
        holder.tvItemName.setText("Item " + (position + 1));
        holder.tvItemPrice.setText("350.00 MT");
        holder.tvQuantity.setText("1");
        holder.tvSubtotal.setText("350.00 MT");

        holder.btnIncrease.setOnClickListener(v -> {
            // TODO: Implementar aumento de quantidade
        });

        holder.btnDecrease.setOnClickListener(v -> {
            // TODO: Implementar diminuição de quantidade
        });

        holder.btnRemove.setOnClickListener(v -> {
            // TODO: Implementar remoção do item
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvItemName, tvItemPrice, tvQuantity, tvSubtotal;
        public Button btnIncrease, btnDecrease, btnRemove;

        public ViewHolder(View view) {
            super(view);
            tvItemName = view.findViewById(R.id.tvItemName);
            tvItemPrice = view.findViewById(R.id.tvItemPrice);
            tvQuantity = view.findViewById(R.id.tvQuantity);
            tvSubtotal = view.findViewById(R.id.tvSubtotal);
            btnIncrease = view.findViewById(R.id.btnIncrease);
            btnDecrease = view.findViewById(R.id.btnDecrease);
            btnRemove = view.findViewById(R.id.btnRemove);
        }
    }
}


 */



package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.OrderItem;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private List<OrderItem> cartItems;
    private OnCartItemClickListener listener;

    public interface OnCartItemClickListener {
        void onQuantityChanged(int position, int newQuantity);
        void onItemRemoved(int position);
    }

    public CartAdapter(List<OrderItem> cartItems) {
        this.cartItems = cartItems;
    }

    public void setOnCartItemClickListener(OnCartItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cart, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        OrderItem item = cartItems.get(position);

        holder.tvProductName.setText(item.getProdutoNome());
        holder.tvProductPrice.setText(String.format("MT %.2f", item.getPrecoUnitario()));
        holder.tvQuantity.setText(String.valueOf(item.getQuantidade()));
        holder.tvSubtotal.setText(String.format("MT %.2f", item.getSubtotal()));

        // Observações
        if (item.getObservacoes() != null && !item.getObservacoes().isEmpty()) {
            holder.tvObservations.setText("Obs: " + item.getObservacoes());
            holder.tvObservations.setVisibility(View.VISIBLE);
        } else {
            holder.tvObservations.setVisibility(View.GONE);
        }

        // Controles de quantidade
        holder.btnIncrease.setOnClickListener(v -> {
            int newQuantity = item.getQuantidade() + 1;
            if (listener != null) {
                listener.onQuantityChanged(position, newQuantity);
            }
        });

        holder.btnDecrease.setOnClickListener(v -> {
            int newQuantity = item.getQuantidade() - 1;
            if (newQuantity > 0) {
                if (listener != null) {
                    listener.onQuantityChanged(position, newQuantity);
                }
            } else {
                // Remover item se quantidade for zero
                if (listener != null) {
                    listener.onItemRemoved(position);
                }
            }
        });

        holder.btnRemove.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemRemoved(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return cartItems.size();
    }

    public void updateCartItems(List<OrderItem> newCartItems) {
        this.cartItems = newCartItems;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public MaterialCardView cardItem;
        public TextView tvProductName;
        public TextView tvProductPrice;
        public TextView tvQuantity;
        public TextView tvSubtotal;
        public TextView tvObservations;
        public ImageButton btnIncrease;
        public ImageButton btnDecrease;
        public ImageButton btnRemove;

        public ViewHolder(View view) {
            super(view);
            cardItem = view.findViewById(R.id.cardItem);
            tvProductName = view.findViewById(R.id.tvProductName);
            tvProductPrice = view.findViewById(R.id.tvProductPrice);
            tvQuantity = view.findViewById(R.id.tvQuantity);
            tvSubtotal = view.findViewById(R.id.tvSubtotal);
            tvObservations = view.findViewById(R.id.tvObservations);
            btnIncrease = view.findViewById(R.id.btnIncrease);
            btnDecrease = view.findViewById(R.id.btnDecrease);
            btnRemove = view.findViewById(R.id.btnRemove);
        }
    }
}