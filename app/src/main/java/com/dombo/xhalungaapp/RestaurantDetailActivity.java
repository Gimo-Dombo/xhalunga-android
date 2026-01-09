/*


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.MenuAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.MenuItem;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.utils.CartManager;
import java.util.List;

public class RestaurantDetailActivity extends AppCompatActivity {

    private TextView tvRestaurantName, tvRestaurantDescription, tvRestaurantAddress;
    private TextView tvRestaurantRating, tvCategory;
    private RecyclerView recyclerViewMenu;
    private Button btnViewCart, btnBack;
    private DatabaseHelper databaseHelper;
    private CartManager cartManager;
    private String restaurantId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant_detail);

        databaseHelper = new DatabaseHelper(this);
        cartManager = new CartManager(this);
        restaurantId = getIntent().getStringExtra("RESTAURANT_ID");

        if (restaurantId == null) {
            Toast.makeText(this, "Restaurante não encontrado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        loadRestaurantDetails();
        loadMenuItems();
    }

    private void initializeComponents() {
        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvRestaurantDescription = findViewById(R.id.tvRestaurantDescription);
        tvRestaurantAddress = findViewById(R.id.tvRestaurantAddress);
        tvRestaurantRating = findViewById(R.id.tvRestaurantRating);
        tvCategory = findViewById(R.id.tvCategory);
        recyclerViewMenu = findViewById(R.id.recyclerViewMenu);
        btnViewCart = findViewById(R.id.btnViewCart);
        btnBack = findViewById(R.id.btnBack);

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

        recyclerViewMenu.setLayoutManager(new LinearLayoutManager(this));

        btnBack.setOnClickListener(v -> finish());
        btnViewCart.setOnClickListener(v -> viewCart());

        updateCartButton();
    }

    private void loadRestaurantDetails() {
        Restaurant restaurant = databaseHelper.getRestaurantById(restaurantId);
        if (restaurant != null) {
            tvRestaurantName.setText(restaurant.getName());
            tvRestaurantDescription.setText(restaurant.getDescription());
            tvRestaurantAddress.setText(restaurant.getAddress());
            tvRestaurantRating.setText(String.format("⭐ %.1f", restaurant.getRating()));
            tvCategory.setText(restaurant.getCategory());

            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(restaurant.getName());
            }
        } else {
            Toast.makeText(this, "Erro ao carregar dados do restaurante", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadMenuItems() {
        List<MenuItem> menuItems = databaseHelper.getMenuItemsByRestaurant(restaurantId);
        if (menuItems != null && !menuItems.isEmpty()) {
            MenuAdapter adapter = new MenuAdapter(menuItems, new MenuAdapter.OnMenuItemClickListener() {
                @Override
                public void onMenuItemClick(MenuItem menuItem) {
                    showAddToCartDialog(menuItem);
                }

                @Override
                public void onAddToCartClick(MenuItem menuItem) {
                    showAddToCartDialog(menuItem);
                }
            });
            recyclerViewMenu.setAdapter(adapter);
        } else {
            Toast.makeText(this, "Nenhum item disponível no menu", Toast.LENGTH_SHORT).show();
        }
    }

    private void showAddToCartDialog(MenuItem menuItem) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Adicionar ao Carrinho");
        builder.setMessage(menuItem.getNome() + "\n" + menuItem.getDescricao() +
                "\n\nPreço: MT " + menuItem.getPreco());

        // View personalizada para quantidade
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_to_cart, null);
        builder.setView(dialogView);

        EditText etQuantity = dialogView.findViewById(R.id.etQuantity);
        EditText etObservations = dialogView.findViewById(R.id.etObservations);

        builder.setPositiveButton("Adicionar", (dialog, which) -> {
            try {
                int quantity = Integer.parseInt(etQuantity.getText().toString());
                if (quantity > 0) {
                    String observations = etObservations.getText().toString();

                    // Adicionar ao carrinho
                    boolean added = cartManager.addItemToCart(
                            menuItem.getId(),
                            menuItem.getNome(),
                            menuItem.getPreco(),
                            quantity,
                            restaurantId,
                            tvRestaurantName.getText().toString()
                    );

                    if (added) {
                        Toast.makeText(this, "Item adicionado ao carrinho!", Toast.LENGTH_SHORT).show();
                        updateCartButton();
                    } else {
                        Toast.makeText(this, "Erro ao adicionar item", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(this, "Quantidade deve ser maior que zero", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Quantidade inválida", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void updateCartButton() {
        int itemCount = cartManager.getItemCount();
        if (itemCount > 0) {
            btnViewCart.setText("Ver Carrinho (" + itemCount + ")");
            btnViewCart.setVisibility(View.VISIBLE);
        } else {
            btnViewCart.setVisibility(View.GONE);
        }
    }

    private void viewCart() {
        Intent intent = new Intent(this, CartActivity.class);
        intent.putExtra("RESTAURANT_ID", restaurantId);
        intent.putExtra("RESTAURANT_NAME", tvRestaurantName.getText().toString());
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
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.MenuAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.MenuItem;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.utils.CartManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class RestaurantDetailActivity extends AppCompatActivity {

    private TextView tvRestaurantName, tvRestaurantDescription, tvRestaurantAddress;
    private TextView tvRestaurantRating, tvCategory, tvDeliveryInfo;
    private RecyclerView recyclerViewMenu;
    private MaterialButton btnViewCart, btnFilter;
    private MaterialCardView cardHeader;
    private LinearLayout layoutFilters;
    private Spinner spinnerCategory, spinnerSort;
    private EditText etSearch;
    private BottomNavigationView bottomNavigation;
    private DatabaseHelper databaseHelper;
    private CartManager cartManager;
    private String restaurantId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant_detail);

        databaseHelper = new DatabaseHelper(this);
        cartManager = new CartManager(this);
        restaurantId = getIntent().getStringExtra("RESTAURANT_ID");

        if (restaurantId == null) {
            android.widget.Toast.makeText(this, "Restaurante não encontrado", android.widget.Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        setupRecyclerView();
        setupFilters();
        setupBottomNavigation();
        loadRestaurantDetails();
        loadMenuItems();
        updateCartButton();
    }

    private void initializeComponents() {
        tvRestaurantName = findViewById(R.id.tvRestaurantName);
        tvRestaurantDescription = findViewById(R.id.tvRestaurantDescription);
        tvRestaurantAddress = findViewById(R.id.tvRestaurantAddress);
        tvRestaurantRating = findViewById(R.id.tvRestaurantRating);
        tvCategory = findViewById(R.id.tvCategory);
        tvDeliveryInfo = findViewById(R.id.tvDeliveryInfo);

        recyclerViewMenu = findViewById(R.id.recyclerViewMenu);
        btnViewCart = findViewById(R.id.btnViewCart);
        btnFilter = findViewById(R.id.btnFilter);

        cardHeader = findViewById(R.id.cardHeader);
        layoutFilters = findViewById(R.id.layoutFilters);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerSort = findViewById(R.id.spinnerSort);
        etSearch = findViewById(R.id.etSearch);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        setupClickListeners();
    }

    private void setupRecyclerView() {
        recyclerViewMenu.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupFilters() {
        // Configurar spinner de categorias
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.menu_categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        // Configurar spinner de ordenação
        ArrayAdapter<CharSequence> sortAdapter = ArrayAdapter.createFromResource(this,
                R.array.sort_options, android.R.layout.simple_spinner_item);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        // Listeners para filtros
        spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterMenuItems();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        spinnerSort.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                sortMenuItems();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Listener para busca
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMenuItems();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Toggle dos filtros
        btnFilter.setOnClickListener(v -> {
            if (layoutFilters.getVisibility() == View.VISIBLE) {
                layoutFilters.setVisibility(View.GONE);
            } else {
                layoutFilters.setVisibility(View.VISIBLE);
            }
        });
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
                // Já está nos restaurantes
                return true;
            } else if (itemId == R.id.navigation_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return false;
        });

        // Marcar restaurantes como selecionado
        bottomNavigation.setSelectedItemId(R.id.navigation_restaurants);
    }

    private void setupClickListeners() {
        btnViewCart.setOnClickListener(v -> viewCart());

        // Botão de favoritos no header
        MaterialButton btnFavorite = findViewById(R.id.btnFavorite);
        btnFavorite.setOnClickListener(v -> toggleFavorite());
    }

    private void loadRestaurantDetails() {
        Restaurant restaurant = databaseHelper.getRestaurantById(restaurantId);
        if (restaurant != null) {
            tvRestaurantName.setText(restaurant.getName());
            tvRestaurantDescription.setText(restaurant.getDescription());
            tvRestaurantAddress.setText(restaurant.getAddress());
            tvRestaurantRating.setText(String.format("⭐ %.1f", restaurant.getRating()));
            tvCategory.setText(restaurant.getCategory());

            // Informações de entrega
            String deliveryInfo = String.format("Entrega: MT %.2f • Mínimo: MT %.2f",
                    restaurant.getDeliveryFee(), restaurant.getMinOrder());
            tvDeliveryInfo.setText(deliveryInfo);

            // Configurar toolbar
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(restaurant.getName());
            }
        } else {
            android.widget.Toast.makeText(this, "Erro ao carregar dados do restaurante", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void loadMenuItems() {
        List<MenuItem> menuItems = databaseHelper.getMenuItemsByRestaurant(restaurantId);
        if (menuItems != null && !menuItems.isEmpty()) {
            MenuAdapter adapter = new MenuAdapter(menuItems, new MenuAdapter.OnMenuItemClickListener() {
                @Override
                public void onMenuItemClick(MenuItem menuItem) {
                    showMenuItemDetails(menuItem);
                }

                @Override
                public void onAddToCartClick(MenuItem menuItem) {
                    showAddToCartDialog(menuItem);
                }
            });
            recyclerViewMenu.setAdapter(adapter);
        } else {
            // Mostrar estado vazio
            showEmptyMenuState();
        }
    }

    private void filterMenuItems() {
        String categoryFilter = spinnerCategory.getSelectedItem().toString();
        String searchText = etSearch.getText().toString().toLowerCase();

        List<MenuItem> allItems = databaseHelper.getMenuItemsByRestaurant(restaurantId);
        List<MenuItem> filteredItems = new java.util.ArrayList<>();

        for (MenuItem item : allItems) {
            boolean matchesCategory = categoryFilter.equals("Todas as Categorias") ||
                    item.getCategoria().equals(categoryFilter);

            boolean matchesSearch = searchText.isEmpty() ||
                    item.getNome().toLowerCase().contains(searchText) ||
                    (item.getDescricao() != null && item.getDescricao().toLowerCase().contains(searchText));

            if (matchesCategory && matchesSearch && item.isDisponivel()) {
                filteredItems.add(item);
            }
        }

        MenuAdapter adapter = new MenuAdapter(filteredItems, new MenuAdapter.OnMenuItemClickListener() {
            @Override
            public void onMenuItemClick(MenuItem menuItem) {
                showMenuItemDetails(menuItem);
            }

            @Override
            public void onAddToCartClick(MenuItem menuItem) {
                showAddToCartDialog(menuItem);
            }
        });

        recyclerViewMenu.setAdapter(adapter);

        // Mostrar estado vazio se não houver itens
        if (filteredItems.isEmpty()) {
            showEmptyFilterState();
        }
    }

    private void sortMenuItems() {
        String sortOption = spinnerSort.getSelectedItem().toString();
        // TODO: Implementar ordenação por preço, popularidade, etc.
    }

    private void showMenuItemDetails(MenuItem menuItem) {
        // TODO: Implementar diálogo de detalhes do item
        showAddToCartDialog(menuItem);
    }

    private void showAddToCartDialog(MenuItem menuItem) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Adicionar ao Carrinho");

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_to_cart, null);
        builder.setView(dialogView);

        TextView tvItemName = dialogView.findViewById(R.id.tvItemName);
        TextView tvItemPrice = dialogView.findViewById(R.id.tvItemPrice);
        EditText etQuantity = dialogView.findViewById(R.id.etQuantity);
        EditText etObservations = dialogView.findViewById(R.id.etObservations);
        MaterialButton btnDecrease = dialogView.findViewById(R.id.btnDecrease);
        MaterialButton btnIncrease = dialogView.findViewById(R.id.btnIncrease);

        tvItemName.setText(menuItem.getNome());
        tvItemPrice.setText(String.format("MT %.2f", menuItem.getPreco()));
        etQuantity.setText("1");

        // Controles de quantidade
        btnDecrease.setOnClickListener(v -> {
            int quantity = Integer.parseInt(etQuantity.getText().toString());
            if (quantity > 1) {
                etQuantity.setText(String.valueOf(quantity - 1));
            }
        });

        btnIncrease.setOnClickListener(v -> {
            int quantity = Integer.parseInt(etQuantity.getText().toString());
            etQuantity.setText(String.valueOf(quantity + 1));
        });

        builder.setPositiveButton("Adicionar", (dialog, which) -> {
            try {
                int quantity = Integer.parseInt(etQuantity.getText().toString());
                if (quantity > 0) {
                    String observations = etObservations.getText().toString();

                    // Adicionar ao carrinho
                    boolean added = cartManager.addItemToCart(
                            menuItem.getId(),
                            menuItem.getNome(),
                            menuItem.getPreco(),
                            quantity,
                            restaurantId,
                            tvRestaurantName.getText().toString()
                    );

                    if (added) {
                        android.widget.Toast.makeText(this, "Item adicionado ao carrinho!", android.widget.Toast.LENGTH_SHORT).show();
                        updateCartButton();
                    } else {
                        android.widget.Toast.makeText(this, "Erro ao adicionar item", android.widget.Toast.LENGTH_SHORT).show();
                    }
                } else {
                    android.widget.Toast.makeText(this, "Quantidade deve ser maior que zero", android.widget.Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                android.widget.Toast.makeText(this, "Quantidade inválida", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void updateCartButton() {
        int itemCount = cartManager.getItemCount();
        if (itemCount > 0) {
            double total = cartManager.getCartTotal();
            btnViewCart.setText(String.format("Ver Carrinho (%d) - MT %.2f", itemCount, total));
            btnViewCart.setVisibility(View.VISIBLE);
        } else {
            btnViewCart.setVisibility(View.GONE);
        }
    }

    private void viewCart() {
        Intent intent = new Intent(this, CartActivity.class);
        intent.putExtra("RESTAURANT_ID", restaurantId);
        intent.putExtra("RESTAURANT_NAME", tvRestaurantName.getText().toString());
        startActivity(intent);
    }

    private void toggleFavorite() {
        // TODO: Implementar sistema de favoritos
        android.widget.Toast.makeText(this, "Funcionalidade de favoritos em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showEmptyMenuState() {
        // TODO: Implementar estado vazio para cardápio
    }

    private void showEmptyFilterState() {
        // TODO: Implementar estado vazio para filtros
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartButton();
        bottomNavigation.setSelectedItemId(R.id.navigation_restaurants);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
