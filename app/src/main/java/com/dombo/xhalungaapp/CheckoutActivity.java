/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.models.OrderItem;
import com.dombo.xhalungaapp.models.PaymentResult;
import com.dombo.xhalungaapp.services.PaymentService;
import com.dombo.xhalungaapp.utils.CartManager;
import com.dombo.xhalungaapp.utils.NotificationHelper;
import com.dombo.xhalungaapp.utils.SessionManager;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public class CheckoutActivity extends AppCompatActivity {

    private TextView tvItemsSummary, tvTotal;
    private Spinner spinnerDeliveryType, spinnerPaymentMethod;
    private Button btnConfirmOrder;
    private PaymentService paymentService;
    private CartManager cartManager;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private String restaurantId;
    private String restaurantName;
    private EditText etDeliveryAddress, etObservations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        cartManager = new CartManager(this);
        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);
        paymentService = new PaymentService(databaseHelper);

        initializeComponents();
        setupSpinners();
        setupClickListeners();
        loadOrderSummary();
    }

    private void initializeComponents() {
        tvItemsSummary = findViewById(R.id.tvItemsSummary);
        tvTotal = findViewById(R.id.tvTotal);
        spinnerDeliveryType = findViewById(R.id.spinnerDeliveryType);
        spinnerPaymentMethod = findViewById(R.id.spinnerPaymentMethod);
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);
        etDeliveryAddress = findViewById(R.id.etDeliveryAddress);
        etObservations = findViewById(R.id.etObservations);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        // Receber dados do restaurante
        Intent intent = getIntent();
        restaurantName = intent.getStringExtra("RESTAURANT_NAME");
        restaurantId = intent.getStringExtra("RESTAURANT_ID");

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Finalizar Pedido - " + restaurantName);
        }
    }

    private void setupSpinners() {
        // Tipos de entrega
        ArrayAdapter<CharSequence> deliveryAdapter = ArrayAdapter.createFromResource(this,
                R.array.delivery_types, android.R.layout.simple_spinner_item);
        deliveryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDeliveryType.setAdapter(deliveryAdapter);

        // Métodos de pagamento
        ArrayAdapter<CharSequence> paymentAdapter = ArrayAdapter.createFromResource(this,
                R.array.payment_methods, android.R.layout.simple_spinner_item);
        paymentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPaymentMethod.setAdapter(paymentAdapter);

        // Listener para tipo de entrega
        spinnerDeliveryType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDeliveryFields();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupClickListeners() {
        btnConfirmOrder.setOnClickListener(v -> confirmOrder());
    }

    private void loadOrderSummary() {
        double total = cartManager.getCartTotal();
        tvTotal.setText(String.format("Total: %.2f MT", total));

        List<OrderItem> cartItems = cartManager.getCartItems();
        StringBuilder summary = new StringBuilder();
        for (OrderItem item : cartItems) {
            summary.append(item.getQuantidade())
                    .append("x ")
                    .append(item.getProdutoNome())
                    .append(" - ")
                    .append(String.format("%.2f MT", item.getSubtotal()))
                    .append("\n");
        }
        tvItemsSummary.setText(summary.toString());
    }

    private void updateDeliveryFields() {
        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();
        if (deliveryType.equals("Delivery")) {
            etDeliveryAddress.setVisibility(View.VISIBLE);
            etDeliveryAddress.setHint("Endereço de entrega completo");
        } else {
            etDeliveryAddress.setVisibility(View.GONE);
        }
    }

    private void confirmOrder() {
        if (!cartManager.hasItems()) {
            Toast.makeText(this, "Carrinho vazio", Toast.LENGTH_SHORT).show();
            return;
        }

        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();
        String deliveryAddress = etDeliveryAddress.getText().toString().trim();

        if (deliveryType.equals("Delivery") && deliveryAddress.isEmpty()) {
            Toast.makeText(this, "Informe o endereço de entrega", Toast.LENGTH_SHORT).show();
            return;
        }

        String paymentMethod = spinnerPaymentMethod.getSelectedItem().toString();
        processPayment(paymentMethod, deliveryType, deliveryAddress);
    }

    private void processPayment(String paymentMethod, String deliveryType, String deliveryAddress) {
        double totalAmount = cartManager.getCartTotal();

        switch (paymentMethod) {
            case "M-Pesa":
                paymentService.processMpesaPayment(totalAmount, "258840000000", new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Pagamento M-Pesa realizado com sucesso!", Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Erro no pagamento: " + error, Toast.LENGTH_SHORT).show();
                        });
                    }
                });
                break;

            case "e-Mola":
                paymentService.processEmolaPayment(totalAmount, "258840000000", new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Pagamento e-Mola realizado com sucesso!", Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Erro no pagamento: " + error, Toast.LENGTH_SHORT).show();
                        });
                    }
                });
                break;

            case "Cartão MB":
                paymentService.processCardPayment(totalAmount, "1234567890123456", new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Pagamento com Cartão realizado com sucesso!", Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Erro no pagamento: " + error, Toast.LENGTH_SHORT).show();
                        });
                    }
                });
                break;

            case "Dinheiro":
                paymentService.processCashPayment(totalAmount, new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Pagamento em dinheiro registrado!", Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            Toast.makeText(CheckoutActivity.this, "Erro no registro: " + error, Toast.LENGTH_SHORT).show();
                        });
                    }
                });
                break;
        }
    }

    private void completeOrder(String deliveryType, String deliveryAddress, String paymentMethod) {
        // Criar pedido
        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setClienteId(sessionManager.getUserId());
        order.setRestauranteId(restaurantId);
        order.setTipoEntrega(deliveryType);
        order.setEnderecoEntrega(deliveryAddress);
        order.setMetodoPagamento(paymentMethod);
        order.setObservacoes(etObservations.getText().toString());
        order.setDataPedido(new Date());
        order.setTotal(cartManager.getCartTotal());
        order.setStatus("PENDENTE");
        order.setItens(cartManager.getCartItems());

        // Salvar pedido no banco de dados
        saveOrder(order);
    }

    private void saveOrder(Order order) {
        // Salvar pedido no banco de dados
        boolean success = databaseHelper.addOrder(order);

        if (success) {
            // Limpar carrinho
            cartManager.clearCart();

            // Mostrar confirmação
            showOrderConfirmation(order);

            // Enviar notificação
            NotificationHelper notificationHelper = new NotificationHelper(this);
            notificationHelper.sendOrderNotification(order.getId(), "CONFIRMADO");
        } else {
            Toast.makeText(this, "Erro ao processar pedido. Tente novamente.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void showOrderConfirmation(Order order) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Pedido Confirmado!")
                .setMessage("Seu pedido foi realizado com sucesso!\n" +
                        "Número do Pedido: #" + order.getId().substring(0, 8) + "\n" +
                        "Total: " + String.format("%.2f MT", order.getTotal()) + "\n" +
                        "Tempo estimado: 30-45 minutos")
                .setPositiveButton("Acompanhar Pedido", (dialog, which) -> {
                    // Ir para tela de pedidos
                    Intent intent = new Intent(this, MyOrdersActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Voltar ao Início", (dialog, which) -> {
                    // Voltar para a tela principal
                    Intent intent = new Intent(this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                })
                .setCancelable(false)
                .show();
    }

    private double calculateTotal() {
        return cartManager.getCartTotal();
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
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.models.OrderItem;
import com.dombo.xhalungaapp.models.PaymentResult;
import com.dombo.xhalungaapp.services.PaymentService;
import com.dombo.xhalungaapp.utils.CartManager;
import com.dombo.xhalungaapp.utils.NotificationHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.Date;
import java.util.List;
import java.util.UUID;

public class CheckoutActivity extends AppCompatActivity {

    private TextView tvItemsSummary, tvSubtotal, tvDeliveryFee, tvDiscount, tvTotal;
    private TextView tvRestaurantName, tvDeliveryAddress;
    private Spinner spinnerDeliveryType, spinnerPaymentMethod;
    private EditText etDeliveryAddress, etObservations;
    private MaterialButton btnConfirmOrder;
    private LinearLayout layoutDeliveryAddress;
    private MaterialCardView cardOrderSummary, cardDeliveryInfo, cardPaymentInfo;
    private PaymentService paymentService;
    private CartManager cartManager;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private String restaurantId;
    private String restaurantName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        cartManager = new CartManager(this);
        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);
        paymentService = new PaymentService(databaseHelper);

        // Receber dados do restaurante
        Intent intent = getIntent();
        restaurantName = intent.getStringExtra("RESTAURANT_NAME");
        restaurantId = intent.getStringExtra("RESTAURANT_ID");

        initializeComponents();
        setupSpinners();
        setupClickListeners();
        loadOrderSummary();
        loadUserAddress();
    }

    private void initializeComponents() {
        tvItemsSummary = findViewById(R.id.tvItemsSummary);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvDeliveryFee = findViewById(R.id.tvDeliveryFee);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvTotal = findViewById(R.id.tvTotal);

        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress);

        spinnerDeliveryType = findViewById(R.id.spinnerDeliveryType);
        spinnerPaymentMethod = findViewById(R.id.spinnerPaymentMethod);

        etDeliveryAddress = findViewById(R.id.etDeliveryAddress);
        etObservations = findViewById(R.id.etObservations);

        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);

        layoutDeliveryAddress = findViewById(R.id.layoutDeliveryAddress);

        cardOrderSummary = findViewById(R.id.cardOrderSummary);
        cardDeliveryInfo = findViewById(R.id.cardDeliveryInfo);
        cardPaymentInfo = findViewById(R.id.cardPaymentInfo);

        // Configurar toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Finalizar Pedido");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Definir nome do restaurante
        if (restaurantName != null) {
            tvRestaurantName.setText(restaurantName);
        }
    }

    private void setupSpinners() {
        // Tipos de entrega
        ArrayAdapter<CharSequence> deliveryAdapter = ArrayAdapter.createFromResource(this,
                R.array.delivery_types, android.R.layout.simple_spinner_item);
        deliveryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDeliveryType.setAdapter(deliveryAdapter);

        // Métodos de pagamento
        ArrayAdapter<CharSequence> paymentAdapter = ArrayAdapter.createFromResource(this,
                R.array.payment_methods, android.R.layout.simple_spinner_item);
        paymentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPaymentMethod.setAdapter(paymentAdapter);

        // Listener para tipo de entrega
        spinnerDeliveryType.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                updateDeliveryFields();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void setupClickListeners() {
        btnConfirmOrder.setOnClickListener(v -> confirmOrder());

        // Botão para editar endereço
        MaterialButton btnEditAddress = findViewById(R.id.btnEditAddress);
        btnEditAddress.setOnClickListener(v -> {
            etDeliveryAddress.setVisibility(View.VISIBLE);
            tvDeliveryAddress.setVisibility(View.GONE);
            btnEditAddress.setVisibility(View.GONE);
        });
    }

    private void loadOrderSummary() {
        double subtotal = cartManager.getCartTotal();
        double deliveryFee = calculateDeliveryFee();
        double discount = calculateDiscount(subtotal);
        double total = subtotal + deliveryFee - discount;

        tvSubtotal.setText(String.format("MT %.2f", subtotal));
        tvDeliveryFee.setText(String.format("MT %.2f", deliveryFee));
        tvDiscount.setText(String.format("- MT %.2f", discount));
        tvTotal.setText(String.format("MT %.2f", total));

        // Resumo dos itens
        List<OrderItem> cartItems = cartManager.getCartItems();
        StringBuilder summary = new StringBuilder();
        for (OrderItem item : cartItems) {
            summary.append(item.getQuantidade())
                    .append("x ")
                    .append(item.getProdutoNome())
                    .append(" - ")
                    .append(String.format("MT %.2f", item.getSubtotal()))
                    .append("\n");
        }
        tvItemsSummary.setText(summary.toString());
    }

    private void loadUserAddress() {
        // Carregar endereço do usuário do perfil
        String userAddress = sessionManager.getBairro() + ", " +
                sessionManager.getDistrito() + ", " +
                sessionManager.getProvincia();

        tvDeliveryAddress.setText(userAddress);
        etDeliveryAddress.setText(userAddress);
    }

    private void updateDeliveryFields() {
        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();
        if (deliveryType.equals("Entrega")) {
            layoutDeliveryAddress.setVisibility(View.VISIBLE);
        } else {
            layoutDeliveryAddress.setVisibility(View.GONE);
        }
    }

    private double calculateDeliveryFee() {
        if (restaurantId != null) {
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(restaurantId);
            if (restaurant != null) {
                return restaurant.getDeliveryFee();
            }
        }
        return 100.0; // Taxa padrão
    }

    private double calculateDiscount(double subtotal) {
        // TODO: Implementar sistema de descontos/cupons
        return 0.0;
    }

    private void confirmOrder() {
        if (!cartManager.hasItems()) {
            android.widget.Toast.makeText(this, "Carrinho vazio", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();
        String deliveryAddress = etDeliveryAddress.getText().toString().trim();

        if (deliveryType.equals("Entrega") && deliveryAddress.isEmpty()) {
            android.widget.Toast.makeText(this, "Informe o endereço de entrega", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        String paymentMethod = spinnerPaymentMethod.getSelectedItem().toString();
        String observations = etObservations.getText().toString();

        // Processar pagamento
        processPayment(paymentMethod, deliveryType, deliveryAddress, observations);
    }

    private void processPayment(String paymentMethod, String deliveryType, String deliveryAddress, String observations) {
        double totalAmount = cartManager.getCartTotal();

        // Mostrar loading
        btnConfirmOrder.setEnabled(false);
        btnConfirmOrder.setText("Processando...");

        switch (paymentMethod) {
            case "M-Pesa":
                paymentService.processMpesaPayment(totalAmount, sessionManager.getTelefone(), new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Pagamento M-Pesa realizado com sucesso!", android.widget.Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod, observations, result);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Erro no pagamento: " + error, android.widget.Toast.LENGTH_SHORT).show();
                            resetConfirmButton();
                        });
                    }
                });
                break;

            case "e-Mola":
                paymentService.processEmolaPayment(totalAmount, sessionManager.getTelefone(), new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Pagamento e-Mola realizado com sucesso!", android.widget.Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod, observations, result);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Erro no pagamento: " + error, android.widget.Toast.LENGTH_SHORT).show();
                            resetConfirmButton();
                        });
                    }
                });
                break;

            case "Cartão MB":
                paymentService.processCardPayment(totalAmount, "", new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Pagamento com Cartão realizado com sucesso!", android.widget.Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod, observations, result);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Erro no pagamento: " + error, android.widget.Toast.LENGTH_SHORT).show();
                            resetConfirmButton();
                        });
                    }
                });
                break;

            case "Dinheiro":
                paymentService.processCashPayment(totalAmount, new PaymentService.PaymentCallback() {
                    @Override
                    public void onPaymentSuccess(PaymentResult result) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Pagamento em dinheiro registrado!", android.widget.Toast.LENGTH_SHORT).show();
                            completeOrder(deliveryType, deliveryAddress, paymentMethod, observations, result);
                        });
                    }

                    @Override
                    public void onPaymentError(String error) {
                        runOnUiThread(() -> {
                            android.widget.Toast.makeText(CheckoutActivity.this, "Erro no registro: " + error, android.widget.Toast.LENGTH_SHORT).show();
                            resetConfirmButton();
                        });
                    }
                });
                break;
        }
    }

    private void resetConfirmButton() {
        btnConfirmOrder.setEnabled(true);
        btnConfirmOrder.setText("Confirmar Pedido");
    }

    private void completeOrder(String deliveryType, String deliveryAddress, String paymentMethod, String observations, PaymentResult paymentResult) {
        // Criar pedido
        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setClienteId(sessionManager.getUserId());
        order.setRestauranteId(restaurantId);
        order.setTipoEntrega(deliveryType);
        order.setEnderecoEntrega(deliveryAddress);
        order.setMetodoPagamento(paymentMethod);
        order.setObservacoes(observations);
        order.setDataPedido(new Date());
        order.setTotal(cartManager.getCartTotal());
        order.setStatus("PENDENTE");
        order.setItens(cartManager.getCartItems());
        order.setTempoEstimado(30); // Tempo estimado em minutos

        // Salvar pedido no banco de dados
        saveOrder(order, paymentResult);
    }

    private void saveOrder(Order order, PaymentResult paymentResult) {
        boolean success = databaseHelper.addOrder(order);

        if (success) {
            // Limpar carrinho
            cartManager.clearCart();

            // Mostrar confirmação
            showOrderConfirmation(order);

            // Enviar notificação
            NotificationHelper notificationHelper = new NotificationHelper(this);
            notificationHelper.sendOrderNotification(order.getId(), "CONFIRMADO");

            // TODO: Registrar pagamento no banco de dados
        } else {
            android.widget.Toast.makeText(this, "Erro ao processar pedido. Tente novamente.",
                    android.widget.Toast.LENGTH_SHORT).show();
            resetConfirmButton();
        }
    }

    private void showOrderConfirmation(Order order) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Pedido Confirmado!")
                .setMessage("Seu pedido foi realizado com sucesso!\n" +
                        "Número do Pedido: #" + order.getId().substring(0, 8) + "\n" +
                        "Total: " + String.format("MT %.2f", order.getTotal()) + "\n" +
                        "Tempo estimado: " + order.getTempoEstimado() + " minutos")
                .setPositiveButton("Acompanhar Pedido", (dialog, which) -> {
                    Intent intent = new Intent(this, OrderTrackingActivity.class);
                    intent.putExtra("ORDER_ID", order.getId());
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Voltar ao Início", (dialog, which) -> {
                    Intent intent = new Intent(this, ClienteDashboardActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    startActivity(intent);
                    finish();
                })
                .setCancelable(false)
                .show();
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
