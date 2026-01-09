/*
package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.List;

public class MyOrdersActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private TextView tvEmpty;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private List<Order> userOrders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        loadUserOrders();
    }

    private void initializeComponents() {
        listViewOrders = findViewById(R.id.listViewOrders);
        tvEmpty = findViewById(R.id.tvEmpty);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Meus Pedidos");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }
    }

    private void loadUserOrders() {
        userOrders = databaseHelper.getOrdersByUser(sessionManager.getUserId());

        if (userOrders.isEmpty()) {
            tvEmpty.setVisibility(android.view.View.VISIBLE);
            listViewOrders.setVisibility(android.view.View.GONE);
            return;
        }

        tvEmpty.setVisibility(android.view.View.GONE);
        listViewOrders.setVisibility(android.view.View.VISIBLE);

        ArrayAdapter<Order> adapter = new ArrayAdapter<Order>(this,
                android.R.layout.simple_list_item_1, userOrders) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Order order = userOrders.get(position);

                String orderInfo = "Pedido #" + order.getId().substring(0, 8) +
                        "\nStatus: " + order.getStatus() +
                        "\nTotal: " + order.getTotal() + " MT" +
                        "\nData: " + new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm").format(order.getDataPedido());

                ((android.widget.TextView) view).setText(orderInfo);
                return view;
            }
        };

        listViewOrders.setAdapter(adapter);

        listViewOrders.setOnItemClickListener((parent, view, position, id) -> {
            Order selectedOrder = userOrders.get(position);
            // TODO: Implementar visualização de detalhes do pedido
            android.widget.Toast.makeText(MyOrdersActivity.this,
                    "Detalhes do pedido: " + selectedOrder.getId(),
                    android.widget.Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}


 */

package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.List;

public class ManageOrdersActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private Spinner spinnerStatusFilter;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private List<Order> orders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_orders);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupSpinners();
        loadOrders();
    }

    private void initializeComponents() {
        listViewOrders = findViewById(R.id.listViewOrders);
        spinnerStatusFilter = findViewById(R.id.spinnerStatusFilter);
    }

    private void setupSpinners() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.order_statuses, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatusFilter.setAdapter(adapter);

        spinnerStatusFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                filterOrders();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void loadOrders() {
        String restaurantId = getCurrentUserRestaurantId();
        if (restaurantId != null) {
            orders = databaseHelper.getOrdersByRestaurant(restaurantId);
            updateOrdersList(orders);
        }
    }

    private void filterOrders() {
        String selectedStatus = spinnerStatusFilter.getSelectedItem().toString();

        if (selectedStatus.equals("Todos")) {
            updateOrdersList(orders);
        } else {
            List<Order> filteredOrders = new java.util.ArrayList<>();
            for (Order order : orders) {
                if (order.getStatus().equals(selectedStatus.toUpperCase())) {
                    filteredOrders.add(order);
                }
            }
            updateOrdersList(filteredOrders);
        }
    }

    private void updateOrdersList(List<Order> ordersToShow) {
        ArrayAdapter<Order> adapter = new ArrayAdapter<Order>(this,
                android.R.layout.simple_list_item_1, ordersToShow) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Order order = ordersToShow.get(position);

                String orderInfo = "Pedido #" + order.getId().substring(0, 8) +
                        "\nStatus: " + order.getStatus() +
                        "\nTotal: " + String.format("%.2f MT", order.getTotal()) +
                        "\nCliente: " + order.getClienteId().substring(0, 8);

                ((android.widget.TextView) view).setText(orderInfo);
                return view;
            }
        };

        listViewOrders.setAdapter(adapter);

        listViewOrders.setOnItemClickListener((parent, view, position, id) -> {
            Order selectedOrder = ordersToShow.get(position);
            updateOrderStatus(selectedOrder);
        });
    }

    private void updateOrderStatus(Order order) {
        String[] statusOptions = {"PENDENTE", "CONFIRMADO", "PREPARANDO", "PRONTO", "ENTREGUE"};
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Atualizar Status do Pedido");
        builder.setItems(statusOptions, (dialog, which) -> {
            String newStatus = statusOptions[which];
            if (databaseHelper.updateOrderStatus(order.getId(), newStatus)) {
                android.widget.Toast.makeText(this, "Status atualizado para: " + newStatus,
                        android.widget.Toast.LENGTH_SHORT).show();
                loadOrders(); // Recarregar lista
            }
        });
        builder.show();
    }

    private String getCurrentUserRestaurantId() {
        List<com.dombo.xhalungaapp.models.Restaurant> restaurants =
                databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
        if (!restaurants.isEmpty()) {
            return restaurants.get(0).getId();
        }
        return null;
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
