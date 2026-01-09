/*


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OrderTrackingActivity extends AppCompatActivity {

    private TextView tvOrderNumber, tvOrderStatus, tvEstimatedTime, tvRestaurantName, tvOrderTotal;
    private ProgressBar progressBarTracking;
    private LinearLayout layoutStatusSteps;
    private Button btnContactRestaurant, btnContactDelivery, btnViewOrderDetails;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private Handler handler = new Handler();
    private Runnable statusUpdater;
    private String orderId;

    // Status do pedido em ordem
    private String[] statusSteps = {"PENDENTE", "CONFIRMADO", "PREPARANDO", "PRONTO", "ENTREGUE"};
    private String[] statusDescriptions = {
            "Pedido recebido",
            "Pedido confirmado pelo restaurante",
            "Em preparação",
            "Pronto para entrega/retirada",
            "Pedido entregue"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_tracking);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);
        orderId = getIntent().getStringExtra("ORDER_ID");

        if (orderId == null) {
            Toast.makeText(this, "Pedido não encontrado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        setupClickListeners();
        loadOrderData();
        startOrderTracking();
    }

    private void initializeComponents() {
        tvOrderNumber = findViewById(R.id.tvOrderNumber);
        tvOrderStatus = findViewById(R.id.tvOrderStatus);
        tvEstimatedTime = findViewById(R.id.tvEstimatedTime);
        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);
        progressBarTracking = findViewById(R.id.progressBarTracking);
        layoutStatusSteps = findViewById(R.id.layoutStatusSteps);
        btnContactRestaurant = findViewById(R.id.btnContactRestaurant);
        btnContactDelivery = findViewById(R.id.btnContactDelivery);
        btnViewOrderDetails = findViewById(R.id.btnViewOrderDetails);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Acompanhar Pedido");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        // Configurar progresso máximo
        progressBarTracking.setMax(statusSteps.length - 1);
        createStatusSteps();
    }

    private void loadOrderData() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            tvOrderNumber.setText("Pedido #" + order.getId().substring(0, 8));
            tvOrderStatus.setText("Status: " + order.getStatus());
            tvOrderTotal.setText(String.format("Total: %.2f MT", order.getTotal()));

            // Buscar nome do restaurante
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(order.getRestauranteId());
            if (restaurant != null) {
                tvRestaurantName.setText("Restaurante: " + restaurant.getName());
            }

            updateOrderStatus();
        } else {
            Toast.makeText(this, "Erro ao carregar dados do pedido", Toast.LENGTH_SHORT).show();
        }
    }

    private void createStatusSteps() {
        layoutStatusSteps.removeAllViews();

        for (int i = 0; i < statusSteps.length; i++) {
            // Criar layout programaticamente se o XML não existir
            LinearLayout stepLayout = new LinearLayout(this);
            stepLayout.setOrientation(LinearLayout.HORIZONTAL);
            stepLayout.setPadding(16, 16, 16, 16);

            // Ícone
            ImageView ivStepIcon = new ImageView(this);
            ivStepIcon.setId(View.generateViewId());
            LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(48, 48);
            iconParams.setMargins(0, 0, 16, 0);
            ivStepIcon.setLayoutParams(iconParams);

            // Textos
            LinearLayout textLayout = new LinearLayout(this);
            textLayout.setOrientation(LinearLayout.VERTICAL);
            textLayout.setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));

            TextView tvStepName = new TextView(this);
            tvStepName.setId(View.generateViewId());
            tvStepName.setText(statusSteps[i]);
            tvStepName.setTextSize(16);
            tvStepName.setTypeface(tvStepName.getTypeface(), Typeface.BOLD);

            TextView tvStepDescription = new TextView(this);
            tvStepDescription.setId(View.generateViewId());
            tvStepDescription.setText(statusDescriptions[i]);
            tvStepDescription.setTextSize(14);
            tvStepDescription.setTextColor(getResources().getColor(android.R.color.darker_gray));

            textLayout.addView(tvStepName);
            textLayout.addView(tvStepDescription);

            stepLayout.addView(ivStepIcon);
            stepLayout.addView(textLayout);

            // Adicionar à view principal
            layoutStatusSteps.addView(stepLayout);

            // Adicionar divisor (exceto para o último item)
            if (i < statusSteps.length - 1) {
                View divider = new View(this);
                divider.setLayoutParams(new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        2
                ));
                divider.setBackgroundColor(getResources().getColor(android.R.color.darker_gray));
                layoutStatusSteps.addView(divider);
            }
        }
    }

    private void setupClickListeners() {
        btnContactRestaurant.setOnClickListener(v -> contactRestaurant());
        btnContactDelivery.setOnClickListener(v -> contactDelivery());
        btnViewOrderDetails.setOnClickListener(v -> viewOrderDetails());
    }

    private void startOrderTracking() {
        statusUpdater = new Runnable() {
            @Override
            public void run() {
                updateOrderStatus();
                handler.postDelayed(this, 30000); // Atualizar a cada 30 segundos
            }
        };
        handler.post(statusUpdater);
    }

    private void updateOrderStatus() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            String currentStatus = order.getStatus();
            int currentStep = getStatusStep(currentStatus);

            progressBarTracking.setProgress(currentStep);
            tvOrderStatus.setText("Status: " + currentStatus);

            updateStepIndicators(currentStep);
            updateEstimatedTime(currentStep, order.getTempoEstimado());

            // Parar atualizações se o pedido foi entregue
            if (currentStatus.equals("ENTREGUE")) {
                handler.removeCallbacks(statusUpdater);
                btnContactDelivery.setEnabled(false);
            }
        }
    }

    private int getStatusStep(String status) {
        for (int i = 0; i < statusSteps.length; i++) {
            if (statusSteps[i].equals(status)) {
                return i;
            }
        }
        return 0;
    }

    private void updateStepIndicators(int currentStep) {
        for (int i = 0; i < layoutStatusSteps.getChildCount(); i += 2) { // Pular os divisores
            View stepView = layoutStatusSteps.getChildAt(i);
            if (stepView instanceof LinearLayout) {
                LinearLayout stepLayout = (LinearLayout) stepView;
                ImageView ivStepIcon = (ImageView) stepLayout.getChildAt(0);
                LinearLayout textLayout = (LinearLayout) stepLayout.getChildAt(1);
                TextView tvStepName = (TextView) textLayout.getChildAt(0);
                TextView tvStepDescription = (TextView) textLayout.getChildAt(1);

                int stepIndex = i / 2;
                if (stepIndex <= currentStep) {
                    // Passo concluído
                    ivStepIcon.setImageResource(android.R.drawable.presence_online);
                    ivStepIcon.setColorFilter(getResources().getColor(android.R.color.holo_green_dark));
                    tvStepName.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                } else if (stepIndex == currentStep + 1) {
                    // Próximo passo
                    ivStepIcon.setImageResource(android.R.drawable.presence_away);
                    ivStepIcon.setColorFilter(getResources().getColor(android.R.color.holo_orange_dark));
                    tvStepName.setTextColor(getResources().getColor(android.R.color.holo_orange_dark));
                } else {
                    // Passos futuros
                    ivStepIcon.setImageResource(android.R.drawable.presence_invisible);
                    ivStepIcon.setColorFilter(getResources().getColor(android.R.color.darker_gray));
                    tvStepName.setTextColor(getResources().getColor(android.R.color.darker_gray));
                }
            }
        }
    }

    private void updateEstimatedTime(int currentStep, int tempoEstimado) {
        if (tempoEstimado > 0) {
            String estimatedTime = new SimpleDateFormat("HH:mm", Locale.getDefault())
                    .format(new Date(System.currentTimeMillis() + tempoEstimado * 60000));

            tvEstimatedTime.setText("Previsão de entrega: " + estimatedTime +
                    " (" + tempoEstimado + " minutos)");
        } else {
            int remainingTime = (statusSteps.length - currentStep - 1) * 10; // 10min por etapa
            String estimatedTime = new SimpleDateFormat("HH:mm", Locale.getDefault())
                    .format(new Date(System.currentTimeMillis() + remainingTime * 60000));

            tvEstimatedTime.setText("Previsão de entrega: " + estimatedTime +
                    " (" + remainingTime + " minutos)");
        }
    }

    private void contactRestaurant() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(order.getRestauranteId());
            if (restaurant != null && restaurant.getPhone() != null) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(android.net.Uri.parse("tel:" + restaurant.getPhone()));
                startActivity(intent);
            } else {
                Toast.makeText(this, "Telefone do restaurante não disponível", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void contactDelivery() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null && order.getEntregadorId() != null) {
            com.dombo.xhalungaapp.models.User entregador = databaseHelper.getUserById(order.getEntregadorId());
            if (entregador != null && entregador.getTelefone() != null) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(android.net.Uri.parse("tel:" + entregador.getTelefone()));
                startActivity(intent);
            } else {
                Toast.makeText(this, "Entregador ainda não atribuído", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Entregador ainda não atribuído", Toast.LENGTH_SHORT).show();
        }
    }

    private void viewOrderDetails() {
        Intent intent = new Intent(this, OrderDetailsActivity.class);
        intent.putExtra("ORDER_ID", orderId);
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && statusUpdater != null) {
            handler.removeCallbacks(statusUpdater);
        }
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

 */


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.models.User;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OrderTrackingActivity extends AppCompatActivity {

    private TextView tvOrderNumber, tvOrderStatus, tvEstimatedTime, tvRestaurantName, tvOrderTotal;
    private TextView tvLastUpdate, tvDeliveryPersonName, tvDeliveryPersonVehicle;
    private ProgressBar progressBarTracking;
    private LinearLayout layoutStatusSteps;
    private MaterialButton btnContactRestaurant, btnContactDelivery, btnViewOrderDetails;
    private MaterialCardView cardDeliveryPerson;
    private DatabaseHelper databaseHelper;
    private Handler handler = new Handler();
    private Runnable statusUpdater;
    private String orderId;

    // Status do pedido em ordem
    private String[] statusSteps = {"PENDENTE", "CONFIRMADO", "PREPARANDO", "PRONTO", "ENTREGUE"};
    private String[] statusDescriptions = {
            "Pedido recebido",
            "Pedido confirmado pelo restaurante",
            "Em preparação",
            "Pronto para entrega/retirada",
            "Pedido entregue"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_tracking);

        databaseHelper = new DatabaseHelper(this);
        orderId = getIntent().getStringExtra("ORDER_ID");

        if (orderId == null) {
            android.widget.Toast.makeText(this, "Pedido não encontrado", android.widget.Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        setupClickListeners();
        loadOrderData();
        createStatusSteps();
        startOrderTracking();
    }

    private void initializeComponents() {
        tvOrderNumber = findViewById(R.id.tvOrderNumber);
        tvOrderStatus = findViewById(R.id.tvOrderStatus);
        tvEstimatedTime = findViewById(R.id.tvEstimatedTime);
        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);
        tvLastUpdate = findViewById(R.id.tvLastUpdate);
        tvDeliveryPersonName = findViewById(R.id.tvDeliveryPersonName);
        tvDeliveryPersonVehicle = findViewById(R.id.tvDeliveryPersonVehicle);

        progressBarTracking = findViewById(R.id.progressBarTracking);
        layoutStatusSteps = findViewById(R.id.layoutStatusSteps);
        cardDeliveryPerson = findViewById(R.id.cardDeliveryPerson);

        btnContactRestaurant = findViewById(R.id.btnContactRestaurant);
        btnContactDelivery = findViewById(R.id.btnContactDelivery);
        btnViewOrderDetails = findViewById(R.id.btnViewOrderDetails);

        // Configurar progresso máximo
        progressBarTracking.setMax(statusSteps.length - 1);
    }

    private void setupClickListeners() {
        btnContactRestaurant.setOnClickListener(v -> contactRestaurant());
        btnContactDelivery.setOnClickListener(v -> contactDelivery());
        btnViewOrderDetails.setOnClickListener(v -> viewOrderDetails());

        // Botão de contatar entregador dentro do card
        MaterialButton btnContactDeliveryPerson = findViewById(R.id.btnContactDelivery);
        btnContactDeliveryPerson.setOnClickListener(v -> contactDelivery());
    }

    private void loadOrderData() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            tvOrderNumber.setText("Pedido #" + order.getId().substring(0, 8));
            tvOrderStatus.setText("Status: " + getStatusText(order.getStatus()));
            tvOrderTotal.setText(String.format("Total: %.2f MT", order.getTotal()));

            // Buscar nome do restaurante
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(order.getRestauranteId());
            if (restaurant != null) {
                tvRestaurantName.setText("Restaurante: " + restaurant.getName());
            }

            // Informações do entregador
            if (order.getEntregadorId() != null) {
                User deliveryPerson = databaseHelper.getUserById(order.getEntregadorId());
                if (deliveryPerson != null) {
                    tvDeliveryPersonName.setText(deliveryPerson.getNome() + " " + deliveryPerson.getApelido());
                    tvDeliveryPersonVehicle.setText("Moto • ABC-1234"); // Exemplo
                    cardDeliveryPerson.setVisibility(View.VISIBLE);
                }
            } else {
                cardDeliveryPerson.setVisibility(View.GONE);
            }

            updateOrderStatus();
            updateLastUpdateTime();
        } else {
            android.widget.Toast.makeText(this, "Erro ao carregar dados do pedido", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void createStatusSteps() {
        layoutStatusSteps.removeAllViews();

        for (int i = 0; i < statusSteps.length; i++) {
            View stepView = getLayoutInflater().inflate(R.layout.item_status_step, layoutStatusSteps, false);

            TextView tvStepName = stepView.findViewById(R.id.tvStepName);
            TextView tvStepDescription = stepView.findViewById(R.id.tvStepDescription);
            View stepIndicator = stepView.findViewById(R.id.stepIndicator);
            View stepConnector = stepView.findViewById(R.id.stepConnector);

            tvStepName.setText(statusSteps[i]);
            tvStepDescription.setText(statusDescriptions[i]);

            // Ocultar conector do último item
            if (i == statusSteps.length - 1) {
                stepConnector.setVisibility(View.GONE);
            }

            layoutStatusSteps.addView(stepView);
        }
    }

    private void startOrderTracking() {
        statusUpdater = new Runnable() {
            @Override
            public void run() {
                updateOrderStatus();
                updateLastUpdateTime();
                handler.postDelayed(this, 30000); // Atualizar a cada 30 segundos
            }
        };
        handler.post(statusUpdater);
    }

    private void updateOrderStatus() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            String currentStatus = order.getStatus();
            int currentStep = getStatusStep(currentStatus);

            progressBarTracking.setProgress(currentStep);
            tvOrderStatus.setText("Status: " + getStatusText(currentStatus));

            updateStepIndicators(currentStep);
            updateEstimatedTime(currentStep, order.getTempoEstimado());

            // Parar atualizações se o pedido foi entregue
            if (currentStatus.equals("ENTREGUE")) {
                handler.removeCallbacks(statusUpdater);
                btnContactDelivery.setEnabled(false);
            }
        }
    }

    private void updateStepIndicators(int currentStep) {
        for (int i = 0; i < layoutStatusSteps.getChildCount(); i++) {
            View stepView = layoutStatusSteps.getChildAt(i);
            TextView tvStepName = stepView.findViewById(R.id.tvStepName);
            View stepIndicator = stepView.findViewById(R.id.stepIndicator);
            View stepConnector = stepView.findViewById(R.id.stepConnector);

            if (i <= currentStep) {
                // Passo concluído
                stepIndicator.setBackgroundColor(getColor(android.R.color.holo_green_dark));
                tvStepName.setTextColor(getColor(android.R.color.holo_green_dark));
            } else if (i == currentStep + 1) {
                // Próximo passo
                stepIndicator.setBackgroundColor(getColor(android.R.color.holo_orange_dark));
                tvStepName.setTextColor(getColor(android.R.color.holo_orange_dark));
            } else {
                // Passos futuros
                stepIndicator.setBackgroundColor(getColor(android.R.color.darker_gray));
                tvStepName.setTextColor(getColor(android.R.color.darker_gray));
            }
        }
    }

    private void updateEstimatedTime(int currentStep, int tempoEstimado) {
        if (tempoEstimado > 0) {
            String estimatedTime = new SimpleDateFormat("HH:mm", Locale.getDefault())
                    .format(new Date(System.currentTimeMillis() + tempoEstimado * 60000));

            tvEstimatedTime.setText("Previsão de entrega: " + estimatedTime +
                    " (" + tempoEstimado + " minutos)");
        } else {
            int remainingTime = (statusSteps.length - currentStep - 1) * 10; // 10min por etapa
            String estimatedTime = new SimpleDateFormat("HH:mm", Locale.getDefault())
                    .format(new Date(System.currentTimeMillis() + remainingTime * 60000));

            tvEstimatedTime.setText("Previsão de entrega: " + estimatedTime +
                    " (" + remainingTime + " minutos)");
        }
    }

    private void updateLastUpdateTime() {
        tvLastUpdate.setText("Atualizado: " + new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()));
    }

    private int getStatusStep(String status) {
        for (int i = 0; i < statusSteps.length; i++) {
            if (statusSteps[i].equals(status)) {
                return i;
            }
        }
        return 0;
    }

    private String getStatusText(String status) {
        switch (status) {
            case "PENDENTE": return "Pendente";
            case "CONFIRMADO": return "Confirmado";
            case "PREPARANDO": return "Preparando";
            case "PRONTO": return "Pronto";
            case "ENTREGUE": return "Entregue";
            default: return status;
        }
    }

    private void contactRestaurant() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null) {
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(order.getRestauranteId());
            if (restaurant != null && restaurant.getPhone() != null) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(android.net.Uri.parse("tel:" + restaurant.getPhone()));
                startActivity(intent);
            } else {
                android.widget.Toast.makeText(this, "Telefone do restaurante não disponível", android.widget.Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void contactDelivery() {
        Order order = databaseHelper.getOrderById(orderId);
        if (order != null && order.getEntregadorId() != null) {
            User entregador = databaseHelper.getUserById(order.getEntregadorId());
            if (entregador != null && entregador.getTelefone() != null) {
                Intent intent = new Intent(Intent.ACTION_DIAL);
                intent.setData(android.net.Uri.parse("tel:" + entregador.getTelefone()));
                startActivity(intent);
            } else {
                android.widget.Toast.makeText(this, "Entregador ainda não atribuído", android.widget.Toast.LENGTH_SHORT).show();
            }
        } else {
            android.widget.Toast.makeText(this, "Entregador ainda não atribuído", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void viewOrderDetails() {
        Intent intent = new Intent(this, OrderDetailsActivity.class);
        intent.putExtra("ORDER_ID", orderId);
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && statusUpdater != null) {
            handler.removeCallbacks(statusUpdater);
        }
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
