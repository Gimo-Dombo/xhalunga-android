/*
package com.dombo.xhalungaapp;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;

public class ProprietarioDashboardActivity extends BaseDashboardActivity {

    private TextView tvWelcome, tvRestaurantCount, tvRevenue;
    private Button btnAddRestaurant, btnManageRestaurants, btnViewReports;
    private List<Restaurant> myRestaurants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proprietario_dashboard);

        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvRestaurantCount = findViewById(R.id.tvRestaurantCount);
        tvRevenue = findViewById(R.id.tvRevenue);
        btnAddRestaurant = findViewById(R.id.btnAddRestaurant);
        btnManageRestaurants = findViewById(R.id.btnManageRestaurants);
        btnViewReports = findViewById(R.id.btnViewReports);

        myRestaurants = new ArrayList<>();
        tvWelcome.setText("Dashboard do Proprietário");
    }

    private void setupClickListeners() {
        btnAddRestaurant.setOnClickListener(v -> {
            startActivity(new Intent(this, AddRestaurantActivity.class));
        });

        btnManageRestaurants.setOnClickListener(v -> {
            Intent intent = new Intent(this, ManageRestaurantsActivity.class);
            startActivity(intent);
        });

        btnViewReports.setOnClickListener(v -> {
            Toast.makeText(this, "Relatórios em desenvolvimento", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadDashboardData() {
        // Simular dados do dashboard
        int restaurantCount = 3; // Buscar do banco de dados
        double revenue = 15250.75; // Buscar do banco de dados

        tvRestaurantCount.setText("Restaurantes: " + restaurantCount);
        tvRevenue.setText("Receita Mensal: " + revenue + " MT");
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
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ProprietarioDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvRestaurantCount, tvRevenue;
    private Button btnAddRestaurant, btnManageRestaurants, btnViewReports;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proprietario_dashboard);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvRestaurantCount = findViewById(R.id.tvRestaurantCount);
        tvRevenue = findViewById(R.id.tvRevenue);
        btnAddRestaurant = findViewById(R.id.btnAddRestaurant);
        btnManageRestaurants = findViewById(R.id.btnManageRestaurants);
        btnViewReports = findViewById(R.id.btnViewReports);

        tvWelcome.setText("Dashboard do Proprietário");
    }

    private void setupClickListeners() {
        btnAddRestaurant.setOnClickListener(v -> {
            startActivity(new Intent(this, AddRestaurantActivity.class));
        });

        btnManageRestaurants.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageRestaurantsActivity.class));
        });

        btnViewReports.setOnClickListener(v -> {
            startActivity(new Intent(this, ReportsActivity.class));
        });
    }

    private void loadDashboardData() {
        List<com.dombo.xhalungaapp.models.Restaurant> restaurants =
                databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());

        int restaurantCount = restaurants.size();
        double totalRevenue = calculateTotalRevenue(restaurants);

        tvRestaurantCount.setText("Restaurantes: " + restaurantCount);

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("pt", "MZ"));
        format.setMaximumFractionDigits(2);
        tvRevenue.setText("Receita: " + format.format(totalRevenue));
    }

    private double calculateTotalRevenue(List<com.dombo.xhalungaapp.models.Restaurant> restaurants) {
        double total = 0;
        for (com.dombo.xhalungaapp.models.Restaurant restaurant : restaurants) {
            total += databaseHelper.getTotalRevenue(restaurant.getId());
        }
        return total;
    }
}
