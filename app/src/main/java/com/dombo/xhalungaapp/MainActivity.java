/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnLogin, btnRegister, btnViewRestaurants;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeComponents();
        setupClickListeners();
    }

    private void initializeComponents() {
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        btnViewRestaurants = findViewById(R.id.btnViewRestaurants);
    }

    private void setupClickListeners() {
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RegisterActivity.class));
            }
        });

        btnViewRestaurants.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RestaurantsActivity.class));
            }
        });
    }
}

 */

package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnLogin, btnRegister, btnViewRestaurants;
    private TextView tvDeveloperInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeComponents();
        setupClickListeners();
        showDeveloperInfo();
    }

    private void initializeComponents() {
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        btnViewRestaurants = findViewById(R.id.btnViewRestaurants);
        tvDeveloperInfo = findViewById(R.id.tvDeveloperInfo);
    }

    private void setupClickListeners() {
        btnLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });

        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
        });

        btnViewRestaurants.setOnClickListener(v -> {
            startActivity(new Intent(this, RestaurantsActivity.class));
        });
    }

    private void showDeveloperInfo() {
        String developerInfo = "Desenvolvido por Gimo Dombo\n" +
                "Email: dombo1gimo@gmail.com\n" +
                "WhatsApp: +258 84 886 0487\n" +
                "Facebook: Gimo Dombo\n" +
                "Instagram: GimoDombo\n" +
                "LinkedIn: Gimo Dombo";

        tvDeveloperInfo.setText(developerInfo);
    }
}
