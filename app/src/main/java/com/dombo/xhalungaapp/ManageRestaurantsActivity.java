/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.List;

public class ManageRestaurantsActivity extends AppCompatActivity {

    private ListView listViewMyRestaurants;
    private Button btnAddRestaurant, btnEditRestaurant, btnDeleteRestaurant;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private List<Restaurant> myRestaurants;
    private ArrayAdapter<Restaurant> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_restaurants);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupClickListeners();
        loadMyRestaurants();
    }

    private void initializeComponents() {
        listViewMyRestaurants = findViewById(R.id.listViewMyRestaurants);
        btnAddRestaurant = findViewById(R.id.btnAddRestaurant);
        btnEditRestaurant = findViewById(R.id.btnEditRestaurant);
        btnDeleteRestaurant = findViewById(R.id.btnDeleteRestaurant);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Meus Restaurantes");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }
    }

    private void setupClickListeners() {
        btnAddRestaurant.setOnClickListener(v -> {
            startActivity(new Intent(this, AddRestaurantActivity.class));
        });

        btnEditRestaurant.setOnClickListener(v -> {
            if (listViewMyRestaurants.getCheckedItemPosition() != ListView.INVALID_POSITION) {
                Restaurant selectedRestaurant = myRestaurants.get(listViewMyRestaurants.getCheckedItemPosition());
                editRestaurant(selectedRestaurant);
            } else {
                Toast.makeText(this, "Selecione um restaurante para editar", Toast.LENGTH_SHORT).show();
            }
        });

        btnDeleteRestaurant.setOnClickListener(v -> {
            if (listViewMyRestaurants.getCheckedItemPosition() != ListView.INVALID_POSITION) {
                Restaurant selectedRestaurant = myRestaurants.get(listViewMyRestaurants.getCheckedItemPosition());
                deleteRestaurant(selectedRestaurant);
            } else {
                Toast.makeText(this, "Selecione um restaurante para excluir", Toast.LENGTH_SHORT).show();
            }
        });

        listViewMyRestaurants.setOnItemClickListener((parent, view, position, id) -> {
            btnEditRestaurant.setEnabled(true);
            btnDeleteRestaurant.setEnabled(true);
        });
    }

    private void loadMyRestaurants() {
        myRestaurants = databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());

        adapter = new ArrayAdapter<Restaurant>(this,
                android.R.layout.simple_list_item_checked,
                myRestaurants) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Restaurant restaurant = myRestaurants.get(position);

                ((android.widget.TextView) view).setText(restaurant.getName() +
                        " - " + restaurant.getAddress() +
                        " - " + restaurant.getRating() + "★");
                return view;
            }
        };

        listViewMyRestaurants.setAdapter(adapter);
        listViewMyRestaurants.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        if (myRestaurants.isEmpty()) {
            Toast.makeText(this, "Você ainda não possui restaurantes cadastrados", Toast.LENGTH_LONG).show();
        }
    }

    private void editRestaurant(Restaurant restaurant) {
        Intent intent = new Intent(this, AddRestaurantActivity.class);
        intent.putExtra("RESTAURANT_ID", restaurant.getId());
        intent.putExtra("RESTAURANT_NAME", restaurant.getName());
        intent.putExtra("RESTAURANT_DESCRIPTION", restaurant.getDescription());
        intent.putExtra("RESTAURANT_ADDRESS", restaurant.getAddress());
        intent.putExtra("RESTAURANT_PHONE", restaurant.getPhone());
        intent.putExtra("RESTAURANT_CATEGORY", restaurant.getCategory());
        startActivity(intent);
    }

    private void deleteRestaurant(Restaurant restaurant) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Confirmar Exclusão")
                .setMessage("Tem certeza que deseja excluir o restaurante: " + restaurant.getName() + "?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    if (databaseHelper.deleteRestaurant(restaurant.getId())) {
                        myRestaurants.remove(restaurant);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Restaurante excluído com sucesso", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Erro ao excluir restaurante", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Não", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMyRestaurants();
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
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.List;

import android.content.Intent;

public class ManageRestaurantsActivity extends AppCompatActivity {

    private ListView listViewRestaurants;
    private Button btnAddRestaurant, btnFilter;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;
    private List<Restaurant> restaurants;
    private ArrayAdapter<Restaurant> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_restaurants);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupClickListeners();
        loadRestaurants();
    }

    private void initializeComponents() {
        listViewRestaurants = findViewById(R.id.listViewRestaurants);
        btnAddRestaurant = findViewById(R.id.btnAddRestaurant);
        btnFilter = findViewById(R.id.btnFilter);
    }

    private void setupClickListeners() {
        btnAddRestaurant.setOnClickListener(v -> {
            startActivity(new Intent(this, AddRestaurantActivity.class));
        });

        btnFilter.setOnClickListener(v -> {
            // TODO: Implementar filtros
            Toast.makeText(this, "Filtros em desenvolvimento", Toast.LENGTH_SHORT).show();
        });

        listViewRestaurants.setOnItemClickListener((parent, view, position, id) -> {
            Restaurant restaurant = restaurants.get(position);
            editRestaurant(restaurant);
        });
    }

    private void loadRestaurants() {
        if (sessionManager.getTipoUsuario().equals("admin")) {
            restaurants = databaseHelper.getAllRestaurants();
        } else {
            restaurants = databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
        }

        adapter = new ArrayAdapter<Restaurant>(this,
                android.R.layout.simple_list_item_1, restaurants) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                Restaurant restaurant = restaurants.get(position);

                String restaurantInfo = restaurant.getName() +
                        "\n" + restaurant.getCategory() +
                        " - " + (restaurant.isOpen() ? "Aberto" : "Fechado");

                ((android.widget.TextView) view).setText(restaurantInfo);
                return view;
            }
        };

        listViewRestaurants.setAdapter(adapter);
    }

    private void editRestaurant(Restaurant restaurant) {
        // TODO: Implementar edição de restaurante
        Toast.makeText(this, "Editar: " + restaurant.getName(), Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
