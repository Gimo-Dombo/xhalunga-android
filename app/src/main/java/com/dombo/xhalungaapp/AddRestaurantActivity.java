/*
package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AddRestaurantActivity extends AppCompatActivity {

    private EditText etRestaurantName, etDescription, etPhone, etEmail, etOpeningHours;
    private Spinner spinnerCuisineType, spinnerProvincia, spinnerDistrito, spinnerBairro;
    private Button btnSaveRestaurant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_restaurant);

        initializeComponents();
        setupSpinners();
        setupClickListeners();
    }

    private void initializeComponents() {
        etRestaurantName = findViewById(R.id.etRestaurantName);
        etDescription = findViewById(R.id.etDescription);
        etPhone = findViewById(R.id.etPhone);
        etEmail = findViewById(R.id.etEmail);
        etOpeningHours = findViewById(R.id.etOpeningHours);
        spinnerCuisineType = findViewById(R.id.spinnerCuisineType);
        spinnerProvincia = findViewById(R.id.spinnerProvincia);
        spinnerDistrito = findViewById(R.id.spinnerDistrito);
        spinnerBairro = findViewById(R.id.spinnerBairro);
        btnSaveRestaurant = findViewById(R.id.btnSaveRestaurant);
    }

    private void setupSpinners() {
        // Tipo de Cozinha
        String[] cuisineTypes = {
                "Tradicional Moçambicana", "Frutos do Mar", "Churrascaria",
                "Internacional", "Vegetariana", "Fast Food", "Pizzaria"
        };
        ArrayAdapter<String> cuisineAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, cuisineTypes);
        cuisineAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCuisineType.setAdapter(cuisineAdapter);

        // Configurar spinners de localização (reutilizar da RegisterActivity)
        setupLocationSpinners();
    }

    private void setupLocationSpinners() {
        // Implementar similar à RegisterActivity
    }

    private void setupClickListeners() {
        btnSaveRestaurant.setOnClickListener(v -> saveRestaurant());
    }

    private void saveRestaurant() {
        String name = etRestaurantName.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        if (name.isEmpty()) {
            Toast.makeText(this, "Nome do restaurante é obrigatório!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Salvar restaurante no banco de dados
        Restaurant restaurant = new Restaurant();
        restaurant.setNome(name);
        restaurant.setDescricao(description);
        restaurant.setTelefone(etPhone.getText().toString());
        restaurant.setEmail(etEmail.getText().toString());
        restaurant.setHorarioFuncionamento(etOpeningHours.getText().toString());
        restaurant.setTipoCozinha(spinnerCuisineType.getSelectedItem().toString());

        // Aqui salvar no banco de dados
        Toast.makeText(this, "Restaurante cadastrado com sucesso!", Toast.LENGTH_SHORT).show();
        finish();
    }
}

 */

package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.Restaurant;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.util.UUID;

import android.content.Intent;

public class AddRestaurantActivity extends AppCompatActivity {

    private EditText etRestaurantName, etDescription, etPhone, etOpeningHours, etAddress;
    private Spinner spinnerCuisineType;
    private Button btnSaveRestaurant;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_restaurant);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupSpinners();
        setupClickListeners();
    }

    private void initializeComponents() {
        etRestaurantName = findViewById(R.id.etRestaurantName);
        etDescription = findViewById(R.id.etDescription);
        etPhone = findViewById(R.id.etPhone);
        etOpeningHours = findViewById(R.id.etOpeningHours);
        etAddress = findViewById(R.id.etAddress);
        spinnerCuisineType = findViewById(R.id.spinnerCuisineType);
        btnSaveRestaurant = findViewById(R.id.btnSaveRestaurant);
    }

    private void setupSpinners() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCuisineType.setAdapter(adapter);
    }

    private void setupClickListeners() {
        btnSaveRestaurant.setOnClickListener(v -> {
            saveRestaurant();
        });
    }

    private void saveRestaurant() {
        String name = etRestaurantName.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String openingHours = etOpeningHours.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String category = spinnerCuisineType.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            android.widget.Toast.makeText(this, "Preencha os campos obrigatórios", android.widget.Toast.LENGTH_SHORT).show();
            return;
        }

        Restaurant restaurant = new Restaurant();
        restaurant.setId(UUID.randomUUID().toString());
        restaurant.setName(name);
        restaurant.setDescription(description);
        restaurant.setPhone(phone);
        restaurant.setAddress(address);
        restaurant.setCategory(category);
        restaurant.setOpeningTime(openingHours);
        restaurant.setClosingTime("22:00"); // Horário padrão
        restaurant.setOwnerId(sessionManager.getUserId());
        restaurant.setOpen(true);
        restaurant.setRating(0.0);
        restaurant.setDeliveryFee(100.0); // Taxa padrão
        restaurant.setMinOrder(200.0); // Valor mínimo padrão

        if (databaseHelper.addRestaurant(restaurant)) {
            android.widget.Toast.makeText(this, "Restaurante adicionado com sucesso!", android.widget.Toast.LENGTH_SHORT).show();
            finish();
        } else {
            android.widget.Toast.makeText(this, "Erro ao adicionar restaurante", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
