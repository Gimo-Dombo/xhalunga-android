/*


package com.dombo.xhalungaapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.MenuAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.MenuItem;
import java.util.List;
import java.util.UUID;

public class ManageMenuActivity extends AppCompatActivity {

    private RecyclerView recyclerViewMenu;
    private Button btnAddMenuItem;
    private DatabaseHelper databaseHelper;
    private String restaurantId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_menu);

        databaseHelper = new DatabaseHelper(this);
        restaurantId = getIntent().getStringExtra("RESTAURANT_ID");

        if (restaurantId == null) {
            Toast.makeText(this, "Restaurante não encontrado", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        loadMenuItems();
    }

    private void initializeComponents() {
        recyclerViewMenu = findViewById(R.id.recyclerViewMenu);
        btnAddMenuItem = findViewById(R.id.btnAddMenuItem);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Gerenciar Cardápio");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        recyclerViewMenu.setLayoutManager(new LinearLayoutManager(this));

        btnAddMenuItem.setOnClickListener(v -> showAddMenuItemDialog());
    }

    private void loadMenuItems() {
        List<MenuItem> menuItems = databaseHelper.getMenuItemsByRestaurant(restaurantId);

        // Usar uma implementação completa da interface
        MenuAdapter adapter = new MenuAdapter(menuItems, new MenuAdapter.OnMenuItemClickListener() {
            @Override
            public void onMenuItemClick(MenuItem menuItem) {
                // Ação quando clica no item
                showEditMenuItemDialog(menuItem);
            }

            @Override
            public void onAddToCartClick(MenuItem menuItem) {
                // Ação quando clica em adicionar ao carrinho (não usada aqui)
                // Pode ser deixada vazia ou implementar alguma ação
            }
        });

        recyclerViewMenu.setAdapter(adapter);
    }

    private void showAddMenuItemDialog() {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Adicionar Item ao Cardápio");

        // Inflar layout do dialog
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_menu_item, null);
        builder.setView(dialogView);

        EditText etItemName = dialogView.findViewById(R.id.etItemName);
        EditText etItemDescription = dialogView.findViewById(R.id.etItemDescription);
        EditText etItemPrice = dialogView.findViewById(R.id.etItemPrice);
        EditText etPreparationTime = dialogView.findViewById(R.id.etPreparationTime);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinnerCategory);

        // Configurar spinner de categorias
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.menu_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        builder.setPositiveButton("Adicionar", (dialog, which) -> {
            String name = etItemName.getText().toString().trim();
            String description = etItemDescription.getText().toString().trim();
            String priceStr = etItemPrice.getText().toString().trim();
            String prepTimeStr = etPreparationTime.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();

            if (name.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Preencha nome e preço", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                int prepTime = prepTimeStr.isEmpty() ? 15 : Integer.parseInt(prepTimeStr);

                MenuItem menuItem = new MenuItem();
                menuItem.setId(UUID.randomUUID().toString());
                menuItem.setNome(name);
                menuItem.setDescricao(description);
                menuItem.setPreco(price);
                menuItem.setTempoPreparo(prepTime);
                menuItem.setCategoria(category);
                menuItem.setRestauranteId(restaurantId);
                menuItem.setDisponivel(true);

                if (databaseHelper.addMenuItem(menuItem)) {
                    Toast.makeText(this, "Item adicionado com sucesso!", Toast.LENGTH_SHORT).show();
                    loadMenuItems();
                } else {
                    Toast.makeText(this, "Erro ao adicionar item", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Preço ou tempo de preparo inválido", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void showEditMenuItemDialog(MenuItem menuItem) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Editar Item do Cardápio");

        // Inflar layout do dialog
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_menu_item, null);
        builder.setView(dialogView);

        EditText etItemName = dialogView.findViewById(R.id.etItemName);
        EditText etItemDescription = dialogView.findViewById(R.id.etItemDescription);
        EditText etItemPrice = dialogView.findViewById(R.id.etItemPrice);
        EditText etPreparationTime = dialogView.findViewById(R.id.etPreparationTime);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinnerCategory);

        // Preencher campos com dados existentes
        etItemName.setText(menuItem.getNome());
        etItemDescription.setText(menuItem.getDescricao());
        etItemPrice.setText(String.valueOf(menuItem.getPreco()));
        etPreparationTime.setText(String.valueOf(menuItem.getTempoPreparo()));

        // Configurar spinner de categorias
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.menu_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        // Selecionar categoria atual
        for (int i = 0; i < spinnerCategory.getCount(); i++) {
            if (spinnerCategory.getItemAtPosition(i).toString().equals(menuItem.getCategoria())) {
                spinnerCategory.setSelection(i);
                break;
            }
        }

        builder.setPositiveButton("Salvar", (dialog, which) -> {
            String name = etItemName.getText().toString().trim();
            String description = etItemDescription.getText().toString().trim();
            String priceStr = etItemPrice.getText().toString().trim();
            String prepTimeStr = etPreparationTime.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();

            if (name.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Preencha nome e preço", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);
                int prepTime = prepTimeStr.isEmpty() ? 15 : Integer.parseInt(prepTimeStr);

                menuItem.setNome(name);
                menuItem.setDescricao(description);
                menuItem.setPreco(price);
                menuItem.setTempoPreparo(prepTime);
                menuItem.setCategoria(category);

                if (databaseHelper.updateMenuItem(menuItem)) {
                    Toast.makeText(this, "Item atualizado com sucesso!", Toast.LENGTH_SHORT).show();
                    loadMenuItems();
                } else {
                    Toast.makeText(this, "Erro ao atualizar item", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Preço ou tempo de preparo inválido", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);

        // Botão para deletar
        builder.setNeutralButton("Deletar", (dialog, which) -> {
            showDeleteConfirmationDialog(menuItem);
        });

        builder.show();
    }

    private void showDeleteConfirmationDialog(MenuItem menuItem) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Confirmar Exclusão");
        builder.setMessage("Tem certeza que deseja excluir o item \"" + menuItem.getNome() + "\"?");

        builder.setPositiveButton("Excluir", (dialog, which) -> {
            if (databaseHelper.deleteMenuItem(menuItem.getId())) {
                Toast.makeText(this, "Item excluído com sucesso!", Toast.LENGTH_SHORT).show();
                loadMenuItems();
            } else {
                Toast.makeText(this, "Erro ao excluir item", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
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
import com.airbnb.lottie.LottieAnimationView;
import com.dombo.xhalungaapp.adapters.MenuAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.MenuItem;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class ManageMenuActivity extends AppCompatActivity {

    private RecyclerView recyclerViewMenu;
    private MaterialButton btnAddMenuItem, btnCategories, btnFilter, btnAddFirstMenuItem;
    private Spinner spinnerCategory, spinnerAvailability;
    private EditText etSearchMenu;
    private LinearLayout layoutEmptyMenu;
    private TextView tvMenuStats;
    private LottieAnimationView lottieAnimation;
    private BottomAppBar bottomAppBar;
    private FloatingActionButton fabAddMenuItem;
    private DatabaseHelper databaseHelper;
    private String restaurantId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_menu);

        databaseHelper = new DatabaseHelper(this);
        restaurantId = getIntent().getStringExtra("RESTAURANT_ID");

        if (restaurantId == null) {
            android.widget.Toast.makeText(this, "Restaurante não encontrado", android.widget.Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initializeComponents();
        setupRecyclerView();
        setupFilters();
        setupBottomAppBar();
        loadMenuItems();
    }

    private void initializeComponents() {
        recyclerViewMenu = findViewById(R.id.recyclerViewMenu);
        btnAddMenuItem = findViewById(R.id.btnAddMenuItem);
        btnCategories = findViewById(R.id.btnCategories);
        btnFilter = findViewById(R.id.btnFilter);
        btnAddFirstMenuItem = findViewById(R.id.btnAddFirstMenuItem);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        spinnerAvailability = findViewById(R.id.spinnerAvailability);
        etSearchMenu = findViewById(R.id.etSearchMenu);
        layoutEmptyMenu = findViewById(R.id.layoutEmptyMenu);
        tvMenuStats = findViewById(R.id.tvMenuStats);
        lottieAnimation = findViewById(R.id.lottieAnimation);
        bottomAppBar = findViewById(R.id.bottomAppBar);
        fabAddMenuItem = findViewById(R.id.fabAddMenuItem);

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

        // Configurar spinner de disponibilidade
        ArrayAdapter<CharSequence> availabilityAdapter = ArrayAdapter.createFromResource(this,
                R.array.availability_status, android.R.layout.simple_spinner_item);
        availabilityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAvailability.setAdapter(availabilityAdapter);

        // Listeners para filtros
        spinnerCategory.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterMenuItems();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        spinnerAvailability.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterMenuItems();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        // Listener para busca
        etSearchMenu.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterMenuItems();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Listener para botão de filtro
        btnFilter.setOnClickListener(v -> {
            filterMenuItems();
        });
    }

    private void setupBottomAppBar() {
        bottomAppBar.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            // TODO: Implementar ações do menu do bottom app bar
            return true;
        });
    }

    private void setupClickListeners() {
        btnAddMenuItem.setOnClickListener(v -> showAddMenuItemDialog());
        btnCategories.setOnClickListener(v -> manageCategories());
        btnAddFirstMenuItem.setOnClickListener(v -> showAddMenuItemDialog());
        fabAddMenuItem.setOnClickListener(v -> showAddMenuItemDialog());
    }

    private void loadMenuItems() {
        List<MenuItem> menuItems = databaseHelper.getMenuItemsByRestaurant(restaurantId);
        updateMenuStats(menuItems);

        MenuAdapter adapter = new MenuAdapter(menuItems, new MenuAdapter.OnMenuItemClickListener() {
            @Override
            public void onMenuItemClick(MenuItem menuItem) {
                showEditMenuItemDialog(menuItem);
            }

            @Override
            public void onAddToCartClick(MenuItem menuItem) {
                // Não usado na gestão do menu
            }
        });

        recyclerViewMenu.setAdapter(adapter);
        checkEmptyState(menuItems);
    }

    private void updateMenuStats(List<MenuItem> menuItems) {
        int totalItems = menuItems.size();
        int availableItems = 0;

        for (MenuItem item : menuItems) {
            if (item.isDisponivel()) {
                availableItems++;
            }
        }

        tvMenuStats.setText(String.format("%d itens • %d disponíveis", totalItems, availableItems));
    }

    private void checkEmptyState(List<MenuItem> menuItems) {
        if (menuItems.isEmpty()) {
            recyclerViewMenu.setVisibility(View.GONE);
            layoutEmptyMenu.setVisibility(View.VISIBLE);
        } else {
            recyclerViewMenu.setVisibility(View.VISIBLE);
            layoutEmptyMenu.setVisibility(View.GONE);
        }
    }

    private void filterMenuItems() {
        String categoryFilter = spinnerCategory.getSelectedItem().toString();
        String availabilityFilter = spinnerAvailability.getSelectedItem().toString();
        String searchText = etSearchMenu.getText().toString().toLowerCase();

        List<MenuItem> allItems = databaseHelper.getMenuItemsByRestaurant(restaurantId);
        List<MenuItem> filteredItems = new java.util.ArrayList<>();

        for (MenuItem item : allItems) {
            boolean matchesCategory = categoryFilter.equals("Todas") ||
                    item.getCategoria().equals(categoryFilter);

            boolean matchesAvailability = availabilityFilter.equals("Todos") ||
                    (availabilityFilter.equals("Disponíveis") && item.isDisponivel()) ||
                    (availabilityFilter.equals("Indisponíveis") && !item.isDisponivel());

            boolean matchesSearch = searchText.isEmpty() ||
                    item.getNome().toLowerCase().contains(searchText) ||
                    item.getDescricao().toLowerCase().contains(searchText);

            if (matchesCategory && matchesAvailability && matchesSearch) {
                filteredItems.add(item);
            }
        }

        MenuAdapter adapter = new MenuAdapter(filteredItems, new MenuAdapter.OnMenuItemClickListener() {
            @Override
            public void onMenuItemClick(MenuItem menuItem) {
                showEditMenuItemDialog(menuItem);
            }

            @Override
            public void onAddToCartClick(MenuItem menuItem) {
                // Não usado na gestão do menu
            }
        });

        recyclerViewMenu.setAdapter(adapter);
        checkEmptyState(filteredItems);
    }

    private void showAddMenuItemDialog() {
        // TODO: Implementar diálogo de adicionar item ao menu
        android.widget.Toast.makeText(this, "Adicionar item ao menu - em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showEditMenuItemDialog(MenuItem menuItem) {
        // TODO: Implementar diálogo de editar item do menu
        android.widget.Toast.makeText(this, "Editar item do menu - em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void manageCategories() {
        // TODO: Implementar gestão de categorias
        android.widget.Toast.makeText(this, "Gestão de categorias - em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMenuItems();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
