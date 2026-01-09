/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initializeComponents();
        setupClickListeners();
    }

    private void initializeComponents() {
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
    }

    private void setupClickListeners() {
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });
    }

    private void loginUser() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Simulação de autenticação - substituir por lógica real
        if (authenticateUser(username, password)) {
            String userType = getUserType(username);
            redirectToDashboard(userType);
        } else {
            Toast.makeText(this, "Credenciais inválidas!", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean authenticateUser(String username, String password) {
        // Simulação - substituir por verificação real no banco de dados
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        String savedPassword = prefs.getString(username + "_password", "");
        return password.equals(savedPassword);
    }

    private String getUserType(String username) {
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        return prefs.getString(username + "_type", "cliente");
    }

    private void redirectToDashboard(String userType) {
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
        finish();
    }
}

 */

package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.User;
import com.dombo.xhalungaapp.utils.SessionManager;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvGoToRegister, tvDeveloperInfo;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        // Verificar se já está logado
        if (sessionManager.isLoggedIn()) {
            redirectToDashboard(sessionManager.getTipoUsuario());
            return;
        }

        initializeComponents();
        setupClickListeners();
        showDeveloperInfo();
    }

    private void initializeComponents() {
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoToRegister = findViewById(R.id.tvGoToRegister);
        tvDeveloperInfo = findViewById(R.id.tvDeveloperInfo);
    }

    private void setupClickListeners() {
        btnLogin.setOnClickListener(v -> loginUser());
        tvGoToRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void showDeveloperInfo() {
        String developerInfo = "Desenvolvido por Gimo Dombo\n" +
                "Email: dombo1gimo@gmail.com\n" +
                "WhatsApp: +258 84 886 0487";

        tvDeveloperInfo.setText(developerInfo);
    }

    private void loginUser() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = databaseHelper.getUser(username, password);
        if (user != null) {
            sessionManager.createLoginSession(user);
            Toast.makeText(this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show();
            redirectToDashboard(user.getTipoUsuario());
        } else {
            Toast.makeText(this, "Credenciais inválidas!", Toast.LENGTH_SHORT).show();
        }
    }

    private void redirectToDashboard(String userType) {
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
        finish();
    }
}
