/*
package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Order;
import com.dombo.xhalungaapp.models.OrderItem;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MakeOrderActivity extends AppCompatActivity {

    private Spinner spinnerRestaurant, spinnerDeliveryType;
    private ListView listViewMenu;
    private TextView tvTotal;
    private Button btnAddToCart, btnPlaceOrder;
    private EditText etObservations, etDeliveryAddress;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;
    private List<OrderItem> cartItems;
    private List<Restaurant> restaurants;
    private double orderTotal = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_make_order);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);
        cartItems = new ArrayList<>();

        initializeComponents();
        setupClickListeners();
        loadRestaurants();
        loadMenuItems();
    }

    private void initializeComponents() {
        spinnerRestaurant = findViewById(R.id.spinnerRestaurant);
        spinnerDeliveryType = findViewById(R.id.spinnerDeliveryType);
        listViewMenu = findViewById(R.id.listViewMenu);
        tvTotal = findViewById(R.id.tvTotal);
        btnAddToCart = findViewById(R.id.btnAddToCart);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        etObservations = findViewById(R.id.etObservations);
        etDeliveryAddress = findViewById(R.id.etDeliveryAddress);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Fazer Pedido");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        // Configurar tipo de entrega
        String[] deliveryTypes = {"Delivery", "Retirada no Local"};
        ArrayAdapter<String> deliveryAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, deliveryTypes);
        deliveryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDeliveryType.setAdapter(deliveryAdapter);
    }

    private void setupClickListeners() {
        btnAddToCart.setOnClickListener(v -> {
            addToCart();
        });

        btnPlaceOrder.setOnClickListener(v -> {
            placeOrder();
        });

        spinnerDeliveryType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDeliveryOptions();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerRestaurant.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadMenuItems();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void loadRestaurants() {
        restaurants = databaseHelper.getAllRestaurants();

        if (restaurants.isEmpty()) {
            Toast.makeText(this, "Nenhum restaurante disponível", Toast.LENGTH_SHORT).show();
            return;
        }

        ArrayAdapter<Restaurant> restaurantAdapter = new ArrayAdapter<Restaurant>(this,
                android.R.layout.simple_spinner_item, restaurants) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Restaurant restaurant = restaurants.get(position);
                ((android.widget.TextView) view).setText(restaurant.getName());
                return view;
            }
        };
        restaurantAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRestaurant.setAdapter(restaurantAdapter);
    }

    private void loadMenuItems() {
        // TODO: Implementar carregamento real do cardápio do restaurante selecionado
        // Por enquanto, menu estático de exemplo
        String[] menuItems = {
                "Frango à Zambeziana - 350 MT",
                "Camarões Grelhados - 450 MT",
                "Matapa com Arroz - 280 MT",
                "Bife à Cafreal - 380 MT",
                "Salada de Polvo - 320 MT",
                "Coca-Cola 500ml - 60 MT",
                "Água Mineral - 40 MT"
        };

        ArrayAdapter<String> menuAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_multiple_choice, menuItems);
        listViewMenu.setAdapter(menuAdapter);
        listViewMenu.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);
    }

    private void addToCart() {
        int selectedPosition = listViewMenu.getCheckedItemPosition();
        if (selectedPosition == ListView.INVALID_POSITION) {
            Toast.makeText(this, "Selecione um item do menu", Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Implementar lógica real de adição ao carrinho
        String selectedItem = (String) listViewMenu.getAdapter().getItem(selectedPosition);

        OrderItem orderItem = new OrderItem();
        orderItem.setId(UUID.randomUUID().toString());
        orderItem.setProdutoNome(selectedItem);
        orderItem.setQuantidade(1);
        orderItem.setPrecoUnitario(350.0); // Preço exemplo
        orderItem.setSubtotal(350.0);

        cartItems.add(orderItem);
        updateTotal();

        Toast.makeText(this, "Item adicionado ao carrinho", Toast.LENGTH_SHORT).show();
    }

    private void placeOrder() {
        if (cartItems.isEmpty()) {
            Toast.makeText(this, "Adicione itens ao carrinho antes de fazer o pedido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (spinnerRestaurant.getSelectedItemPosition() == AdapterView.INVALID_POSITION) {
            Toast.makeText(this, "Selecione um restaurante", Toast.LENGTH_SHORT).show();
            return;
        }

        Restaurant selectedRestaurant = (Restaurant) spinnerRestaurant.getSelectedItem();
        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();

        if (deliveryType.equals("Delivery") && etDeliveryAddress.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Informe o endereço de entrega", Toast.LENGTH_SHORT).show();
            return;
        }

        Order order = new Order();
        order.setId(UUID.randomUUID().toString());
        order.setClienteId(sessionManager.getUserId());
        order.setRestauranteId(selectedRestaurant.getId());
        order.setTipoEntrega(deliveryType);
        order.setObservacoes(etObservations.getText().toString());
        order.setEnderecoEntrega(etDeliveryAddress.getText().toString());
        order.setItens(cartItems);
        order.setTotal(orderTotal);
        order.setStatus("PENDENTE");
        order.setDataPedido(new java.util.Date());

        // TODO: Salvar pedido no banco de dados
        // databaseHelper.addOrder(order);

        Toast.makeText(this, "Pedido realizado com sucesso!", Toast.LENGTH_SHORT).show();

        // Limpar carrinho
        cartItems.clear();
        updateTotal();
        etObservations.setText("");
        etDeliveryAddress.setText("");
        listViewMenu.clearChoices();
        ((ArrayAdapter) listViewMenu.getAdapter()).notifyDataSetChanged();
    }

    private void updateDeliveryOptions() {
        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();
        if (deliveryType.equals("Delivery")) {
            etDeliveryAddress.setVisibility(android.view.View.VISIBLE);
        } else {
            etDeliveryAddress.setVisibility(android.view.View.GONE);
        }
    }

    private void updateTotal() {
        orderTotal = 0.0;
        for (OrderItem item : cartItems) {
            orderTotal += item.getSubtotal();
        }
        tvTotal.setText("Total: " + orderTotal + " MT");

        btnPlaceOrder.setEnabled(!cartItems.isEmpty());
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Restaurant;
import java.util.List;

public class MakeOrderActivity extends AppCompatActivity {

    private Spinner spinnerRestaurant, spinnerDeliveryType;
    private EditText etDeliveryAddress, etObservations;
    private Button btnPlaceOrder;
    private TextView tvTotal;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_make_order);

        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupSpinners();
        setupClickListeners();
        loadRestaurants();
    }

    private void initializeComponents() {
        spinnerRestaurant = findViewById(R.id.spinnerRestaurant);
        spinnerDeliveryType = findViewById(R.id.spinnerDeliveryType);
        etDeliveryAddress = findViewById(R.id.etDeliveryAddress);
        etObservations = findViewById(R.id.etObservations);
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder);
        tvTotal = findViewById(R.id.tvTotal);

        // Configurar tipos de entrega
        ArrayAdapter<CharSequence> deliveryAdapter = ArrayAdapter.createFromResource(this,
                R.array.delivery_types, android.R.layout.simple_spinner_item);
        deliveryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDeliveryType.setAdapter(deliveryAdapter);

        // Mostrar/ocultar endereço baseado no tipo de entrega
        spinnerDeliveryType.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                String deliveryType = parent.getItemAtPosition(position).toString();
                etDeliveryAddress.setVisibility(deliveryType.equals("Entrega") ?
                        android.view.View.VISIBLE : android.view.View.GONE);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void setupSpinners() {
        // O spinner de restaurantes será preenchido no loadRestaurants()
    }

    private void setupClickListeners() {
        btnPlaceOrder.setOnClickListener(v -> {
            placeOrder();
        });
    }

    private void loadRestaurants() {
        List<Restaurant> restaurants = databaseHelper.getAllRestaurants();
        ArrayAdapter<Restaurant> adapter = new ArrayAdapter<Restaurant>(this,
                android.R.layout.simple_spinner_item, restaurants) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Restaurant restaurant = restaurants.get(position);
                ((android.widget.TextView) view).setText(restaurant.getName());
                return view;
            }
        };
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRestaurant.setAdapter(adapter);

        // Selecionar restaurante específico se veio de outra tela
        String restaurantId = getIntent().getStringExtra("RESTAURANT_ID");
        if (restaurantId != null) {
            for (int i = 0; i < restaurants.size(); i++) {
                if (restaurants.get(i).getId().equals(restaurantId)) {
                    spinnerRestaurant.setSelection(i);
                    break;
                }
            }
        }
    }

    private void placeOrder() {
        Restaurant selectedRestaurant = (Restaurant) spinnerRestaurant.getSelectedItem();
        String deliveryType = spinnerDeliveryType.getSelectedItem().toString();
        String deliveryAddress = etDeliveryAddress.getText().toString();
        String observations = etObservations.getText().toString();

        if (selectedRestaurant == null) {
            android.widget.Toast.makeText(this, "Selecione um restaurante", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        if (deliveryType.equals("Entrega") && deliveryAddress.isEmpty()) {
            android.widget.Toast.makeText(this, "Informe o endereço de entrega", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        // TODO: Implementar lógica de criação do pedido
        android.widget.Toast.makeText(this, "Pedido realizado com sucesso!", android.widget.Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
