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
import com.dombo.xhalungaapp.models.OrderItem;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.models.User;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class OrderDetailsActivity extends AppCompatActivity {

    private TextView tvOrderNumber, tvOrderStatus, tvOrderDate, tvRestaurantName;
    private TextView tvDeliveryAddress, tvPaymentMethod, tvOrderTotal;
    private TextView tvCustomerName, tvCustomerPhone, tvDeliveryPerson;
    private LinearLayout layoutOrderItems;
    private Button btnBack, btnTrackOrder;
    private DatabaseHelper databaseHelper;
    private String orderId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        databaseHelper = new DatabaseHelper(this);
        orderId = getIntent().getStringExtra("ORDER_ID");

        if (orderId == null) {
            Toast.makeText(this, "Pedido não encontrado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        loadOrderDetails();
    }

    private void initializeComponents() {
        tvOrderNumber = findViewById(R.id.tvOrderNumber);
        tvOrderStatus = findViewById(R.id.tvOrderStatus);
        tvOrderDate = findViewById(R.id.tvOrderDate);
        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress);
        tvPaymentMethod = findViewById(R.id.tvPaymentMethod);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);
        tvCustomerName = findViewById(R.id.tvCustomerName);
        tvCustomerPhone = findViewById(R.id.tvCustomerPhone);
        tvDeliveryPerson = findViewById(R.id.tvDeliveryPerson);
        layoutOrderItems = findViewById(R.id.layoutOrderItems);
        btnBack = findViewById(R.id.btnBack);
        btnTrackOrder = findViewById(R.id.btnTrackOrder);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Detalhes do Pedido");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        btnBack.setOnClickListener(v -> finish());
        btnTrackOrder.setOnClickListener(v -> trackOrder());
    }

    private void loadOrderDetails() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            // Informações básicas do pedido
            tvOrderNumber.setText("Pedido #" + order.getId().substring(0, 8).toUpperCase());
            tvOrderStatus.setText(order.getStatus());
            tvOrderDate.setText(new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                    .format(order.getDataPedido()));
            tvDeliveryAddress.setText(order.getEnderecoEntrega());
            tvPaymentMethod.setText(order.getMetodoPagamento());
            tvOrderTotal.setText(String.format("MT %.2f", order.getTotal()));

            // Informações do restaurante
            Restaurant restaurant = databaseHelper.getRestaurantById(order.getRestauranteId());
            if (restaurant != null) {
                tvRestaurantName.setText(restaurant.getName());
            }

            // Informações do cliente
            User customer = databaseHelper.getUserById(order.getClienteId());
            if (customer != null) {
                tvCustomerName.setText(customer.getNome() + " " + customer.getApelido());
                tvCustomerPhone.setText(customer.getTelefone() != null ? customer.getTelefone() : "N/A");
            }

            // Informações do entregador
            if (order.getEntregadorId() != null) {
                User deliveryPerson = databaseHelper.getUserById(order.getEntregadorId());
                if (deliveryPerson != null) {
                    tvDeliveryPerson.setText(deliveryPerson.getNome() + " " + deliveryPerson.getApelido());
                }
            } else {
                tvDeliveryPerson.setText("Aguardando atribuição");
            }

            // Itens do pedido
            loadOrderItems(order.getItens());

            updateStatusColor(order.getStatus());
        } else {
            Toast.makeText(this, "Erro ao carregar detalhes do pedido", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadOrderItems(List<OrderItem> orderItems) {
        layoutOrderItems.removeAllViews();

        if (orderItems != null && !orderItems.isEmpty()) {
            for (OrderItem item : orderItems) {
                View itemView = createOrderItemView(item);
                layoutOrderItems.addView(itemView);
            }
        } else {
            TextView emptyText = new TextView(this);
            emptyText.setText("Nenhum item encontrado");
            emptyText.setGravity(android.view.Gravity.CENTER);
            layoutOrderItems.addView(emptyText);
        }
    }

    private View createOrderItemView(OrderItem item) {
        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setOrientation(LinearLayout.VERTICAL);
        itemLayout.setPadding(16, 8, 16, 8);
        itemLayout.setBackgroundResource(android.R.drawable.divider_horizontal_bright);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.bottomMargin = 8;
        itemLayout.setLayoutParams(params);

        // Nome do produto e quantidade
        TextView tvProductInfo = new TextView(this);
        tvProductInfo.setText(item.getQuantidade() + "x " + item.getProdutoNome());
        tvProductInfo.setTextSize(16);
        tvProductInfo.setTypeface(tvProductInfo.getTypeface(), Typeface.BOLD);

        // Preço e subtotal
        TextView tvPriceInfo = new TextView(this);
        tvPriceInfo.setText(String.format("Preço: MT %.2f | Subtotal: MT %.2f",
                item.getPrecoUnitario(), item.getSubtotal()));
        tvPriceInfo.setTextSize(14);

        itemLayout.addView(tvProductInfo);
        itemLayout.addView(tvPriceInfo);

        // Observações
        if (item.getObservacoes() != null && !item.getObservacoes().isEmpty()) {
            TextView tvObservations = new TextView(this);
            tvObservations.setText("Obs: " + item.getObservacoes());
            tvObservations.setTextSize(12);
            tvObservations.setTextColor(getResources().getColor(android.R.color.darker_gray));
            itemLayout.addView(tvObservations);
        }

        return itemLayout;
    }

    private void updateStatusColor(String status) {
        int color;
        switch (status) {
            case "ENTREGUE":
                color = getResources().getColor(android.R.color.holo_green_dark);
                break;
            case "CANCELADO":
                color = getResources().getColor(android.R.color.holo_red_dark);
                break;
            case "PREPARANDO":
                color = getResources().getColor(android.R.color.holo_orange_dark);
                break;
            default:
                color = getResources().getColor(android.R.color.holo_blue_dark);
        }
        tvOrderStatus.setTextColor(color);
    }

    private void trackOrder() {
        Intent intent = new Intent(this, OrderTrackingActivity.class);
        intent.putExtra("ORDER_ID", orderId);
        startActivity(intent);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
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
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.models.OrderItem;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.models.User;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.dombo.xhalungaapp.utils.SessionManager;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class OrderDetailsActivity extends AppCompatActivity {


    private SessionManager sessionManager;
    private TextView tvOrderNumber, tvOrderStatus, tvOrderDate, tvEstimatedTime, tvOrderTotal;
    private TextView tvCustomerName, tvCustomerPhone, tvDeliveryAddress;
    private TextView tvPaymentMethod, tvDeliveryType, tvDeliveryPerson, tvObservations;
    private TextView tvItemsSubtotal, tvDeliveryFee, tvDiscount, tvFinalTotal;
    private LinearLayout layoutOrderItems, layoutAdminActions;
    private MaterialButton btnTrackOrder, btnContactSupport, btnUpdateStatus, btnAssignDelivery, btnPrintOrder;
    private MaterialButton btnBack, btnReorder;
    private Spinner spinnerStatus;
    private DatabaseHelper databaseHelper;
    private String orderId;
    private boolean isAdmin = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);
        orderId = getIntent().getStringExtra("ORDER_ID");

        if (orderId == null) {
            android.widget.Toast.makeText(this, "Pedido não encontrado", android.widget.Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Verificar se é admin/gerente
        isAdmin = checkIfAdmin();

        initializeComponents();
        loadOrderDetails();
    }

    private void initializeComponents() {
        tvOrderNumber = findViewById(R.id.tvOrderNumber);
        tvOrderStatus = findViewById(R.id.tvOrderStatus);
        tvOrderDate = findViewById(R.id.tvOrderDate);
        tvEstimatedTime = findViewById(R.id.tvEstimatedTime);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);

        tvCustomerName = findViewById(R.id.tvCustomerName);
        tvCustomerPhone = findViewById(R.id.tvCustomerPhone);
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress);

        tvPaymentMethod = findViewById(R.id.tvPaymentMethod);
        tvDeliveryType = findViewById(R.id.tvDeliveryType);
        tvDeliveryPerson = findViewById(R.id.tvDeliveryPerson);
        tvObservations = findViewById(R.id.tvObservations);

        tvItemsSubtotal = findViewById(R.id.tvItemsSubtotal);
        tvDeliveryFee = findViewById(R.id.tvDeliveryFee);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvFinalTotal = findViewById(R.id.tvFinalTotal);

        layoutOrderItems = findViewById(R.id.layoutOrderItems);
        layoutAdminActions = findViewById(R.id.layoutAdminActions);

        btnTrackOrder = findViewById(R.id.btnTrackOrder);
        btnContactSupport = findViewById(R.id.btnContactSupport);
        btnUpdateStatus = findViewById(R.id.btnUpdateStatus);
        btnAssignDelivery = findViewById(R.id.btnAssignDelivery);
        btnPrintOrder = findViewById(R.id.btnPrintOrder);
        btnBack = findViewById(R.id.btnBack);
        btnReorder = findViewById(R.id.btnReorder);

        spinnerStatus = findViewById(R.id.spinnerStatus);

        setupStatusSpinner();
        setupAdminActions();
        setupClickListeners();
    }

    private void setupStatusSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.order_statuses, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);
    }

    private void setupAdminActions() {
        if (isAdmin) {
            layoutAdminActions.setVisibility(View.VISIBLE);
        } else {
            layoutAdminActions.setVisibility(View.GONE);
        }
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnReorder.setOnClickListener(v -> {
            // TODO: Implementar refazer pedido
            android.widget.Toast.makeText(this, "Funcionalidade em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
        });

        btnTrackOrder.setOnClickListener(v -> {
            Intent intent = new Intent(this, OrderTrackingActivity.class);
            intent.putExtra("ORDER_ID", orderId);
            startActivity(intent);
        });

        btnContactSupport.setOnClickListener(v -> {
            // TODO: Implementar contato com suporte
        });

        btnUpdateStatus.setOnClickListener(v -> {
            updateOrderStatus();
        });

        btnAssignDelivery.setOnClickListener(v -> {
            // TODO: Implementar atribuição de entregador
        });

        btnPrintOrder.setOnClickListener(v -> {
            // TODO: Implementar impressão do pedido
        });

        // Ligar para cliente
        TextView tvCallCustomer = findViewById(R.id.tvCallCustomer);
        tvCallCustomer.setOnClickListener(v -> {
            callCustomer();
        });
    }

    private void loadOrderDetails() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            // Informações básicas do pedido
            tvOrderNumber.setText("Pedido #" + order.getId().substring(0, 8).toUpperCase());
            tvOrderStatus.setText(order.getStatus());
            updateStatusColor(order.getStatus());

            tvOrderDate.setText(new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                    .format(order.getDataPedido()));
            tvEstimatedTime.setText(String.format("Tempo estimado: %d min", order.getTempoEstimado()));
            tvOrderTotal.setText(String.format("MT %.2f", order.getTotal()));

            // Informações do cliente
            User customer = databaseHelper.getUserById(order.getClienteId());
            if (customer != null) {
                tvCustomerName.setText(customer.getNome() + " " + customer.getApelido());
                tvCustomerPhone.setText(customer.getTelefone() != null ? customer.getTelefone() : "N/A");
            }

            // Informações de entrega e pagamento
            tvDeliveryAddress.setText(order.getEnderecoEntrega());
            tvPaymentMethod.setText(order.getMetodoPagamento());
            tvDeliveryType.setText(order.getTipoEntrega());
            tvObservations.setText(order.getObservacoes() != null ? order.getObservacoes() : "Nenhuma observação adicional.");

            // Informações do entregador
            if (order.getEntregadorId() != null) {
                User deliveryPerson = databaseHelper.getUserById(order.getEntregadorId());
                if (deliveryPerson != null) {
                    tvDeliveryPerson.setText(deliveryPerson.getNome() + " " + deliveryPerson.getApelido());
                }
            } else {
                tvDeliveryPerson.setText("--");
            }

            // Calcular totais
            calculateTotals(order);

            // Carregar itens do pedido
            loadOrderItems(order.getItens());

            // Selecionar status atual no spinner (se for admin)
            if (isAdmin) {
                setSpinnerSelection(spinnerStatus, order.getStatus());
            }
        } else {
            android.widget.Toast.makeText(this, "Erro ao carregar detalhes do pedido", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void calculateTotals(Order order) {
        double subtotal = order.getTotal() - 100; // Exemplo: subtotal sem taxa de entrega
        double deliveryFee = 100.0; // Taxa fixa exemplo
        double discount = 0.0; // Exemplo sem desconto
        double finalTotal = order.getTotal();

        tvItemsSubtotal.setText(String.format("MT %.2f", subtotal));
        tvDeliveryFee.setText(String.format("MT %.2f", deliveryFee));
        tvDiscount.setText(String.format("- MT %.2f", discount));
        tvFinalTotal.setText(String.format("MT %.2f", finalTotal));
    }

    private void loadOrderItems(List<OrderItem> orderItems) {
        layoutOrderItems.removeAllViews();

        if (orderItems != null && !orderItems.isEmpty()) {
            for (OrderItem item : orderItems) {
                View itemView = createOrderItemView(item);
                layoutOrderItems.addView(itemView);
            }
        }
    }

    private View createOrderItemView(OrderItem item) {
        // Inflar o layout do item do pedido
        View itemView = getLayoutInflater().inflate(R.layout.item_order_product, layoutOrderItems, false);

        TextView tvProductName = itemView.findViewById(R.id.tvProductName);
        TextView tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
        TextView tvQuantity = itemView.findViewById(R.id.tvQuantity);
        TextView tvSubtotal = itemView.findViewById(R.id.tvSubtotal);
        TextView tvObservations = itemView.findViewById(R.id.tvObservations);

        tvProductName.setText(item.getProdutoNome());
        tvProductPrice.setText(String.format("MT %.2f", item.getPrecoUnitario()));
        tvQuantity.setText(item.getQuantidade() + "x");
        tvSubtotal.setText(String.format("Subtotal: MT %.2f", item.getSubtotal()));

        if (item.getObservacoes() != null && !item.getObservacoes().isEmpty()) {
            tvObservations.setText("Observações: " + item.getObservacoes());
            tvObservations.setVisibility(View.VISIBLE);
        } else {
            tvObservations.setVisibility(View.GONE);
        }

        return itemView;
    }

    private void updateStatusColor(String status) {
        int color;
        switch (status) {
            case "ENTREGUE":
                color = getColor(android.R.color.holo_green_dark);
                break;
            case "CANCELADO":
                color = getColor(android.R.color.holo_red_dark);
                break;
            case "PREPARANDO":
                color = getColor(android.R.color.holo_orange_dark);
                break;
            case "PRONTO":
                color = getColor(android.R.color.holo_green_light);
                break;
            default:
                color = getColor(android.R.color.holo_blue_dark);
        }
        tvOrderStatus.setTextColor(color);
    }

    private void updateOrderStatus() {
        String newStatus = spinnerStatus.getSelectedItem().toString();
        if (databaseHelper.updateOrderStatus(orderId, newStatus)) {
            android.widget.Toast.makeText(this, "Status atualizado com sucesso", android.widget.Toast.LENGTH_SHORT).show();
            loadOrderDetails(); // Recarregar dados
        } else {
            android.widget.Toast.makeText(this, "Erro ao atualizar status", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void callCustomer() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            User customer = databaseHelper.getUserById(order.getClienteId());
            if (customer != null && customer.getTelefone() != null) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(android.net.Uri.parse("tel:" + customer.getTelefone()));
                startActivity(intent);
            } else {
                android.widget.Toast.makeText(this, "Telefone do cliente não disponível", android.widget.Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean checkIfAdmin() {
        // TODO: Implementar verificação de permissões
        String userType = sessionManager.getTipoUsuario();
        return "admin".equals(userType) || "gerente".equals(userType);
    }

    private void setSpinnerSelection(Spinner spinner, String value) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equals(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
