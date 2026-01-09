/*


package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvNome, tvEmail, tvTelefone, tvTipoUsuario, tvLocalizacao;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        loadProfileData();
    }

    private void initializeComponents() {
        tvNome = findViewById(R.id.tvNome);
        tvEmail = findViewById(R.id.tvEmail);
        tvTelefone = findViewById(R.id.tvTelefone);
        tvTipoUsuario = findViewById(R.id.tvTipoUsuario);
        tvLocalizacao = findViewById(R.id.tvLocalizacao);
    }

    private void loadProfileData() {
        // Carregar dados do usuário atual
        com.dombo.xhalungaapp.models.User user = databaseHelper.getUserById(sessionManager.getUserId());

        if (user != null) {
            tvNome.setText(user.getNome() + " " + user.getApelido());
            tvEmail.setText(user.getEmail());
            tvTelefone.setText(user.getTelefone());
            tvTipoUsuario.setText(capitalizeFirstLetter(user.getTipoUsuario()));
            tvLocalizacao.setText(user.getBairro() + ", " + user.getDistrito() + ", " + user.getProvincia());
        }
    }

    private String capitalizeFirstLetter(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}

 */


package com.dombo.xhalungaapp;

import java.util.List;
import com.dombo.xhalungaapp.models.Restaurant;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvNome, tvEmail, tvTelefone, tvTipoUsuario, tvLocalizacao;
    private TextView tvDataNascimento, tvIdade, tvCategoriaCarta, tvTipoViatura, tvAnosExperiencia;
    private MaterialButton btnEditProfile, btnChangePassword, btnLogout;
    private LinearLayout layoutDriverInfo;
    private MaterialCardView cardPersonalInfo, cardContactInfo, cardLocationInfo;
    private BottomNavigationView bottomNavigation;
    private SessionManager sessionManager;
    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        sessionManager = new SessionManager(this);
        databaseHelper = new DatabaseHelper(this);

        initializeComponents();
        setupBottomNavigation();
        setupClickListeners();
        loadProfileData();
    }

    private void initializeComponents() {
        tvNome = findViewById(R.id.tvNome);
        tvEmail = findViewById(R.id.tvEmail);
        tvTelefone = findViewById(R.id.tvTelefone);
        tvTipoUsuario = findViewById(R.id.tvTipoUsuario);
        tvLocalizacao = findViewById(R.id.tvLocalizacao);
        tvDataNascimento = findViewById(R.id.tvDataNascimento);
        tvIdade = findViewById(R.id.tvIdade);
        tvCategoriaCarta = findViewById(R.id.tvCategoriaCarta);
        tvTipoViatura = findViewById(R.id.tvTipoViatura);
        tvAnosExperiencia = findViewById(R.id.tvAnosExperiencia);

        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnLogout = findViewById(R.id.btnLogout);

        layoutDriverInfo = findViewById(R.id.layoutDriverInfo);
        cardPersonalInfo = findViewById(R.id.cardPersonalInfo);
        cardContactInfo = findViewById(R.id.cardContactInfo);
        cardLocationInfo = findViewById(R.id.cardLocationInfo);

        bottomNavigation = findViewById(R.id.bottomNavigation);
    }

    private void setupBottomNavigation() {
        bottomNavigation.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.navigation_home) {
                redirectToDashboard();
                return true;
            } else if (itemId == R.id.navigation_orders) {
                startActivity(new Intent(this, MyOrdersActivity.class));
                return true;
            } else if (itemId == R.id.navigation_restaurants) {
                startActivity(new Intent(this, RestaurantsActivity.class));
                return true;
            } else if (itemId == R.id.navigation_profile) {
                // Já está no perfil
                return true;
            }
            return false;
        });

        bottomNavigation.setSelectedItemId(R.id.navigation_profile);
    }

    private void setupClickListeners() {
        btnEditProfile.setOnClickListener(v -> {
            editProfile();
        });

        btnChangePassword.setOnClickListener(v -> {
            changePassword();
        });

        btnLogout.setOnClickListener(v -> {
            logout();
        });

        // Botões de ação rápida
        MaterialButton btnContactSupport = findViewById(R.id.btnContactSupport);
        MaterialButton btnPrivacyPolicy = findViewById(R.id.btnPrivacyPolicy);
        MaterialButton btnTermsOfService = findViewById(R.id.btnTermsOfService);

        btnContactSupport.setOnClickListener(v -> {
            contactSupport();
        });

        btnPrivacyPolicy.setOnClickListener(v -> {
            showPrivacyPolicy();
        });

        btnTermsOfService.setOnClickListener(v -> {
            showTermsOfService();
        });
    }

    private void loadProfileData() {
        // Carregar dados do usuário atual
        com.dombo.xhalungaapp.models.User user = databaseHelper.getUserById(sessionManager.getUserId());

        if (user != null) {
            // Informações pessoais
            tvNome.setText(user.getNome() + " " + user.getApelido());
            tvEmail.setText(user.getEmail());
            tvTelefone.setText(user.getTelefone() != null ? user.getTelefone() : "Não informado");
            tvTipoUsuario.setText(capitalizeFirstLetter(user.getTipoUsuario()));

            // Data de nascimento e idade
            if (user.getDataNascimento() != null) {
                tvDataNascimento.setText(user.getDataNascimento());
            } else {
                tvDataNascimento.setText("Não informada");
            }

            if (user.getIdade() > 0) {
                tvIdade.setText(user.getIdade() + " anos");
            } else {
                tvIdade.setText("Não informada");
            }

            // Localização
            String localizacao = user.getBairro() + ", " + user.getDistrito() + ", " + user.getProvincia();
            tvLocalizacao.setText(localizacao.isEmpty() ? "Não informada" : localizacao);

            // Informações específicas para entregadores
            if ("delivery".equals(user.getTipoUsuario())) {
                layoutDriverInfo.setVisibility(View.VISIBLE);
                tvCategoriaCarta.setText(user.getCategoriaCarta() != null ? user.getCategoriaCarta() : "Não informada");
                tvTipoViatura.setText(user.getTipoViatura() != null ? user.getTipoViatura() : "Não informada");

                if (user.getAnosExperiencia() > 0) {
                    tvAnosExperiencia.setText(user.getAnosExperiencia() + " anos");
                } else {
                    tvAnosExperiencia.setText("Não informada");
                }
            } else {
                layoutDriverInfo.setVisibility(View.GONE);
            }

            // Atualizar estatísticas baseadas no tipo de usuário
            updateUserStatistics(user.getTipoUsuario());
        }
    }

    private void updateUserStatistics(String userType) {
        TextView tvOrdersCount = findViewById(R.id.tvOrdersCount);
        TextView tvCompletedDeliveries = findViewById(R.id.tvCompletedDeliveries);
        TextView tvRestaurantsManaged = findViewById(R.id.tvRestaurantsManaged);

        LinearLayout layoutClientStats = findViewById(R.id.layoutClientStats);
        LinearLayout layoutDeliveryStats = findViewById(R.id.layoutDeliveryStats);
        LinearLayout layoutManagerStats = findViewById(R.id.layoutManagerStats);

        switch (userType) {
            case "cliente":
                layoutClientStats.setVisibility(View.VISIBLE);
                layoutDeliveryStats.setVisibility(View.GONE);
                layoutManagerStats.setVisibility(View.GONE);

                int ordersCount = databaseHelper.getUserOrdersCount(sessionManager.getUserId());
                tvOrdersCount.setText(String.valueOf(ordersCount));
                break;

            case "delivery":
                layoutClientStats.setVisibility(View.GONE);
                layoutDeliveryStats.setVisibility(View.VISIBLE);
                layoutManagerStats.setVisibility(View.GONE);

                int completedDeliveries = getCompletedDeliveriesCount();
                tvCompletedDeliveries.setText(String.valueOf(completedDeliveries));
                break;

            case "gerente":
            case "proprietario":
                layoutClientStats.setVisibility(View.GONE);
                layoutDeliveryStats.setVisibility(View.GONE);
                layoutManagerStats.setVisibility(View.VISIBLE);

                int restaurantsManaged = getRestaurantsManagedCount();
                tvRestaurantsManaged.setText(String.valueOf(restaurantsManaged));
                break;
        }
    }

    private int getCompletedDeliveriesCount() {
        // TODO: Implementar contagem de entregas concluídas
        return 45; // Exemplo
    }

    private int getRestaurantsManagedCount() {
        List<com.dombo.xhalungaapp.models.Restaurant> restaurants =
                databaseHelper.getRestaurantsByOwner(sessionManager.getUserId());
        return restaurants.size();
    }

    private void editProfile() {
        Intent intent = new Intent(this, EditProfileActivity.class);
        startActivity(intent);
    }

    private void changePassword() {
        // TODO: Implementar mudança de senha
        android.widget.Toast.makeText(this, "Funcionalidade em desenvolvimento", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void logout() {
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Confirmar Logout")
                .setMessage("Tem certeza que deseja sair da sua conta?")
                .setPositiveButton("Sair", (dialog, which) -> {
                    sessionManager.logout();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void contactSupport() {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:suporte@xhalunga.com"));
        intent.putExtra(Intent.EXTRA_SUBJECT, "Suporte - Xhalunga App");
        intent.putExtra(Intent.EXTRA_TEXT, "Preciso de ajuda com...");

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            android.widget.Toast.makeText(this, "Nenhum app de email encontrado", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void showPrivacyPolicy() {
        // TODO: Implementar política de privacidade
        android.widget.Toast.makeText(this, "Política de Privacidade", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void showTermsOfService() {
        // TODO: Implementar termos de serviço
        android.widget.Toast.makeText(this, "Termos de Serviço", android.widget.Toast.LENGTH_SHORT).show();
    }

    private void redirectToDashboard() {
        String userType = sessionManager.getTipoUsuario();
        Intent intent;

        switch (userType) {
            case "admin":
                intent = new Intent(this, AdminDashboardActivity.class);
                break;
            case "gerente":
                intent = new Intent(this, GerenteDashboardActivity.class);
                break;
            case "proprietario":
                intent = new Intent(this, ProprietarioDashboardActivity.class);
                break;
            case "funcionario":
                intent = new Intent(this, FuncionarioDashboardActivity.class);
                break;
            case "delivery":
                intent = new Intent(this, DeliveryDashboardActivity.class);
                break;
            default:
                intent = new Intent(this, ClienteDashboardActivity.class);
        }

        startActivity(intent);
    }

    private String capitalizeFirstLetter(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        return text.substring(0, 1).toUpperCase() + text.substring(1);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfileData();
        bottomNavigation.setSelectedItemId(R.id.navigation_profile);
    }
}
