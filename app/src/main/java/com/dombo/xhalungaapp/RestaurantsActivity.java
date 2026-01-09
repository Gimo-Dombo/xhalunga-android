/*

package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.RestaurantAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Restaurant;
import java.util.ArrayList;
import java.util.List;

import android.content.Intent;
public class RestaurantsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewRestaurants;
    private EditText etSearch;
    private Spinner spinnerCategory, spinnerLocation;
    private RestaurantAdapter adapter;
    private DatabaseHelper databaseHelper;
    private List<Restaurant> allRestaurants;
    private List<Restaurant> filteredRestaurants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurants);

        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupRecyclerView();
        setupSpinners();
        setupSearch();
        loadRestaurants();
    }

    private void initializeComponents() {
        recyclerViewRestaurants = findViewById(R.id.recyclerViewRestaurants);
        etSearch = findViewById(R.id.etSearch);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerLocation = findViewById(R.id.spinnerLocation);
    }

    private void setupRecyclerView() {
        recyclerViewRestaurants.setLayoutManager(new LinearLayoutManager(this));
        allRestaurants = new ArrayList<>();
        filteredRestaurants = new ArrayList<>();
        adapter = new RestaurantAdapter(filteredRestaurants, this::onRestaurantClick);
        recyclerViewRestaurants.setAdapter(adapter);
    }

    private void setupSpinners() {
        // Categorias
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        // Localizações
        ArrayAdapter<CharSequence> locationAdapter = ArrayAdapter.createFromResource(this,
                R.array.provincias, android.R.layout.simple_spinner_item);
        locationAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLocation.setAdapter(locationAdapter);

        // Listeners para filtros
        spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                filterRestaurants();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        spinnerLocation.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                filterRestaurants();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterRestaurants();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadRestaurants() {
        allRestaurants.clear();
        allRestaurants.addAll(databaseHelper.getAllRestaurants());
        filteredRestaurants.clear();
        filteredRestaurants.addAll(allRestaurants);
        adapter.notifyDataSetChanged();
    }

    private void filterRestaurants() {
        String searchQuery = etSearch.getText().toString().toLowerCase();
        String selectedCategory = spinnerCategory.getSelectedItem().toString();
        String selectedLocation = spinnerLocation.getSelectedItem().toString();

        filteredRestaurants.clear();

        for (Restaurant restaurant : allRestaurants) {
            boolean matchesSearch = restaurant.getName().toLowerCase().contains(searchQuery) ||
                    restaurant.getDescription().toLowerCase().contains(searchQuery);

            boolean matchesCategory = selectedCategory.equals("Todas") ||
                    restaurant.getCategory().equals(selectedCategory);

            boolean matchesLocation = selectedLocation.equals("Todas") ||
                    restaurant.getAddress().contains(selectedLocation);

            if (matchesSearch && matchesCategory && matchesLocation) {
                filteredRestaurants.add(restaurant);
            }
        }

        adapter.notifyDataSetChanged();
    }

    private void onRestaurantClick(Restaurant restaurant) {
        Intent intent = new Intent(this, RestaurantDetailActivity.class);
        intent.putExtra("RESTAURANT_ID", restaurant.getId());
        startActivity(intent);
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
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.dombo.xhalungaapp.adapters.RestaurantAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Restaurant;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.List;

public class RestaurantsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewRestaurants;
    private EditText etSearch;
    private Spinner spinnerCategory, spinnerLocation, spinnerSort;
    private LinearLayout layoutFilters, layoutEmptyState;
    private MaterialButton btnFilter, btnClearFilters;
    private MaterialCardView cardFilters;
    private BottomNavigationView bottomNavigation;
    private LottieAnimationView lottieAnimation;
    private TextView tvEmptyTitle, tvEmptyMessage;
    private RestaurantAdapter adapter;
    private DatabaseHelper databaseHelper;
    private List<Restaurant> allRestaurants;
    private List<Restaurant> filteredRestaurants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurants);

        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupRecyclerView();
        setupSpinners();
        setupBottomNavigation();
        setupSearch();
        loadRestaurants();
    }

    private void initializeComponents() {
        recyclerViewRestaurants = findViewById(R.id.recyclerViewRestaurants);
        etSearch = findViewById(R.id.etSearch);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerLocation = findViewById(R.id.spinnerLocation);
        spinnerSort = findViewById(R.id.spinnerSort);
        layoutFilters = findViewById(R.id.layoutFilters);
        layoutEmptyState = findViewById(R.id.layoutEmptyState);
        btnFilter = findViewById(R.id.btnFilter);
        btnClearFilters = findViewById(R.id.btnClearFilters);
        cardFilters = findViewById(R.id.cardFilters);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        lottieAnimation = findViewById(R.id.lottieAnimation);
        tvEmptyTitle = findViewById(R.id.tvEmptyTitle);
        tvEmptyMessage = findViewById(R.id.tvEmptyMessage);

        setupClickListeners();
    }

    private void setupRecyclerView() {
        // Usar GridLayoutManager para layout de grid
        GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        recyclerViewRestaurants.setLayoutManager(layoutManager);

        allRestaurants = new ArrayList<>();
        filteredRestaurants = new ArrayList<>();
        adapter = new RestaurantAdapter(filteredRestaurants, this::onRestaurantClick);
        recyclerViewRestaurants.setAdapter(adapter);
    }

    private void setupSpinners() {
        // Categorias
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        // Localizações
        ArrayAdapter<CharSequence> locationAdapter = ArrayAdapter.createFromResource(this,
                R.array.provincias, android.R.layout.simple_spinner_item);
        locationAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLocation.setAdapter(locationAdapter);

        // Ordenação
        ArrayAdapter<CharSequence> sortAdapter = ArrayAdapter.createFromResource(this,
                R.array.restaurant_sort_options, android.R.layout.simple_spinner_item);
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter);

        // Listeners para filtros
        spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterRestaurants();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        spinnerLocation.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterRestaurants();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        spinnerSort.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                sortRestaurants();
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

        bottomNavigation.setSelectedItemId(R.id.navigation_restaurants);
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterRestaurants();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupClickListeners() {
        // Toggle dos filtros
        btnFilter.setOnClickListener(v -> {
            if (cardFilters.getVisibility() == View.VISIBLE) {
                cardFilters.setVisibility(View.GONE);
                btnFilter.setIconResource(android.R.drawable.arrow_down_float);
            } else {
                cardFilters.setVisibility(View.VISIBLE);
                btnFilter.setIconResource(android.R.drawable.arrow_up_float);
            }
        });

        // Limpar filtros
        btnClearFilters.setOnClickListener(v -> {
            clearFilters();
        });
    }

    private void loadRestaurants() {
        allRestaurants.clear();
        allRestaurants.addAll(databaseHelper.getAllRestaurants());
        filteredRestaurants.clear();
        filteredRestaurants.addAll(allRestaurants);
        adapter.notifyDataSetChanged();
        checkEmptyState();
    }

    private void filterRestaurants() {
        String searchQuery = etSearch.getText().toString().toLowerCase();
        String selectedCategory = spinnerCategory.getSelectedItem().toString();
        String selectedLocation = spinnerLocation.getSelectedItem().toString();

        filteredRestaurants.clear();

        for (Restaurant restaurant : allRestaurants) {
            boolean matchesSearch = restaurant.getName().toLowerCase().contains(searchQuery) ||
                    (restaurant.getDescription() != null && restaurant.getDescription().toLowerCase().contains(searchQuery));

            boolean matchesCategory = selectedCategory.equals("Todas") ||
                    restaurant.getCategory().equals(selectedCategory);

            boolean matchesLocation = selectedLocation.equals("Todas") ||
                    (restaurant.getAddress() != null && restaurant.getAddress().contains(selectedLocation));

            if (matchesSearch && matchesCategory && matchesLocation && restaurant.isOpen()) {
                filteredRestaurants.add(restaurant);
            }
        }

        // Aplicar ordenação
        sortRestaurants();

        adapter.notifyDataSetChanged();
        checkEmptyState();
    }

    private void sortRestaurants() {
        String sortOption = spinnerSort.getSelectedItem().toString();

        switch (sortOption) {
            case "Melhor Avaliados":
                filteredRestaurants.sort((r1, r2) -> Double.compare(r2.getRating(), r1.getRating()));
                break;
            case "Mais Próximos":
                // TODO: Implementar ordenação por proximidade
                break;
            case "Entrega Mais Rápida":
                // TODO: Implementar ordenação por tempo de entrega
                break;
            case "Ordem Alfabética":
                filteredRestaurants.sort((r1, r2) -> r1.getName().compareToIgnoreCase(r2.getName()));
                break;
        }

        adapter.notifyDataSetChanged();
    }

    private void clearFilters() {
        etSearch.setText("");
        spinnerCategory.setSelection(0);
        spinnerLocation.setSelection(0);
        spinnerSort.setSelection(0);
        cardFilters.setVisibility(View.GONE);
        btnFilter.setIconResource(android.R.drawable.arrow_down_float);
        filterRestaurants();
    }

    private void checkEmptyState() {
        if (filteredRestaurants.isEmpty()) {
            recyclerViewRestaurants.setVisibility(View.GONE);
            layoutEmptyState.setVisibility(View.VISIBLE);

            // Personalizar mensagem baseada no filtro
            if (!etSearch.getText().toString().isEmpty() ||
                    !spinnerCategory.getSelectedItem().toString().equals("Todas") ||
                    !spinnerLocation.getSelectedItem().toString().equals("Todas")) {

                tvEmptyTitle.setText("Nenhum restaurante encontrado");
                tvEmptyMessage.setText("Tente ajustar os filtros ou termos de busca");
            } else {
                tvEmptyTitle.setText("Nenhum restaurante disponível");
                tvEmptyMessage.setText("Volte mais tarde para ver novos restaurantes");
            }
        } else {
            recyclerViewRestaurants.setVisibility(View.VISIBLE);
            layoutEmptyState.setVisibility(View.GONE);
        }
    }

    private void onRestaurantClick(Restaurant restaurant) {
        Intent intent = new Intent(this, RestaurantDetailActivity.class);
        intent.putExtra("RESTAURANT_ID", restaurant.getId());
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        bottomNavigation.setSelectedItemId(R.id.navigation_restaurants);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
