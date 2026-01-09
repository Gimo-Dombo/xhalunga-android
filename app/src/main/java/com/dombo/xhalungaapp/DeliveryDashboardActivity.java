/*

package com.dombo.xhalungaapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.List;

public class DeliveryDashboardActivity extends AppCompatActivity {

    private TextView tvWelcome, tvAvailableOrders, tvMyDeliveries, tvEarnings;
    private Button btnAvailableOrders, btnMyDeliveries, btnEarnings, btnProfile;
    private LinearLayout layoutOrders;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private String deliveryPersonId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_dashboard);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);
        deliveryPersonId = sessionManager.getUserId();

        initializeComponents();
        setupClickListeners();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvWelcome = findViewById(R.id.tvWelcome);
        tvAvailableOrders = findViewById(R.id.tvAvailableOrders);
        tvMyDeliveries = findViewById(R.id.tvMyDeliveries);
        tvEarnings = findViewById(R.id.tvEarnings);
        btnAvailableOrders = findViewById(R.id.btnAvailableOrders);
        btnMyDeliveries = findViewById(R.id.btnMyDeliveries);
        btnEarnings = findViewById(R.id.btnEarnings);
        btnProfile = findViewById(R.id.btnProfile);
        layoutOrders = findViewById(R.id.layoutOrders);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                if (getSupportActionBar() != null) {
                    getSupportActionBar().setTitle("Dashboard do Entregador");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Mensagem de boas-vindas
        String userName = sessionManager.getUserName();
        tvWelcome.setText("Olá, " + (userName != null ? userName : "Entregador"));
    }

    private void setupClickListeners() {
        btnAvailableOrders.setOnClickListener(v -> showAvailableOrders());
        btnMyDeliveries.setOnClickListener(v -> showMyDeliveries());
        btnEarnings.setOnClickListener(v -> showEarnings());
        btnProfile.setOnClickListener(v -> showProfile());
    }

    private void loadDashboardData() {
        // Carregar estatísticas
        int availableOrdersCount = getAvailableOrdersCount();
        int myDeliveriesCount = getMyDeliveriesCount();
        double totalEarnings = calculateTotalEarnings();

        tvAvailableOrders.setText(String.valueOf(availableOrdersCount));
        tvMyDeliveries.setText(String.valueOf(myDeliveriesCount));
        tvEarnings.setText(String.format("MT %.2f", totalEarnings));

        // Mostrar pedidos disponíveis por padrão
        showAvailableOrders();
    }

    private int getAvailableOrdersCount() {
        List<Order> availableOrders = databaseHelper.getOrdersByStatus("PRONTO");
        return availableOrders != null ? availableOrders.size() : 0;
    }

    private int getMyDeliveriesCount() {
        List<Order> myOrders = databaseHelper.getOrdersByDeliveryPerson(deliveryPersonId);
        return myOrders != null ? myOrders.size() : 0;
    }

    private double calculateTotalEarnings() {
        List<Order> deliveredOrders = databaseHelper.getOrdersByDeliveryPersonAndStatus(deliveryPersonId, "ENTREGUE");
        double earnings = 0;
        if (deliveredOrders != null) {
            for (Order order : deliveredOrders) {
                earnings += 100.0; // Taxa fixa por entrega
            }
        }
        return earnings;
    }

    private void showAvailableOrders() {
        layoutOrders.removeAllViews();
        List<Order> availableOrders = databaseHelper.getOrdersByStatus("PRONTO");

        if (availableOrders != null && !availableOrders.isEmpty()) {
            for (Order order : availableOrders) {
                View orderView = createOrderView(order, true);
                layoutOrders.addView(orderView);
            }
        } else {
            showEmptyState("Nenhum pedido disponível no momento");
        }
    }

    private void showMyDeliveries() {
        layoutOrders.removeAllViews();
        List<Order> myOrders = databaseHelper.getOrdersByDeliveryPerson(deliveryPersonId);

        if (myOrders != null && !myOrders.isEmpty()) {
            for (Order order : myOrders) {
                View orderView = createOrderView(order, false);
                layoutOrders.addView(orderView);
            }
        } else {
            showEmptyState("Você não tem entregas em andamento");
        }
    }

    private View createOrderView(Order order, boolean isAvailable) {
        LinearLayout orderLayout = new LinearLayout(this);
        orderLayout.setOrientation(LinearLayout.VERTICAL);
        orderLayout.setPadding(32, 24, 32, 24);
        orderLayout.setBackgroundResource(android.R.drawable.btn_default);
        orderLayout.setClickable(true);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 16);
        orderLayout.setLayoutParams(params);

        // Layout para cabeçalho (número do pedido e status)
        LinearLayout headerLayout = new LinearLayout(this);
        headerLayout.setOrientation(LinearLayout.HORIZONTAL);
        headerLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        // Número do pedido
        TextView tvOrderNumber = new TextView(this);
        String orderId = order.getId() != null ? order.getId() : "N/A";
        String shortOrderId = orderId.length() > 8 ? orderId.substring(0, 8) : orderId;
        tvOrderNumber.setText("Pedido #" + shortOrderId);
        tvOrderNumber.setTextSize(18);
        tvOrderNumber.setTypeface(null, Typeface.BOLD);
        tvOrderNumber.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1f
        ));

        // Status
        TextView tvStatus = new TextView(this);
        tvStatus.setText(getStatusText(order.getStatus()));
        tvStatus.setTextSize(14);
        tvStatus.setPadding(16, 4, 16, 4);
        tvStatus.setBackgroundResource(getStatusBackground(order.getStatus()));
        tvStatus.setTextColor(getResources().getColor(android.R.color.white));

        headerLayout.addView(tvOrderNumber);
        headerLayout.addView(tvStatus);

        // Total
        TextView tvTotal = new TextView(this);
        tvTotal.setText("Total: MT " + String.format("%.2f", order.getTotal()));
        tvTotal.setTextSize(16);
        tvTotal.setTypeface(null, Typeface.BOLD);
        tvTotal.setPadding(0, 8, 0, 0);

        // Endereço
        TextView tvAddress = new TextView(this);
        String endereco = order.getEnderecoEntrega() != null ? order.getEnderecoEntrega() : "Endereço não informado";
        tvAddress.setText("📍 " + endereco);
        tvAddress.setTextSize(14);
        tvAddress.setTextColor(getResources().getColor(android.R.color.darker_gray));
        tvAddress.setPadding(0, 8, 0, 0);

        // Botão de ação
        Button btnAction = new Button(this);
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        btnParams.setMargins(0, 16, 0, 0);
        btnAction.setLayoutParams(btnParams);

        if (isAvailable) {
            btnAction.setText("Aceitar Entrega");
            btnAction.setBackgroundColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            if ("ENTREGUE".equals(order.getStatus())) {
                btnAction.setText("Ver Detalhes");
                btnAction.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
            } else {
                btnAction.setText("Atualizar Status");
                btnAction.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_dark));
            }
        }
        btnAction.setTextColor(getResources().getColor(android.R.color.white));

        // Adicionar views ao layout principal
        orderLayout.addView(headerLayout);
        orderLayout.addView(tvTotal);
        orderLayout.addView(tvAddress);
        orderLayout.addView(btnAction);

        // Configurar clique
        btnAction.setOnClickListener(v -> {
            if (isAvailable) {
                acceptOrder(order);
            } else {
                if ("ENTREGUE".equals(order.getStatus())) {
                    viewOrderDetails(order);
                } else {
                    updateOrderStatus(order);
                }
            }
        });

        return orderLayout;
    }

    private String getStatusText(String status) {
        if (status == null) return "Status desconhecido";

        switch (status) {
            case "PRONTO": return "Pronto para Entrega";
            case "SAIU_PARA_ENTREGA": return "Saiu para Entrega";
            case "ENTREGUE": return "Entregue";
            default: return status;
        }
    }

    private int getStatusBackground(String status) {
        if (status == null) return android.R.color.darker_gray;

        switch (status) {
            case "PRONTO": return android.R.color.holo_green_light;
            case "SAIU_PARA_ENTREGA": return android.R.color.holo_orange_light;
            case "ENTREGUE": return android.R.color.holo_blue_light;
            default: return android.R.color.darker_gray;
        }
    }

    private void acceptOrder(Order order) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        String orderId = order.getId() != null ? order.getId() : "N/A";
        String shortOrderId = orderId.length() > 8 ? orderId.substring(0, 8) : orderId;

        builder.setTitle("Aceitar Entrega")
                .setMessage("Deseja aceitar a entrega do pedido #" + shortOrderId + "?")
                .setPositiveButton("Aceitar", (dialog, which) -> {
                    boolean success = databaseHelper.updateOrderDeliveryPerson(order.getId(), deliveryPersonId, "SAIU_PARA_ENTREGA");
                    if (success) {
                        Toast.makeText(this, "Entrega aceita com sucesso!", Toast.LENGTH_SHORT).show();
                        loadDashboardData();
                    } else {
                        Toast.makeText(this, "Erro ao aceitar entrega", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void updateOrderStatus(Order order) {
        String currentStatus = order.getStatus();
        String nextStatus = getNextStatus(currentStatus);

        if (nextStatus != null) {
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setTitle("Atualizar Status")
                    .setMessage("Deseja atualizar o status para: " + getStatusText(nextStatus) + "?")
                    .setPositiveButton("Confirmar", (dialog, which) -> {
                        boolean success = databaseHelper.updateOrderStatus(order.getId(), nextStatus);
                        if (success) {
                            Toast.makeText(this, "Status atualizado com sucesso!", Toast.LENGTH_SHORT).show();
                            loadDashboardData();
                        } else {
                            Toast.makeText(this, "Erro ao atualizar status", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        } else {
            Toast.makeText(this, "Status final alcançado", Toast.LENGTH_SHORT).show();
        }
    }

    private String getNextStatus(String currentStatus) {
        if (currentStatus == null) return null;

        switch (currentStatus) {
            case "SAIU_PARA_ENTREGA": return "ENTREGUE";
            default: return null;
        }
    }

    private void showEarnings() {
        List<Order> deliveredOrders = databaseHelper.getOrdersByDeliveryPersonAndStatus(deliveryPersonId, "ENTREGUE");

        if (deliveredOrders != null && !deliveredOrders.isEmpty()) {
            StringBuilder earningsInfo = new StringBuilder();
            earningsInfo.append("Relatório de Ganhos\n\n");

            double totalEarnings = 0;
            int deliveryCount = 0;

            for (Order order : deliveredOrders) {
                double orderEarning = 100.0;
                totalEarnings += orderEarning;
                deliveryCount++;
                String orderId = order.getId() != null ? order.getId() : "N/A";
                String shortOrderId = orderId.length() > 8 ? orderId.substring(0, 8) : orderId;
                earningsInfo.append("Pedido #").append(shortOrderId)
                        .append(": MT ").append(String.format("%.2f", orderEarning))
                        .append("\n");
            }

            earningsInfo.append("\nTotal de Entregas: ").append(deliveryCount);
            earningsInfo.append("\nTotal Ganho: MT ").append(String.format("%.2f", totalEarnings));

            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setTitle("Seus Ganhos")
                    .setMessage(earningsInfo.toString())
                    .setPositiveButton("OK", null)
                    .show();
        } else {
            Toast.makeText(this, "Nenhuma entrega concluída ainda", Toast.LENGTH_SHORT).show();
        }
    }

    private void viewOrderDetails(Order order) {
        Intent intent = new Intent(this, OrderDetailsActivity.class);
        intent.putExtra("ORDER_ID", order.getId());
        startActivity(intent);
    }

    private void showProfile() {
        Intent intent = new Intent(this, ProfileActivity.class);
        startActivity(intent);
    }

    private void showEmptyState(String message) {
        TextView emptyText = new TextView(this);
        emptyText.setText(message);
        emptyText.setTextSize(16);
        emptyText.setGravity(android.view.Gravity.CENTER);
        emptyText.setPadding(0, 100, 0, 100);
        emptyText.setTextColor(getResources().getColor(android.R.color.darker_gray));

        layoutOrders.addView(emptyText);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}

 */

package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.button.MaterialButton;

public class DeliveryDashboardActivity extends AppCompatActivity {

    private TextView tvStatus, tvEarningsToday, tvAvailableOrders, tvMyDeliveries, tvCompletedToday, tvEarnings;
    private MaterialButton btnAvailableOrders, btnMyDeliveries, btnEarnings, btnProfile;
    private SwitchMaterial switchOnline;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_dashboard);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupClickListeners();
        setupBottomNavigation();
        loadDashboardData();
    }

    private void initializeComponents() {
        tvStatus = findViewById(R.id.tvStatus);
        tvEarningsToday = findViewById(R.id.tvEarningsToday);
        tvAvailableOrders = findViewById(R.id.tvAvailableOrders);
        tvMyDeliveries = findViewById(R.id.tvMyDeliveries);
        tvCompletedToday = findViewById(R.id.tvCompletedToday);
        tvEarnings = findViewById(R.id.tvEarnings);

        btnAvailableOrders = findViewById(R.id.btnAvailableOrders);
        btnMyDeliveries = findViewById(R.id.btnMyDeliveries);
        btnEarnings = findViewById(R.id.btnEarnings);
        btnProfile = findViewById(R.id.btnProfile);

        switchOnline = findViewById(R.id.switchOnline);
        bottomNavigation = findViewById(R.id.bottomNavigation);
    }

    private void setupClickListeners() {
        switchOnline.setOnCheckedChangeListener((buttonView, isChecked) -> {
            updateOnlineStatus(isChecked);
        });

        btnAvailableOrders.setOnClickListener(v -> {
            startActivity(new Intent(this, AvailableOrdersActivity.class));
        });

        btnMyDeliveries.setOnClickListener(v -> {
            startActivity(new Intent(this, MyDeliveriesActivity.class));
        });

        btnEarnings.setOnClickListener(v -> {
            startActivity(new Intent(this, EarningsActivity.class));
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
        });
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                // Já está na home
                return true;
            } else if (itemId == R.id.navigation_orders) {
                startActivity(new Intent(this, AvailableOrdersActivity.class));
                return true;
            } else if (itemId == R.id.navigation_deliveries) {
                startActivity(new Intent(this, MyDeliveriesActivity.class));
                return true;
            } else if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void updateOnlineStatus(boolean isOnline) {
        String status = isOnline ? "Online" : "Offline";
        tvStatus.setText(status);

        // TODO: Atualizar status no servidor/banco de dados
        if (isOnline) {
            // Entregador disponível para receber pedidos
        } else {
            // Entregador indisponível
        }
    }

    private void loadDashboardData() {
        // Carregar estatísticas
        int availableOrdersCount = getAvailableOrdersCount();
        int myDeliveriesCount = getMyDeliveriesCount();
        int completedTodayCount = getCompletedTodayCount();
        double totalEarnings = calculateTotalEarnings();
        double todayEarnings = calculateTodayEarnings();

        tvAvailableOrders.setText(String.valueOf(availableOrdersCount));
        tvMyDeliveries.setText(String.valueOf(myDeliveriesCount));
        tvCompletedToday.setText(String.valueOf(completedTodayCount));
        tvEarnings.setText(String.format("MT %.2f", totalEarnings));
        tvEarningsToday.setText(String.format("Ganhos hoje: MT %.2f", todayEarnings));
    }

    private int getAvailableOrdersCount() {
        // TODO: Implementar contagem de pedidos disponíveis
        return 5; // Exemplo
    }

    private int getMyDeliveriesCount() {
        // TODO: Implementar contagem de entregas em andamento
        return 2; // Exemplo
    }

    private int getCompletedTodayCount() {
        // TODO: Implementar contagem de entregas concluídas hoje
        return 8; // Exemplo
    }

    private double calculateTotalEarnings() {
        // TODO: Implementar cálculo de ganhos totais
        return 2450.00; // Exemplo
    }

    private double calculateTodayEarnings() {
        // TODO: Implementar cálculo de ganhos do dia
        return 350.00; // Exemplo
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardData();
        bottomNavigation.setSelectedItemId(R.id.navigation_home);
    }
}
