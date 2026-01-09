/*
package com.dombo.xhalungaapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.R;
import com.dombo.xhalungaapp.models.Restaurant;
import java.util.List;

public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.RestaurantViewHolder> {

    private List<Restaurant> restaurantList;
    private OnRestaurantClickListener listener;

    public interface OnRestaurantClickListener {
        void onRestaurantClick(Restaurant restaurant);
        void onFavoriteClick(Restaurant restaurant, boolean isFavorite);
    }

    public RestaurantAdapter(List<Restaurant> restaurantList, OnRestaurantClickListener listener) {
        this.restaurantList = restaurantList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public RestaurantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_restaurant, parent, false);
        return new RestaurantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RestaurantViewHolder holder, int position) {
        Restaurant restaurant = restaurantList.get(position);
        holder.bind(restaurant, listener);
    }

    @Override
    public int getItemCount() {
        return restaurantList.size();
    }

    public void updateRestaurants(List<Restaurant> restaurants) {
        this.restaurantList = restaurants;
        notifyDataSetChanged();
    }

    static class RestaurantViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivRestaurant;
        private TextView tvRestaurantName;
        private TextView tvRestaurantCategory;
        private TextView tvRestaurantAddress;
        private TextView tvRestaurantRating;
        private TextView tvRestaurantStatus;
        private ImageButton btnFavorite;

        public RestaurantViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRestaurant = itemView.findViewById(R.id.ivRestaurant);
            tvRestaurantName = itemView.findViewById(R.id.tvRestaurantName);
            tvRestaurantCategory = itemView.findViewById(R.id.tvRestaurantCategory);
            tvRestaurantAddress = itemView.findViewById(R.id.tvRestaurantAddress);
            tvRestaurantRating = itemView.findViewById(R.id.tvRestaurantRating);
            tvRestaurantStatus = itemView.findViewById(R.id.tvRestaurantStatus);
            btnFavorite = itemView.findViewById(R.id.btnFavorite);
        }

        public void bind(Restaurant restaurant, OnRestaurantClickListener listener) {
            tvRestaurantName.setText(restaurant.getName());
            tvRestaurantCategory.setText(restaurant.getCategory());
            tvRestaurantAddress.setText(restaurant.getAddress());
            tvRestaurantRating.setText(String.valueOf(restaurant.getRating()));

            // Set status
            if (restaurant.isOpen()) {
                tvRestaurantStatus.setText("Aberto");
                tvRestaurantStatus.setBackgroundResource(R.drawable.bg_status_open);
            } else {
                tvRestaurantStatus.setText("Fechado");
                tvRestaurantStatus.setBackgroundResource(R.drawable.bg_status_closed);
            }

            // TODO: Load restaurant image using Glide/Picasso
            // Glide.with(itemView.getContext()).load(restaurant.getImageUrl()).into(ivRestaurant);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onRestaurantClick(restaurant);
                }
            });

            btnFavorite.setOnClickListener(v -> {
                // TODO: Implement favorite logic
                if (listener != null) {
                    // This would toggle the favorite state
                    listener.onFavoriteClick(restaurant, true);
                }
            });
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
import com.dombo.xhalungaapp.models.Restaurant;
import java.util.List;

public class RestaurantAdapter extends RecyclerView.Adapter<RestaurantAdapter.ViewHolder> {

    private List<Restaurant> restaurants;
    private OnRestaurantClickListener listener;

    public interface OnRestaurantClickListener {
        void onRestaurantClick(Restaurant restaurant);
    }

    public RestaurantAdapter(List<Restaurant> restaurants, OnRestaurantClickListener listener) {
        this.restaurants = restaurants;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_restaurant, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Restaurant restaurant = restaurants.get(position);

        // Substitua as linhas 154-158 por:
        holder.tvRestaurantName.setText(restaurant.getNome());
        holder.tvRestaurantCategory.setText(restaurant.getCategoria());
        holder.tvRestaurantAddress.setText(restaurant.getEndereco());
        holder.tvRestaurantStatus.setText(restaurant.isOpen() ? "Aberto" : "Fechado");

        // TODO: Carregar imagem do restaurante

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onRestaurantClick(restaurant);
            }
        });
    }

    @Override
    public int getItemCount() {
        return restaurants.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public ImageView ivRestaurant;
        public TextView tvRestaurantName;
        public TextView tvRestaurantCategory;
        public TextView tvRestaurantAddress;
        public TextView tvRestaurantRating;
        public TextView tvRestaurantStatus;

        public ViewHolder(View view) {
            super(view);
            ivRestaurant = view.findViewById(R.id.ivRestaurant);
            tvRestaurantName = view.findViewById(R.id.tvRestaurantName);
            tvRestaurantCategory = view.findViewById(R.id.tvRestaurantCategory);
            tvRestaurantAddress = view.findViewById(R.id.tvRestaurantAddress);
            tvRestaurantRating = view.findViewById(R.id.tvRestaurantRating);
            tvRestaurantStatus = view.findViewById(R.id.tvRestaurantStatus);
        }
    }
}
