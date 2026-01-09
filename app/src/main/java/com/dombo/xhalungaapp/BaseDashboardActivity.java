/*
package com.dombo.xhalungaapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BaseDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_profile:
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            case R.id.menu_restaurants:
                startActivity(new Intent(this, RestaurantsActivity.class));
                return true;
            case R.id.menu_logout:
                logout();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }

    private void logout() {
        // Limpar sessão
        Toast.makeText(this, "Logout realizado", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}

 */


package com.dombo.xhalungaapp;

import android.content.Intent;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class BaseDashboardActivity extends AppCompatActivity {

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int itemId = item.getItemId();

        // Usar IDs numéricos temporários
        if (itemId == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (itemId == 1) { // menu_profile
            startActivity(new Intent(this, ProfileActivity.class));
            return true;
        } else if (itemId == 2) { // menu_restaurants
            startActivity(new Intent(this, RestaurantsActivity.class));
            return true;
        } else if (itemId == 3) { // menu_logout
            // TODO: Implementar logout
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
