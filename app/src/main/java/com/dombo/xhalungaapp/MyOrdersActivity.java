package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.dombo.xhalungaapp.adapters.OrdersAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class MyOrdersActivity extends AppCompatActivity {

    private RecyclerView recyclerViewOrders;
    private Spinner spinnerStatusFilter;
    private LinearLayout layoutEmptyState, layoutActiveOrders, layoutNoActiveOrders;
    private MaterialButton btnViewAllOrders, btnReorder;
    private BottomNavigationView bottomNavigation;
    private LottieAnimationView lottieAnimation;
    private TextView tvEmptyTitle, tvEmptyMessage, tvActiveOrdersTitle;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private OrdersAdapter adapter;
    private List<Order> allOrders;
    private List<Order> activeOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupRecyclerView();
        setupSpinners();
        setupBottomNavigation();
        loadOrders();
    }

    private void initializeComponents() {
        recyclerViewOrders = findViewById(R.id.recyclerViewOrders);
        spinnerStatusFilter = findViewById(R.id.spinnerStatusFilter);
        layoutEmptyState = findViewById(R.id.layoutEmptyState);
        layoutActiveOrders = findViewById(R.id.layoutActiveOrders);
        layoutNoActiveOrders = findViewById(R.id.layoutNoActiveOrders);
        btnViewAllOrders = findViewById(R.id.btnViewAllOrders);
        btnReorder = findViewById(R.id.btnReorder);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        lottieAnimation = findViewById(R.id.lottieAnimation);
        tvEmptyTitle = findViewById(R.id.tvEmptyTitle);
        tvEmptyMessage = findViewById(R.id.tvEmptyMessage);
        tvActiveOrdersTitle = findViewById(R.id.tvActiveOrdersTitle);

        setupClickListeners();
    }

    private void setupRecyclerView() {
        recyclerViewOrders.setLayoutManager(new LinearLayoutManager(this));
        adapter = new OrdersAdapter(allOrders, this::onOrderClick, this::onReorderClick);
        recyclerViewOrders.setAdapter(adapter);
    }

    private void setupSpinners() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.order_status_filter, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatusFilter.setAdapter(adapter);

        spinnerStatusFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterOrders();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, ClienteDashboardActivity.class));
                return true;
            } else if (itemId == R.id.navigation_orders) {
                // Já está nos pedidos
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

        bottomNavigation.setSelectedItemId(R.id.navigation_orders);
    }

    private void setupClickListeners() {
        btnViewAllOrders.setOnClickListener(v -> {
            showAllOrders();
        });

        btnReorder.setOnClickListener(v -> {
            startActivity(new Intent(this, RestaurantsActivity.class));
        });
    }

    private void loadOrders() {
        String userId = sessionManager.getUserId();
        allOrders = databaseHelper.getOrdersByUser(userId);
        activeOrders = getActiveOrders(allOrders);

        updateActiveOrdersSection();
        filterOrders();
        checkEmptyState();
    }

    private List<Order> getActiveOrders(List<Order> orders) {
        List<Order> active = new java.util.ArrayList<>();
        for (Order order : orders) {
            if (isActiveOrder(order.getStatus())) {
                active.add(order);
            }
        }
        return active;
    }

    private boolean isActiveOrder(String status) {
        return "PENDENTE".equals(status) ||
                "CONFIRMADO".equals(status) ||
                "PREPARANDO".equals(status) ||
                "PRONTO".equals(status) ||
                "SAIU_PARA_ENTREGA".equals(status);
    }

    private void updateActiveOrdersSection() {
        if (activeOrders != null && !activeOrders.isEmpty()) {
            layoutActiveOrders.setVisibility(View.VISIBLE);
            layoutNoActiveOrders.setVisibility(View.GONE);
            tvActiveOrdersTitle.setText("Pedidos em Andamento (" + activeOrders.size() + ")");

            // Configurar RecyclerView para pedidos ativos
            RecyclerView recyclerActiveOrders = findViewById(R.id.recyclerViewActiveOrders);
            recyclerActiveOrders.setLayoutManager(new LinearLayoutManager(this));
            OrdersAdapter activeAdapter = new OrdersAdapter(activeOrders, this::onOrderClick, this::onReorderClick);
            recyclerActiveOrders.setAdapter(activeAdapter);
        } else {
            layoutActiveOrders.setVisibility(View.GONE);
            layoutNoActiveOrders.setVisibility(View.VISIBLE);
        }
    }

    private void filterOrders() {
        String selectedStatus = spinnerStatusFilter.getSelectedItem().toString();

        List<Order> filteredOrders;
        if (selectedStatus.equals("Todos")) {
            filteredOrders = allOrders;
        } else if (selectedStatus.equals("Ativos")) {
            filteredOrders = activeOrders;
        } else {
            filteredOrders = new java.util.ArrayList<>();
            for (Order order : allOrders) {
                if (order.getStatus().equals(selectedStatus.toUpperCase())) {
                    filteredOrders.add(order);
                }
            }
        }

        adapter.updateOrders(filteredOrders);
        checkEmptyState();
    }

    private void showAllOrders() {
        spinnerStatusFilter.setSelection(0); // Selecionar "Todos"
    }

    private void checkEmptyState() {
        if (allOrders.isEmpty()) {
            recyclerViewOrders.setVisibility(View.GONE);
            layoutEmptyState.setVisibility(View.VISIBLE);
            tvEmptyTitle.setText("Nenhum pedido encontrado");
            tvEmptyMessage.setText("Faça seu primeiro pedido e acompanhe aqui");
        } else {
            recyclerViewOrders.setVisibility(View.VISIBLE);
            layoutEmptyState.setVisibility(View.GONE);
        }
    }

    private void onOrderClick(Order order) {
        Intent intent = new Intent(this, OrderDetailsActivity.class);
        intent.putExtra("ORDER_ID", order.getId());
        startActivity(intent);
    }

    private void onReorderClick(Order order) {
        // TODO: Implementar refazer pedido
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Refazer Pedido")
                .setMessage("Deseja refazer este pedido?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    // TODO: Adicionar itens do pedido ao carrinho
                    android.widget.Toast.makeText(this, "Itens adicionados ao carrinho", android.widget.Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, RestaurantsActivity.class));
                })
                .setNegativeButton("Não", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOrders();
        bottomNavigation.setSelectedItemId(R.id.navigation_orders);
    }
}