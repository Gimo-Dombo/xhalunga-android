/*

package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.CartAdapter;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCart;
    private TextView tvEmptyCart, tvTotal;
    private Button btnContinueShopping, btnCheckout;
    private CartAdapter adapter;
    private List<Object> cartItems; // TODO: Substituir por modelo real de carrinho

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        initializeComponents();
        setupRecyclerView();
        setupClickListeners();
        loadCartItems();
    }

    private void initializeComponents() {
        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        tvEmptyCart = findViewById(R.id.tvEmptyCart);
        tvTotal = findViewById(R.id.tvTotal);
        btnContinueShopping = findViewById(R.id.btnContinueShopping);
        btnCheckout = findViewById(R.id.btnCheckout);
    }

    private void setupRecyclerView() {
        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        cartItems = new ArrayList<>();
        adapter = new CartAdapter(cartItems);
        recyclerViewCart.setAdapter(adapter);
    }

    private void setupClickListeners() {
        btnContinueShopping.setOnClickListener(v -> {
            finish();
        });

        btnCheckout.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                android.widget.Toast.makeText(this, "Carrinho vazio", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }
            startActivity(new Intent(this, CheckoutActivity.class));
        });
    }

    private void loadCartItems() {
        // TODO: Carregar itens reais do carrinho
        if (cartItems.isEmpty()) {
            showEmptyState();
        } else {
            showCartItems();
            updateTotal();
        }
    }

    private void showEmptyState() {
        tvEmptyCart.setVisibility(android.view.View.VISIBLE);
        recyclerViewCart.setVisibility(android.view.View.GONE);
        tvTotal.setVisibility(android.view.View.GONE);
        btnCheckout.setEnabled(false);
    }

    private void showCartItems() {
        tvEmptyCart.setVisibility(android.view.View.GONE);
        recyclerViewCart.setVisibility(android.view.View.VISIBLE);
        tvTotal.setVisibility(android.view.View.VISIBLE);
        btnCheckout.setEnabled(true);
    }

    private void updateTotal() {
        // TODO: Calcular total real
        double total = 0.0;
        tvTotal.setText(String.format("Total: %.2f MT", total));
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
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.CartAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.OrderItem;
import com.dombo.xhalungaapp.utils.CartManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCart;
    private TextView tvEmptyCart, tvSubtotal, tvDeliveryFee, tvDiscount, tvTotal;
    private MaterialButton btnContinueShopping, btnCheckout;
    private LinearLayout layoutCartItems, layoutOrderSummary;
    private MaterialCardView cardOrderSummary;
    private BottomNavigationView bottomNavigation;
    private CartAdapter adapter;
    private CartManager cartManager;
    private DatabaseHelper databaseHelper;
    private String restaurantId;
    private String restaurantName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        cartManager = new CartManager(this);
        databaseHelper = new DatabaseHelper(this);

        // Receber dados do restaurante
        Intent intent = getIntent();
        restaurantName = intent.getStringExtra("RESTAURANT_NAME");
        restaurantId = intent.getStringExtra("RESTAURANT_ID");

        initializeComponents();
        setupRecyclerView();
        setupBottomNavigation();
        setupClickListeners();
        loadCartItems();
        updateOrderSummary();
    }

    private void initializeComponents() {
        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        tvEmptyCart = findViewById(R.id.tvEmptyCart);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvDeliveryFee = findViewById(R.id.tvDeliveryFee);
        tvDiscount = findViewById(R.id.tvDiscount);
        tvTotal = findViewById(R.id.tvTotal);

        btnContinueShopping = findViewById(R.id.btnContinueShopping);
        btnCheckout = findViewById(R.id.btnCheckout);

        layoutCartItems = findViewById(R.id.layoutCartItems);
        layoutOrderSummary = findViewById(R.id.layoutOrderSummary);
        cardOrderSummary = findViewById(R.id.cardOrderSummary);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Configurar toolbar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Meu Carrinho");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
    }

    private void setupRecyclerView() {
        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        List<OrderItem> cartItems = cartManager.getCartItems();
        adapter = new CartAdapter(cartItems);
        recyclerViewCart.setAdapter(adapter);
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                startActivity(new Intent(this, ClienteDashboardActivity.class));
                return true;
            } else if (itemId == R.id.navigation_orders) {
                startActivity(new Intent(this, MyOrdersActivity.class));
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
    }

    private void setupClickListeners() {
        btnContinueShopping.setOnClickListener(v -> {
            if (restaurantId != null) {
                // Voltar para o restaurante específico
                Intent intent = new Intent(this, RestaurantDetailActivity.class);
                intent.putExtra("RESTAURANT_ID", restaurantId);
                startActivity(intent);
            } else {
                // Voltar para lista de restaurantes
                startActivity(new Intent(this, RestaurantsActivity.class));
            }
        });

        btnCheckout.setOnClickListener(v -> {
            if (cartManager.hasItems()) {
                proceedToCheckout();
            } else {
                android.widget.Toast.makeText(this, "Carrinho vazio", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadCartItems() {
        List<OrderItem> cartItems = cartManager.getCartItems();
        if (cartItems.isEmpty()) {
            showEmptyState();
        } else {
            showCartItems();
        }
    }

    private void showEmptyState() {
        tvEmptyCart.setVisibility(View.VISIBLE);
        recyclerViewCart.setVisibility(View.GONE);
        cardOrderSummary.setVisibility(View.GONE);
        btnCheckout.setEnabled(false);
    }

    private void showCartItems() {
        tvEmptyCart.setVisibility(View.GONE);
        recyclerViewCart.setVisibility(View.VISIBLE);
        cardOrderSummary.setVisibility(View.VISIBLE);
        btnCheckout.setEnabled(true);
    }

    private void updateOrderSummary() {
        double subtotal = cartManager.getCartTotal();
        double deliveryFee = calculateDeliveryFee();
        double discount = calculateDiscount(subtotal);
        double total = subtotal + deliveryFee - discount;

        tvSubtotal.setText(String.format("MT %.2f", subtotal));
        tvDeliveryFee.setText(String.format("MT %.2f", deliveryFee));
        tvDiscount.setText(String.format("- MT %.2f", discount));
        tvTotal.setText(String.format("MT %.2f", total));
    }

    private double calculateDeliveryFee() {
        // TODO: Calcular taxa de entrega baseada no restaurante
        if (restaurantId != null) {
            com.dombo.xhalungaapp.models.Restaurant restaurant = databaseHelper.getRestaurantById(restaurantId);
            if (restaurant != null) {
                return restaurant.getDeliveryFee();
            }
        }
        return 100.0; // Taxa padrão
    }

    private double calculateDiscount(double subtotal) {
        // TODO: Implementar sistema de descontos
        return 0.0;
    }

    private void proceedToCheckout() {
        Intent intent = new Intent(this, CheckoutActivity.class);
        if (restaurantId != null) {
            intent.putExtra("RESTAURANT_ID", restaurantId);
            intent.putExtra("RESTAURANT_NAME", restaurantName);
        }
        startActivity(intent);
    }

    // Método para atualizar o carrinho quando um item é modificado
    public void onCartItemUpdated() {
        loadCartItems();
        updateOrderSummary();
        adapter.notifyDataSetChanged();
    }

    // Método para remover item do carrinho
    public void removeCartItem(int position) {
        List<OrderItem> cartItems = cartManager.getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            OrderItem item = cartItems.get(position);
            cartManager.removeFromCart(item.getMenuItemId());
            onCartItemUpdated();
        }
    }

    // Método para atualizar quantidade do item
    public void updateItemQuantity(int position, int newQuantity) {
        List<OrderItem> cartItems = cartManager.getCartItems();
        if (position >= 0 && position < cartItems.size()) {
            OrderItem item = cartItems.get(position);
            cartManager.updateItemQuantity(item.getMenuItemId(), newQuantity);
            onCartItemUpdated();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCartItems();
        updateOrderSummary();
        bottomNavigation.setSelectedItemId(R.id.navigation_restaurants);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
