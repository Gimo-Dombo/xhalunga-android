/*
package com.dombo.xhalungaapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.User;
import java.util.ArrayList;
import java.util.List;

public class ManageUsersActivity extends AppCompatActivity {

    private ListView listViewUsers;
    private Spinner spinnerFilterType;
    private Button btnFilter, btnEditUser, btnDeleteUser;
    private DatabaseHelper databaseHelper;
    private List<User> allUsers;
    private ArrayAdapter<User> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_users);

        databaseHelper = new DatabaseHelper(this);
        initializeComponents();
        setupClickListeners();
        loadAllUsers();
    }

    private void initializeComponents() {
        listViewUsers = findViewById(R.id.listViewUsers);
        spinnerFilterType = findViewById(R.id.spinnerFilterType);
        btnFilter = findViewById(R.id.btnFilter);
        btnEditUser = findViewById(R.id.btnEditUser);
        btnDeleteUser = findViewById(R.id.btnDeleteUser);

        // Configurar toolbar
        try {
            androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
            if (toolbar != null) {
                setSupportActionBar(toolbar);
                getSupportActionBar().setTitle("Gerenciar Usuários");
                getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            }
        } catch (Exception e) {
            // Toolbar não existe
        }

        // Configurar spinner de filtro
        String[] userTypes = {"Todos", "Cliente", "Funcionario", "Delivery", "Gerente", "Admin", "Proprietario"};
        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, userTypes);
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilterType.setAdapter(filterAdapter);
    }

    private void setupClickListeners() {
        btnFilter.setOnClickListener(v -> {
            filterUsers();
        });

        btnEditUser.setOnClickListener(v -> {
            if (listViewUsers.getCheckedItemPosition() != ListView.INVALID_POSITION) {
                User selectedUser = allUsers.get(listViewUsers.getCheckedItemPosition());
                editUser(selectedUser);
            } else {
                Toast.makeText(this, "Selecione um usuário para editar", Toast.LENGTH_SHORT).show();
            }
        });

        btnDeleteUser.setOnClickListener(v -> {
            if (listViewUsers.getCheckedItemPosition() != ListView.INVALID_POSITION) {
                User selectedUser = allUsers.get(listViewUsers.getCheckedItemPosition());
                deleteUser(selectedUser);
            } else {
                Toast.makeText(this, "Selecione um usuário para excluir", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadAllUsers() {
        // TODO: Implementar busca real de usuários do banco de dados
        allUsers = new ArrayList<>();

        // Por enquanto, lista vazia
        updateUsersList(allUsers);
        Toast.makeText(this, "Nenhum usuário cadastrado", Toast.LENGTH_SHORT).show();
    }

    private void filterUsers() {
        String selectedType = spinnerFilterType.getSelectedItem().toString();
        List<User> filteredUsers = new ArrayList<>();

        if (selectedType.equals("Todos")) {
            filteredUsers = allUsers;
        } else {
            for (User user : allUsers) {
                if (user.getTipoUsuario().equals(selectedType.toLowerCase())) {
                    filteredUsers.add(user);
                }
            }
        }

        updateUsersList(filteredUsers);
    }

    private void updateUsersList(List<User> users) {
        adapter = new ArrayAdapter<User>(this,
                android.R.layout.simple_list_item_checked,
                users) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                User user = users.get(position);

                String userInfo = user.getNome() + " " + user.getApelido() +
                        " (" + user.getTipoUsuario() + ")";
                ((android.widget.TextView) view).setText(userInfo);
                return view;
            }
        };

        listViewUsers.setAdapter(adapter);
        listViewUsers.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
    }

    private void editUser(User user) {
        Toast.makeText(this, "Editar usuário: " + user.getNome(), Toast.LENGTH_SHORT).show();
        // TODO: Implementar edição de usuário
    }

    private void deleteUser(User user) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Confirmar Exclusão")
                .setMessage("Tem certeza que deseja excluir o usuário: " + user.getNome() + " " + user.getApelido() + "?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    // TODO: Implementar exclusão no banco de dados
                    allUsers.remove(user);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Usuário excluído com sucesso", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Não", null)
                .show();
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
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.User;
import java.util.ArrayList;
import java.util.List;

public class ManageUsersActivity extends AppCompatActivity {

    private ListView listViewUsers;
    private Spinner spinnerFilterType;
    private Button btnFilter, btnEditUser, btnDeleteUser;
    private DatabaseHelper databaseHelper;
    private List<User> allUsers;
    private ArrayAdapter<User> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_users);

        databaseHelper = new DatabaseHelper(this);
        initializeComponents();
        setupClickListeners();
        loadAllUsers();
    }

    private void initializeComponents() {
        listViewUsers = findViewById(R.id.listViewUsers);
        spinnerFilterType = findViewById(R.id.spinnerFilterType);
        btnFilter = findViewById(R.id.btnFilter);
        btnEditUser = findViewById(R.id.btnEditUser);
        btnDeleteUser = findViewById(R.id.btnDeleteUser);

        // Configurar spinner de filtro
        String[] userTypes = {"Todos", "cliente", "funcionario", "delivery", "gerente", "admin", "proprietario"};
        ArrayAdapter<String> filterAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, userTypes);
        filterAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFilterType.setAdapter(filterAdapter);
    }

    private void setupClickListeners() {
        btnFilter.setOnClickListener(v -> {
            filterUsers();
        });

        btnEditUser.setOnClickListener(v -> {
            if (listViewUsers.getCheckedItemPosition() != ListView.INVALID_POSITION) {
                User selectedUser = allUsers.get(listViewUsers.getCheckedItemPosition());
                editUser(selectedUser);
            } else {
                Toast.makeText(this, "Selecione um usuário para editar", Toast.LENGTH_SHORT).show();
            }
        });

        btnDeleteUser.setOnClickListener(v -> {
            if (listViewUsers.getCheckedItemPosition() != ListView.INVALID_POSITION) {
                User selectedUser = allUsers.get(listViewUsers.getCheckedItemPosition());
                deleteUser(selectedUser);
            } else {
                Toast.makeText(this, "Selecione um usuário para excluir", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadAllUsers() {
        allUsers = databaseHelper.getAllUsers();
        updateUsersList(allUsers);
    }

    private void filterUsers() {
        String selectedType = spinnerFilterType.getSelectedItem().toString();
        List<User> filteredUsers = new ArrayList<>();

        if (selectedType.equals("Todos")) {
            filteredUsers = allUsers;
        } else {
            for (User user : allUsers) {
                if (user.getTipoUsuario().equals(selectedType.toLowerCase())) {
                    filteredUsers.add(user);
                }
            }
        }

        updateUsersList(filteredUsers);
    }

    private void updateUsersList(List<User> users) {
        adapter = new ArrayAdapter<User>(this,
                android.R.layout.simple_list_item_checked,
                users) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                User user = users.get(position);

                String userInfo = user.getNome() + " " + user.getApelido() +
                        " (" + user.getTipoUsuario() + ")";
                ((android.widget.TextView) view).setText(userInfo);
                return view;
            }
        };

        listViewUsers.setAdapter(adapter);
        listViewUsers.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
    }

    private void editUser(User user) {
        Toast.makeText(this, "Editar usuário: " + user.getNome(), Toast.LENGTH_SHORT).show();
        // TODO: Implementar edição de usuário
    }

    private void deleteUser(User user) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Confirmar Exclusão")
                .setMessage("Tem certeza que deseja excluir o usuário: " + user.getNome() + " " + user.getApelido() + "?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    if (databaseHelper.deleteUser(user.getId())) {
                        allUsers.remove(user);
                        adapter.notifyDataSetChanged();
                        Toast.makeText(this, "Usuário excluído com sucesso", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Erro ao excluir usuário", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Não", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
