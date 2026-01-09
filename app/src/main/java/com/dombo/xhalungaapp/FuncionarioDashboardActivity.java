/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FuncionarioDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvTodayInfo, tvTasks;
    private Button btnViewOrders, btnTableManagement, btnInventory, btnClockInOut;
    private SessionManager sessionManager;
    private boolean isClockedIn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_funcionario_dashboard);

        sessionManager = new SessionManager(this);
        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvTodayInfo = findViewById(R.id.tvTodayInfo);
        tvTasks = findViewById(R.id.tvTasks);
        btnViewOrders = findViewById(R.id.btnViewOrders);
        btnTableManagement = findViewById(R.id.btnTableManagement);
        btnInventory = findViewById(R.id.btnInventory);
        btnClockInOut = findViewById(R.id.btnClockInOut);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Dashboard Funcionário");
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        tvWelcome.setText("Bem-vindo, " + sessionManager.getNomeCompleto());
        updateClockInOutButton();
    }

    private void setupClickListeners() {
        btnViewOrders.setOnClickListener(v -> {
            // TODO: Implementar ViewOrdersActivity
            android.widget.Toast.makeText(this, "Visualizar Pedidos em desenvolvimento",
                    android.widget.Toast.LENGTH_SHORT).show();
        });

        btnTableManagement.setOnClickListener(v -> {
            // TODO: Implementar TableManagementActivity
            android.widget.Toast.makeText(this, "Gerenciar Mesas em desenvolvimento",
                    android.widget.Toast.LENGTH_SHORT).show();
        });

        btnInventory.setOnClickListener(v -> {
            // TODO: Implementar InventoryActivity
            android.widget.Toast.makeText(this, "Inventário em desenvolvimento",
                    android.widget.Toast.LENGTH_SHORT).show();
        });

        btnClockInOut.setOnClickListener(v -> {
            toggleClockInOut();
        });
    }

    private void toggleClockInOut() {
        isClockedIn = !isClockedIn;
        updateClockInOutButton();

        String message = isClockedIn ? "Ponto registrado - Entrada" : "Ponto registrado - Saída";
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show();

        // TODO: Salvar registro de ponto no banco de dados
    }

    private void updateClockInOutButton() {
        if (isClockedIn) {
            btnClockInOut.setText("Registrar Saída");
            btnClockInOut.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
        } else {
            btnClockInOut.setText("Registrar Entrada");
            btnClockInOut.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
        }
    }

    private void loadDashboardData() {
        String currentDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        int assignedTables = 0;
        int pendingOrders = 0;

        // TODO: Buscar dados reais do banco

        tvTodayInfo.setText("Data: " + currentDate);
        tvTasks.setText("Tarefas Pendentes: " + pendingOrders + " pedidos");
    }
}


 */


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FuncionarioDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvTodayInfo, tvTasks;
    private Button btnViewOrders, btnTableManagement, btnInventory, btnClockInOut;
    private SessionManager sessionManager;
    private boolean isClockedIn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_funcionario_dashboard);

        sessionManager = new SessionManager(this);
        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvTodayInfo = findViewById(R.id.tvTodayInfo);
        tvTasks = findViewById(R.id.tvTasks);
        btnViewOrders = findViewById(R.id.btnViewOrders);
        btnTableManagement = findViewById(R.id.btnTableManagement);
        btnInventory = findViewById(R.id.btnInventory);
        btnClockInOut = findViewById(R.id.btnClockInOut);

        tvWelcome.setText("Bem-vindo, " + sessionManager.getNomeCompleto());
        updateClockInOutButton();
    }

    private void setupClickListeners() {
        btnViewOrders.setOnClickListener(v -> {
            startActivity(new Intent(this, ManageOrdersActivity.class));
        });

        btnTableManagement.setOnClickListener(v -> {
            // TODO: Implementar TableManagementActivity
            android.widget.Toast.makeText(this, "Gerenciar Mesas em desenvolvimento",
                    android.widget.Toast.LENGTH_SHORT).show();
        });

        btnInventory.setOnClickListener(v -> {
            startActivity(new Intent(this, InventoryManagementActivity.class));
        });

        btnClockInOut.setOnClickListener(v -> {
            toggleClockInOut();
        });
    }

    private void toggleClockInOut() {
        isClockedIn = !isClockedIn;
        updateClockInOutButton();

        String message = isClockedIn ? "Ponto registrado - Entrada" : "Ponto registrado - Saída";
        android.widget.Toast.makeText(this, message, android.widget.Toast.LENGTH_SHORT).show();

        // TODO: Salvar registro de ponto no banco de dados
    }

    private void updateClockInOutButton() {
        if (isClockedIn) {
            btnClockInOut.setText("Registrar Saída");
            btnClockInOut.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
        } else {
            btnClockInOut.setText("Registrar Entrada");
            btnClockInOut.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
        }
    }

    private void loadDashboardData() {
        String currentDate = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        int assignedTables = 5; // Simulado
        int pendingOrders = 8; // Simulado

        tvTodayInfo.setText("Data: " + currentDate);
        tvTasks.setText("Tarefas Pendentes: " + pendingOrders + " pedidos, " + assignedTables + " mesas");
    }
}
