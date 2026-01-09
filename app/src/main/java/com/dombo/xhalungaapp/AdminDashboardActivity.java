/*
package com.dombo.xhalungaapp;


import android.os.Bundle;
import android.widget.TextView;

public class AdminDashboardActivity extends BaseDashboardActivity {

    private TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvWelcome.setText("Bem-vindo, Administrador!");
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

import android.widget.Toast;

public class AdminDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvStatsUsers, tvStatsRestaurants;
    private Button btnManageUsers, btnManageRestaurants, btnSystemSettings, btnViewReports;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvStatsUsers = findViewById(R.id.tvStatsUsers);
        tvStatsRestaurants = findViewById(R.id.tvStatsRestaurants);
        btnManageUsers = findViewById(R.id.btnManageUsers);
        btnManageRestaurants = findViewById(R.id.btnManageRestaurants);
        btnSystemSettings = findViewById(R.id.btnSystemSettings);
        btnViewReports = findViewById(R.id.btnViewReports);

        tvWelcome.setText("Bem-vindo, " + sessionManager.getNomeCompleto());
    }

    private void setupClickListeners() {
        btnManageUsers.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageUsersActivity.class));
        });

        btnManageRestaurants.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageRestaurantsActivity.class));
        });

        btnSystemSettings.setOnClickListener(v -> {
            Toast.makeText(this, "Configurações do Sistema em desenvolvimento",
                    Toast.LENGTH_SHORT).show();
        });

        btnViewReports.setOnClickListener(v -> {
            startActivity(new Intent(this, ReportsActivity.class));
        });
    }

    private void loadDashboardData() {
        int totalUsers = databaseHelper.getUsersCount();
        int totalRestaurants = databaseHelper.getRestaurantsCount();

        tvStatsUsers.setText("Usuários: " + totalUsers);
        tvStatsRestaurants.setText("Restaurantes: " + totalRestaurants);
    }
}
