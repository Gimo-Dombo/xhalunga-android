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
import com.dombo.xhalungaapp.models.MenuItem;
import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.ViewHolder> {

    private List<MenuItem> menuItems;
    private OnMenuItemClickListener listener;

    public interface OnMenuItemClickListener {
        void onMenuItemClick(MenuItem menuItem);
        void onAddToCartClick(MenuItem menuItem);
    }

    public MenuAdapter(List<MenuItem> menuItems, OnMenuItemClickListener listener) {
        this.menuItems = menuItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MenuItem menuItem = menuItems.get(position);

        holder.tvItemName.setText(menuItem.getNome());
        holder.tvItemDescription.setText(menuItem.getDescricao());
        holder.tvItemPrice.setText(String.format("%.2f MT", menuItem.getPreco()));

        if (menuItem.getTempoPreparo() > 0) {
            holder.tvPreparationTime.setText(menuItem.getTempoPreparo() + " min");
        } else {
            holder.tvPreparationTime.setText("15 min"); // Valor padrão
        }

        holder.btnAddToCart.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAddToCartClick(menuItem);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMenuItemClick(menuItem);
            }
        });
    }

    @Override
    public int getItemCount() {
        return menuItems.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView tvItemName;
        public TextView tvItemDescription;
        public TextView tvItemPrice;
        public TextView tvPreparationTime;
        public Button btnAddToCart;

        public ViewHolder(View view) {
            super(view);
            tvItemName = view.findViewById(R.id.tvItemName);
            tvItemDescription = view.findViewById(R.id.tvItemDescription);
            tvItemPrice = view.findViewById(R.id.tvItemPrice);
            tvPreparationTime = view.findViewById(R.id.tvPreparationTime);
            btnAddToCart = view.findViewById(R.id.btnAddToCart);
        }
    }
}

 */



package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.MenuItem;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.ViewHolder> {

    private List<MenuItem> menuItems;
    private OnMenuItemClickListener listener;

    public interface OnMenuItemClickListener {
        void onMenuItemClick(MenuItem menuItem);
        void onAddToCartClick(MenuItem menuItem);
    }

    public MenuAdapter(List<MenuItem> menuItems, OnMenuItemClickListener listener) {
        this.menuItems = menuItems;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_menu, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MenuItem menuItem = menuItems.get(position);

        holder.tvItemName.setText(menuItem.getNome());
        holder.tvItemDescription.setText(menuItem.getDescricao());
        holder.tvItemPrice.setText(String.format("MT %.2f", menuItem.getPreco()));

        // Tempo de preparo
        if (menuItem.getTempoPreparo() > 0) {
            holder.tvPreparationTime.setText(menuItem.getTempoPreparo() + " min");
        } else {
            holder.tvPreparationTime.setText("15 min");
        }

        // Disponibilidade
        if (!menuItem.isDisponivel()) {
            holder.btnAddToCart.setEnabled(false);
            holder.btnAddToCart.setText("Indisponível");
            holder.cardItem.setAlpha(0.6f);
        } else {
            holder.btnAddToCart.setEnabled(true);
            holder.btnAddToCart.setText("Adicionar");
            holder.cardItem.setAlpha(1.0f);
        }

        // TODO: Carregar imagem do item
        // Glide.with(holder.itemView.getContext())
        //     .load(menuItem.getImagemUrl())
        //     .into(holder.ivItemImage);

        holder.btnAddToCart.setOnClickListener(v -> {
            if (listener != null && menuItem.isDisponivel()) {
                listener.onAddToCartClick(menuItem);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMenuItemClick(menuItem);
            }
        });
    }

    @Override
    public int getItemCount() {
        return menuItems.size();
    }

    public void updateMenuItems(List<MenuItem> newMenuItems) {
        this.menuItems = newMenuItems;
        notifyDataSetChanged();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public MaterialCardView cardItem;
        public ImageView ivItemImage;
        public TextView tvItemName;
        public TextView tvItemDescription;
        public TextView tvItemPrice;
        public TextView tvPreparationTime;
        public MaterialButton btnAddToCart;

        public ViewHolder(View view) {
            super(view);
            cardItem = view.findViewById(R.id.cardItem);
            ivItemImage = view.findViewById(R.id.ivItemImage);
            tvItemName = view.findViewById(R.id.tvItemName);
            tvItemDescription = view.findViewById(R.id.tvItemDescription);
            tvItemPrice = view.findViewById(R.id.tvItemPrice);
            tvPreparationTime = view.findViewById(R.id.tvPreparationTime);
            btnAddToCart = view.findViewById(R.id.btnAddToCart);
        }
    }
}
