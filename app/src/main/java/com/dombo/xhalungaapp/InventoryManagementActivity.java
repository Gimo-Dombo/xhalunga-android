/*

package com.dombo.xhalungaapp;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.dombo.xhalungaapp.adapters.InventoryAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.InventoryItem;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InventoryManagementActivity extends AppCompatActivity {

    private RecyclerView recyclerViewInventory;
    private Button btnAddItem;
    private Spinner spinnerCategoryFilter;
    private EditText etSearch;
    private DatabaseHelper databaseHelper;
    private List<InventoryItem> inventoryItems;
    private InventoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_management);

        databaseHelper = new DatabaseHelper(this);
        inventoryItems = new ArrayList<>();

        initializeComponents();
        loadInventoryItems();
        setupFilters();
    }

    private void initializeComponents() {
        recyclerViewInventory = findViewById(R.id.recyclerViewInventory);
        btnAddItem = findViewById(R.id.btnAddItem);
        spinnerCategoryFilter = findViewById(R.id.spinnerCategoryFilter);
        etSearch = findViewById(R.id.etSearch);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Gerenciar Estoque");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        recyclerViewInventory.setLayoutManager(new LinearLayoutManager(this));

        btnAddItem.setOnClickListener(v -> showAddItemDialog());

        // Configurar adapter
        adapter = new InventoryAdapter(inventoryItems, new InventoryAdapter.OnInventoryItemClickListener() {
            @Override
            public void onItemClick(InventoryItem item) {
                showEditItemDialog(item);
            }

            @Override
            public void onItemLongClick(InventoryItem item) {
                showItemOptionsDialog(item);
            }
        });

        recyclerViewInventory.setAdapter(adapter);
    }

    private void setupFilters() {
        // Configurar spinner de categorias
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.inventory_categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoryFilter.setAdapter(categoryAdapter);

        // Adicionar item "Todas as Categorias"
        spinnerCategoryFilter.setSelection(0);

        // Listener para filtro por categoria
        spinnerCategoryFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                filterItems();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Listener para busca
        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterItems();
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
    }

    private void loadInventoryItems() {
        List<InventoryItem> items = databaseHelper.getAllInventoryItems();
        inventoryItems.clear();
        inventoryItems.addAll(items);
        adapter.notifyDataSetChanged();
    }

    private void filterItems() {
        String categoryFilter = spinnerCategoryFilter.getSelectedItem().toString();
        String searchText = etSearch.getText().toString().toLowerCase();

        List<InventoryItem> allItems = databaseHelper.getAllInventoryItems();
        List<InventoryItem> filteredItems = new ArrayList<>();

        for (InventoryItem item : allItems) {
            boolean matchesCategory = categoryFilter.equals("Todas as Categorias") ||
                    item.getCategoria().equals(categoryFilter);
            boolean matchesSearch = searchText.isEmpty() ||
                    item.getNome().toLowerCase().contains(searchText);

            if (matchesCategory && matchesSearch) {
                filteredItems.add(item);
            }
        }

        inventoryItems.clear();
        inventoryItems.addAll(filteredItems);
        adapter.notifyDataSetChanged();
    }

    private void showAddItemDialog() {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Adicionar Item ao Estoque");

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_inventory_item, null);
        builder.setView(dialogView);

        EditText etItemName = dialogView.findViewById(R.id.etItemName);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinnerCategory);
        EditText etQuantity = dialogView.findViewById(R.id.etQuantity);
        Spinner spinnerUnit = dialogView.findViewById(R.id.spinnerUnit);
        EditText etCost = dialogView.findViewById(R.id.etCost);
        EditText etMinQuantity = dialogView.findViewById(R.id.etMinQuantity);

        // Configurar spinners
        setupCategorySpinner(spinnerCategory);
        setupUnitSpinner(spinnerUnit);

        builder.setPositiveButton("Adicionar", (dialog, which) -> {
            String name = etItemName.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();
            String quantityStr = etQuantity.getText().toString().trim();
            String unit = spinnerUnit.getSelectedItem().toString();
            String costStr = etCost.getText().toString().trim();
            String minQuantityStr = etMinQuantity.getText().toString().trim();

            if (name.isEmpty() || quantityStr.isEmpty() || costStr.isEmpty()) {
                Toast.makeText(this, "Preencha os campos obrigatórios", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int quantity = Integer.parseInt(quantityStr);
                double cost = Double.parseDouble(costStr);
                int minQuantity = minQuantityStr.isEmpty() ? 5 : Integer.parseInt(minQuantityStr);

                InventoryItem item = new InventoryItem();
                item.setId(UUID.randomUUID().toString());
                item.setNome(name);
                item.setCategoria(category);
                item.setQuantidade(quantity);
                item.setUnidadeMedida(unit);
                item.setCustoUnitario(cost);
                item.setQuantidadeMinima(minQuantity);
                item.setValorTotal(cost * quantity);

                if (databaseHelper.addInventoryItem(item)) {
                    Toast.makeText(this, "Item adicionado com sucesso!", Toast.LENGTH_SHORT).show();
                    loadInventoryItems();
                } else {
                    Toast.makeText(this, "Erro ao adicionar item", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Valores numéricos inválidos", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void showEditItemDialog(InventoryItem item) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Editar Item do Estoque");

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_inventory_item, null);
        builder.setView(dialogView);

        EditText etItemName = dialogView.findViewById(R.id.etItemName);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinnerCategory);
        EditText etQuantity = dialogView.findViewById(R.id.etQuantity);
        Spinner spinnerUnit = dialogView.findViewById(R.id.spinnerUnit);
        EditText etCost = dialogView.findViewById(R.id.etCost);
        EditText etMinQuantity = dialogView.findViewById(R.id.etMinQuantity);

        // Preencher campos com dados existentes
        etItemName.setText(item.getNome());
        etQuantity.setText(String.valueOf(item.getQuantidade()));
        etCost.setText(String.valueOf(item.getCustoUnitario()));
        etMinQuantity.setText(String.valueOf(item.getQuantidadeMinima()));

        // Configurar spinners
        setupCategorySpinner(spinnerCategory);
        setupUnitSpinner(spinnerUnit);

        // Selecionar valores atuais
        setSpinnerSelection(spinnerCategory, item.getCategoria());
        setSpinnerSelection(spinnerUnit, item.getUnidadeMedida());

        builder.setPositiveButton("Salvar", (dialog, which) -> {
            String name = etItemName.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();
            String quantityStr = etQuantity.getText().toString().trim();
            String unit = spinnerUnit.getSelectedItem().toString();
            String costStr = etCost.getText().toString().trim();
            String minQuantityStr = etMinQuantity.getText().toString().trim();

            if (name.isEmpty() || quantityStr.isEmpty() || costStr.isEmpty()) {
                Toast.makeText(this, "Preencha os campos obrigatórios", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int quantity = Integer.parseInt(quantityStr);
                double cost = Double.parseDouble(costStr);
                int minQuantity = minQuantityStr.isEmpty() ? 5 : Integer.parseInt(minQuantityStr);

                item.setNome(name);
                item.setCategoria(category);
                item.setQuantidade(quantity);
                item.setUnidadeMedida(unit);
                item.setCustoUnitario(cost);
                item.setQuantidadeMinima(minQuantity);
                item.setValorTotal(cost * quantity);

                if (databaseHelper.updateInventoryItem(item)) {
                    Toast.makeText(this, "Item atualizado com sucesso!", Toast.LENGTH_SHORT).show();
                    loadInventoryItems();
                } else {
                    Toast.makeText(this, "Erro ao atualizar item", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Valores numéricos inválidos", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void showItemOptionsDialog(InventoryItem item) {
        String[] options = {"Editar", "Deletar", "Ajustar Estoque"};

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle(item.getNome());
        builder.setItems(options, (dialog, which) -> {
            switch (which) {
                case 0: // Editar
                    showEditItemDialog(item);
                    break;
                case 1: // Deletar
                    showDeleteConfirmationDialog(item);
                    break;
                case 2: // Ajustar Estoque
                    showAdjustStockDialog(item);
                    break;
            }
        });
        builder.show();
    }

    private void showDeleteConfirmationDialog(InventoryItem item) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Confirmar Exclusão");
        builder.setMessage("Tem certeza que deseja excluir o item \"" + item.getNome() + "\"?");

        builder.setPositiveButton("Excluir", (dialog, which) -> {
            if (databaseHelper.deleteInventoryItem(item.getId())) {
                Toast.makeText(this, "Item excluído com sucesso!", Toast.LENGTH_SHORT).show();
                loadInventoryItems();
            } else {
                Toast.makeText(this, "Erro ao excluir item", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void showAdjustStockDialog(InventoryItem item) {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Ajustar Estoque - " + item.getNome());

        View dialogView = getLayoutInflater().inflate(R.layout.dialog_adjust_stock, null);
        builder.setView(dialogView);

        TextView tvCurrentStock = dialogView.findViewById(R.id.tvCurrentStock);
        EditText etAdjustment = dialogView.findViewById(R.id.etAdjustment);
        Spinner spinnerAdjustmentType = dialogView.findViewById(R.id.spinnerAdjustmentType);

        tvCurrentStock.setText("Estoque atual: " + item.getQuantidade() + " " + item.getUnidadeMedida());

        // Configurar spinner de tipo de ajuste
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.adjustment_types, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerAdjustmentType.setAdapter(adapter);

        builder.setPositiveButton("Aplicar", (dialog, which) -> {
            String adjustmentStr = etAdjustment.getText().toString().trim();
            String adjustmentType = spinnerAdjustmentType.getSelectedItem().toString();

            if (adjustmentStr.isEmpty()) {
                Toast.makeText(this, "Informe a quantidade", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                int adjustment = Integer.parseInt(adjustmentStr);
                int newQuantity = item.getQuantidade();

                if (adjustmentType.equals("Adicionar")) {
                    newQuantity += adjustment;
                } else {
                    newQuantity -= adjustment;
                    if (newQuantity < 0) newQuantity = 0;
                }

                item.setQuantidade(newQuantity);
                item.setValorTotal(item.getCustoUnitario() * newQuantity);

                if (databaseHelper.updateInventoryItem(item)) {
                    Toast.makeText(this, "Estoque ajustado com sucesso!", Toast.LENGTH_SHORT).show();
                    loadInventoryItems();
                } else {
                    Toast.makeText(this, "Erro ao ajustar estoque", Toast.LENGTH_SHORT).show();
                }
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Quantidade inválida", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancelar", null);
        builder.show();
    }

    private void setupCategorySpinner(Spinner spinner) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.inventory_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private void setupUnitSpinner(Spinner spinner) {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.inventory_units, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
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
import com.dombo.xhalungaapp.adapters.InventoryAdapter;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.InventoryItem;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class InventoryManagementActivity extends AppCompatActivity {

    private RecyclerView recyclerViewInventory;
    private MaterialButton btnAddItem, btnLowStock, btnAddFirstItem;
    private Spinner spinnerCategoryFilter, spinnerStockFilter;
    private EditText etSearch;
    private LinearLayout layoutEmptyState;
    private TextView tvInventorySummary;
    private LottieAnimationView lottieAnimation;
    private BottomAppBar bottomAppBar;
    private FloatingActionButton fabAddItem;
    private DatabaseHelper databaseHelper;
    private List<InventoryItem> inventoryItems;
    private InventoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inventory_management);

        databaseHelper = new DatabaseHelper(this);
        inventoryItems = new ArrayList<>();

        initializeComponents();
        setupRecyclerView();
        setupFilters();
        setupBottomAppBar();
        loadInventoryItems();
    }

    private void initializeComponents() {
        recyclerViewInventory = findViewById(R.id.recyclerViewInventory);
        btnAddItem = findViewById(R.id.btnAddItem);
        btnLowStock = findViewById(R.id.btnLowStock);
        btnAddFirstItem = findViewById(R.id.btnAddFirstItem);
        spinnerCategoryFilter = findViewById(R.id.spinnerCategoryFilter);
        spinnerStockFilter = findViewById(R.id.spinnerStockFilter);
        etSearch = findViewById(R.id.etSearch);
        layoutEmptyState = findViewById(R.id.layoutEmptyState);
        tvInventorySummary = findViewById(R.id.tvInventorySummary);
        lottieAnimation = findViewById(R.id.lottieAnimation);
        bottomAppBar = findViewById(R.id.bottomAppBar);
        fabAddItem = findViewById(R.id.fabAddItem);

        setupClickListeners();
    }

    private void setupRecyclerView() {
        recyclerViewInventory.setLayoutManager(new LinearLayoutManager(this));
        adapter = new InventoryAdapter(inventoryItems, new InventoryAdapter.OnInventoryItemClickListener() {
            @Override
            public void onItemClick(InventoryItem item) {
                showEditItemDialog(item);
            }

            @Override
            public void onItemLongClick(InventoryItem item) {
                showItemOptionsDialog(item);
            }
        });
        recyclerViewInventory.setAdapter(adapter);
    }

    private void setupFilters() {
        // Configurar spinner de categorias
        ArrayAdapter<CharSequence> categoryAdapter = ArrayAdapter.createFromResource(this,
                R.array.inventory_categories, android.R.layout.simple_spinner_item);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoryFilter.setAdapter(categoryAdapter);

        // Configurar spinner de status de stock
        ArrayAdapter<CharSequence> stockAdapter = ArrayAdapter.createFromResource(this,
                R.array.stock_status, android.R.layout.simple_spinner_item);
        stockAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStockFilter.setAdapter(stockAdapter);

        // Listeners para filtros
        spinnerCategoryFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterItems();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        spinnerStockFilter.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                filterItems();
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
                filterItems();
            }

            @Override
            public void afterTextChanged(Editable s) {}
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
        btnAddItem.setOnClickListener(v -> showAddItemDialog());
        btnLowStock.setOnClickListener(v -> showLowStockItems());
        btnAddFirstItem.setOnClickListener(v -> showAddItemDialog());
        fabAddItem.setOnClickListener(v -> showAddItemDialog());
    }

    private void loadInventoryItems() {
        List<InventoryItem> items = databaseHelper.getAllInventoryItems();
        inventoryItems.clear();
        inventoryItems.addAll(items);
        adapter.notifyDataSetChanged();

        updateInventorySummary();
        checkEmptyState();
    }

    private void updateInventorySummary() {
        int totalItems = inventoryItems.size();
        int lowStockItems = 0;

        for (InventoryItem item : inventoryItems) {
            if (item.isLowStock()) {
                lowStockItems++;
            }
        }

        tvInventorySummary.setText(String.format("%d itens • %d em baixo estoque", totalItems, lowStockItems));
    }

    private void checkEmptyState() {
        if (inventoryItems.isEmpty()) {
            recyclerViewInventory.setVisibility(View.GONE);
            layoutEmptyState.setVisibility(View.VISIBLE);
        } else {
            recyclerViewInventory.setVisibility(View.VISIBLE);
            layoutEmptyState.setVisibility(View.GONE);
        }
    }

    private void filterItems() {
        String categoryFilter = spinnerCategoryFilter.getSelectedItem().toString();
        String stockFilter = spinnerStockFilter.getSelectedItem().toString();
        String searchText = etSearch.getText().toString().toLowerCase();

        List<InventoryItem> allItems = databaseHelper.getAllInventoryItems();
        List<InventoryItem> filteredItems = new ArrayList<>();

        for (InventoryItem item : allItems) {
            boolean matchesCategory = categoryFilter.equals("Todas as Categorias") ||
                    item.getCategoria().equals(categoryFilter);

            boolean matchesStock = stockFilter.equals("Todos") ||
                    (stockFilter.equals("Baixo Estoque") && item.isLowStock()) ||
                    (stockFilter.equals("Em Stock") && !item.isLowStock());

            boolean matchesSearch = searchText.isEmpty() ||
                    item.getNome().toLowerCase().contains(searchText);

            if (matchesCategory && matchesStock && matchesSearch) {
                filteredItems.add(item);
            }
        }

        inventoryItems.clear();
        inventoryItems.addAll(filteredItems);
        adapter.notifyDataSetChanged();
        checkEmptyState();
    }

    private void showAddItemDialog() {
        // TODO: Implementar diálogo de adicionar item
        android.widget.Toast.makeText(this, "Adicionar item - em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showEditItemDialog(InventoryItem item) {
        // TODO: Implementar diálogo de editar item
        android.widget.Toast.makeText(this, "Editar item - em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showItemOptionsDialog(InventoryItem item) {
        // TODO: Implementar diálogo de opções do item
        android.widget.Toast.makeText(this, "Opções do item - em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showLowStockItems() {
        // Filtrar apenas itens com stock baixo
        spinnerStockFilter.setSelection(1); // Selecionar "Baixo Estoque"
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadInventoryItems();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (databaseHelper != null) {
            databaseHelper.close();
        }
    }
}
