/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.text.NumberFormat;
import java.util.Locale;

public class GerenteDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvRestaurantInfo, tvRevenue, tvOrders;
    private Button btnManageStaff, btnManageMenu, btnViewOrders, btnFinancialReports;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gerente_dashboard);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvRestaurantInfo = findViewById(R.id.tvRestaurantInfo);
        tvRevenue = findViewById(R.id.tvRevenue);
        tvOrders = findViewById(R.id.tvOrders);
        btnManageStaff = findViewById(R.id.btnManageStaff);
        btnManageMenu = findViewById(R.id.btnManageMenu);
        btnViewOrders = findViewById(R.id.btnViewOrders);
        btnFinancialReports = findViewById(R.id.btnFinancialReports);

        tvWelcome.setText("Dashboard do Gerente");
    }

    private void setupClickListeners() {
        btnManageStaff.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageStaffActivity.class));
        });

        btnManageMenu.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageMenuActivity.class));
        });

        btnViewOrders.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageOrdersActivity.class));
        });

        btnFinancialReports.setOnClickListener(v -> {
            startActivity(new Intent(this, ReportsActivity.class));
        });
    }

    private void loadDashboardData() {
        // Buscar restaurante do gerente
        String restaurantId = getCurrentUserRestaurantId();
        if (restaurantId != null) {
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(restaurantId);
            if (restaurant != null) {
                tvRestaurantInfo.setText("Gerente: " + restaurant.getName());

                double dailyRevenue = databaseHelper.getTotalRevenue(restaurantId);
                int todayOrders = databaseHelper.getPendingOrdersCount(restaurantId);

                NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "MZ"));
                format.setMaximumFractionDigits(2);

                tvRevenue.setText("Receita Hoje: " + format.format(dailyRevenue));
                tvOrders.setText("Pedidos Hoje: " + todayOrders);
            }
        }
    }

    private String getCurrentUserRestaurantId() {
        // Buscar primeiro restaurante do usuário atual
        java.util.List<com.dombo.xhalungaapp.models.Restaurant> restaurants =
                databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
        if (!restaurants.isEmpty()) {
            return restaurants.get(0).getId();
        }
        return null;
    }
}

 */


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

public class GerenteDashboardActivity extends AppCompatActivity {

    private TextView tvRestaurantName, tvRestaurantStatus, tvTodaySummary, tvRevenue, tvOrders, tvAvgOrderValue, tvPendingOrders;
    private MaterialButton btnManageStaff, btnManageMenu, btnViewOrders, btnInventory, btnFinancialReports, btnSettings;
    private ExtendedFloatingActionButton fabQuickAction;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gerente_dashboard);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupClickListeners();
        setupBottomNavigation();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvRestaurantStatus = findViewById(R.id.tvRestaurantStatus);
        tvTodaySummary = findViewById(R.id.tvTodaySummary);
        tvRevenue = findViewById(R.id.tvRevenue);
        tvOrders = findViewById(R.id.tvOrders);
        tvAvgOrderValue = findViewById(R.id.tvAvgOrderValue);
        tvPendingOrders = findViewById(R.id.tvPendingOrders);

        btnManageStaff = findViewById(R.id.btnManageStaff);
        btnManageMenu = findViewById(R.id.btnManageMenu);
        btnViewOrders = findViewById(R.id.btnViewOrders);
        btnInventory = findViewById(R.id.btnInventory);
        btnFinancialReports = findViewById(R.id.btnFinancialReports);
        btnSettings = findViewById(R.id.btnSettings);

        fabQuickAction = findViewById(R.id.fabQuickAction);
        bottomNavigation = findViewById(R.id.bottomNavigation);
    }

    private void setupClickListeners() {
        btnManageStaff.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageStaffActivity.class));
        });

        btnManageMenu.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageMenuActivity.class));
        });

        btnViewOrders.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageOrdersActivity.class));
        });

        btnInventory.setOnClickListener(v -> {
            startActivity(new Intent(this, InventoryManagementActivity.class));
        });

        btnFinancialReports.setOnClickListener(v -> {
            startActivity(new Intent(this, ReportsActivity.class));
        });

        btnSettings.setOnClickListener(v -> {
            // TODO: Implementar configurações
        });

        fabQuickAction.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageOrdersActivity.class));
        });
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                // Já está na home
                return true;
            } else if (itemId == R.id.navigation_orders) {
                startActivity(new Intent(this, ManageOrdersActivity.class));
                return true;
            } else if (itemId == R.id.navigation_menu) {
                startActivity(new Intent(this, ManageMenuActivity.class));
                return true;
            } else if (itemId == R.id.navigation_reports) {
                startActivity(new Intent(this, ReportsActivity.class));
                return true;
            } else if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void loadDashboardData() {
        // Buscar restaurante do gerente
        String restaurantId = getCurrentUserRestaurantId();
        if (restaurantId != null) {
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(restaurantId);
            if (restaurant != null) {
                tvRestaurantName.setText(restaurant.getName());
                tvRestaurantStatus.setText(restaurant.isOpen() ? "● Aberto" : "● Fechado");

                double dailyRevenue = databaseHelper.getTotalRevenue(restaurantId);
                int todayOrders = databaseHelper.getPendingOrdersCount(restaurantId);
                double avgOrderValue = todayOrders > 0 ? dailyRevenue / todayOrders : 0;
                int pendingOrders = getPendingOrdersCount(restaurantId);

                tvRevenue.setText(String.format("MT %.2f", dailyRevenue));
                tvOrders.setText(String.valueOf(todayOrders));
                tvAvgOrderValue.setText(String.format("MT %.2f", avgOrderValue));
                tvPendingOrders.setText(String.valueOf(pendingOrders));
                tvTodaySummary.setText(String.format("Hoje: %d pedidos • MT %.2f", todayOrders, dailyRevenue));
            }
        }
    }

    private String getCurrentUserRestaurantId() {
        // Buscar primeiro restaurante do usuário atual
        java.util.List<com.dombo.xhalungaapp.models.Restaurant> restaurants =
                databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
        if (!restaurants.isEmpty()) {
            return restaurants.get(0).getId();
        }
        return null;
    }

    private int getPendingOrdersCount(String restaurantId) {
        // TODO: Implementar contagem de pedidos pendentes
        return 3; // Exemplo
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardData();
        bottomNavigation.setSelectedItemId(R.id.navigation_home);
    }
}
