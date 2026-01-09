/*

package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;

public class ClienteDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvOrdersCount, tvFavoriteRestaurants;
    private Button btnViewRestaurants, btnMyOrders, btnMyProfile, btnMakeOrder;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente_dashboard);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupClickListeners();
        loadUserData();
        loadStatistics();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvOrdersCount = findViewById(R.id.tvOrdersCount);
        tvFavoriteRestaurants = findViewById(R.id.tvFavoriteRestaurants);
        btnViewRestaurants = findViewById(R.id.btnViewRestaurants);
        btnMyOrders = findViewById(R.id.btnMyOrders);
        btnMyProfile = findViewById(R.id.btnMyProfile);
        btnMakeOrder = findViewById(R.id.btnMakeOrder);
    }

    private void setupClickListeners() {
        btnViewRestaurants.setOnClickListener(v -> {
            startActivity(new Intent(this, RestaurantsActivity.class));
        });

        btnMyOrders.setOnClickListener(v -> {
            startActivity(new Intent(this, MyOrdersActivity.class));
        });

        btnMyProfile.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
        });

        btnMakeOrder.setOnClickListener(v -> {
            startActivity(new Intent(this, MakeOrderActivity.class));
        });
    }

    private void loadUserData() {
        String welcomeMessage = "Bem-vindo, " + sessionManager.getNome() + "!";
        tvWelcome.setText(welcomeMessage);
    }

    private void loadStatistics() {
        // Carregar estatísticas do usuário
        int ordersCount = databaseHelper.getUserOrdersCount(sessionManager.getUserId());
        int favoritesCount = 0; // TODO: Implementar sistema de favoritos

        tvOrdersCount.setText(String.valueOf(ordersCount));
        tvFavoriteRestaurants.setText(String.valueOf(favoritesCount));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Atualizar estatísticas quando retornar à tela
        loadStatistics();
    }
}


 */


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ClienteDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvOrdersCount, tvFavoritesCount;
    private Button btnOrderNow, btnTrackOrder, btnViewHistory, btnFavorites;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private BottomNavigationView bottomNavigation;
    private FloatingActionButton fabNewOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente_dashboard);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupClickListeners();
        setupBottomNavigation();
        loadUserData();
        loadStatistics();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvOrdersCount = findViewById(R.id.tvOrdersCount);
        tvFavoritesCount = findViewById(R.id.tvFavoritesCount);

        btnOrderNow = findViewById(R.id.btnOrderNow);
        btnTrackOrder = findViewById(R.id.btnTrackOrder);
        btnViewHistory = findViewById(R.id.btnViewHistory);
        btnFavorites = findViewById(R.id.btnFavorites);

        bottomNavigation = findViewById(R.id.bottomNavigation);
        fabNewOrder = findViewById(R.id.fabNewOrder);
    }

    private void setupClickListeners() {
        btnOrderNow.setOnClickListener(v -> {
            startActivity(new Intent(this, RestaurantsActivity.class));
        });

        btnTrackOrder.setOnClickListener(v -> {
            startActivity(new Intent(this, OrderTrackingActivity.class));
        });

        btnViewHistory.setOnClickListener(v -> {
            startActivity(new Intent(this, MyOrdersActivity.class));
        });

        btnFavorites.setOnClickListener(v -> {
            // TODO: Implementar tela de favoritos
            startActivity(new Intent(this, RestaurantsActivity.class));
        });

        fabNewOrder.setOnClickListener(v -> {
            startActivity(new Intent(this, RestaurantsActivity.class));
        });
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                // Já está na home
                return true;
            } else if (itemId == R.id.navigation_orders) {
                startActivity(new Intent(this, MyOrdersActivity.class));
                return true;
            } else if (itemId == R.id.navigation_restaurants) {
                startActivity(new Intent(this, RestaurantsActivity.class));
                return true;
            } else if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void loadUserData() {
        String welcomeMessage = "Olá, " + sessionManager.getNome() + "!";
        tvWelcome.setText(welcomeMessage);
    }

    private void loadStatistics() {
        // Carregar estatísticas do usuário
        int ordersCount = databaseHelper.getUserOrdersCount(sessionManager.getUserId());
        int favoritesCount = 0; // TODO: Implementar sistema de favoritos

        tvOrdersCount.setText(String.valueOf(ordersCount));
        tvFavoritesCount.setText(String.valueOf(favoritesCount));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Atualizar estatísticas quando retornar à tela
        loadStatistics();
        // Garantir que a home está selecionada
        bottomNavigation.setSelectedItemId(R.id.navigation_home);
    }
}
