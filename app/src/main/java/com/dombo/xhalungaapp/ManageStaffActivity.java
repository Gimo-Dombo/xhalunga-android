package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.User;
import java.util.List;

public class ManageStaffActivity extends AppCompatActivity {

    private ListView listViewStaff;
    private Button btnAddStaff, btnFilter;
    private DatabaseHelper databaseHelper;
    private List<User> staffMembers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_staff);

        databaseHelper = new DatabaseHelper(this);
        initializeComponents();
        setupClickListeners();
        loadStaff();
    }

    private void initializeComponents() {
        listViewStaff = findViewById(R.id.listViewStaff);
        btnAddStaff = findViewById(R.id.btnAddStaff);
        btnFilter = findViewById(R.id.btnFilter);
    }

    private void setupClickListeners() {
        btnAddStaff.setOnClickListener(v -> {
            // TODO: Implementar adição de funcionário
            android.widget.Toast.makeText(this, "Adicionar Funcionário em desenvolvimento",
                    android.widget.Toast.LENGTH_SHORT).show();
        });

        btnFilter.setOnClickListener(v -> {
            // TODO: Implementar filtros
            android.widget.Toast.makeText(this, "Filtros em desenvolvimento",
                    android.widget.Toast.LENGTH_SHORT).show();
        });
    }

    private void loadStaff() {
        // Carregar funcionários do restaurante atual
        staffMembers = databaseHelper.getUsersByType("funcionario");
        // TODO: Filtrar por restaurante específico

        android.widget.ArrayAdapter<User> adapter = new android.widget.ArrayAdapter<User>(this,
                android.R.layout.simple_list_item_1, staffMembers) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                User staff = staffMembers.get(position);
                ((android.widget.TextView) view).setText(staff.getNome() + " " + staff.getApelido());
                return view;
            }
        };

        listViewStaff.setAdapter(adapter);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
