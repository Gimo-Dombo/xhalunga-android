/*
package com.dombo.xhalungaapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNome, etApelido, etUsername, etEmail, etPassword, etConfirmPassword;
    private Spinner spinnerProvincia, spinnerDistrito, spinnerBairro, spinnerCategoria, spinnerTipoViatura;
    private EditText etAnosExperiencia, etAnoInicio;
    private Button btnRegister, btnPickDate;
    private TextView tvIdade;
    private Calendar calendar;
    private LinearLayout layoutDelivery;

    // Dados de Moçambique
    private String[][] distritos = {
            // Maputo Cidade
            {"KaMpfumo", "Nlhamankulu", "KaMaxakeni", "KaMavota", "KaMubukwana", "KaTembe", "KaNyaka"},
            // Maputo Província
            {"Matola", "Boane", "Magude", "Manhiça", "Marracuene", "Moamba", "Namaacha"},
            // Gaza
            {"Xai-Xai", "Bilene", "Chibuto", "Chicualacuala", "Chigubo", "Chókwè", "Guijá", "Mabalane", "Manjacaze", "Massangena", "Massingir", "Limpopo"},
            // Inhambane
            {"Inhambane", "Funhalouro", "Govuro", "Homoine", "Jangamo", "Mabote", "Massinga", "Morrumbene", "Panda", "Vilanculos", "Zavala"},
            // Sofala
            {"Beira", "Búzi", "Caia", "Chemba", "Cheringoma", "Chibabava", "Dondo", "Gorongosa", "Marromeu", "Machanga", "Maringué", "Muanza", "Nhamatanda"},
            // Manica
            {"Chimoio", "Báruè", "Gondola", "Guro", "Machaze", "Macossa", "Manica", "Mossurize", "Sussundenga", "Tambara", "Vanduzi"},
            // Tete
            {"Tete", "Angónia", "Cahora-Bassa", "Changara", "Chifunde", "Chiuta", "Macanga", "Magoé", "Marávia", "Moatize", "Mutárara", "Tsangano", "Zumbo"},
            // Zambézia
            {"Quelimane", "Alto Molócuè", "Chinde", "Gilé", "Gurué", "Ile", "Inhassunge", "Luabo", "Lugela", "Maganja da Costa", "Milange", "Mocuba", "Mopeia", "Morrumbala", "Namacurra", "Namarroi", "Nicoadala", "Pebane"},
            // Nampula
            {"Nampula", "Angoche", "Eráti", "Lalaua", "Malema", "Meconta", "Mecubúri", "Memba", "Mogincual", "Mogovolas", "Moma", "Monapo", "Mossuril", "Muecate", "Murrupula", "Nacala-a-Velha", "Nacala-Porto", "Rapale"},
            // Cabo Delgado
            {"Pemba", "Ancuabe", "Balama", "Chiúre", "Ibo", "Macomia", "Mecúfi", "Meluco", "Mocímboa da Praia", "Montepuez", "Mueda", "Muidumbe", "Namuno", "Nangade", "Palma", "Quissanga"},
            // Niassa
            {"Lichinga", "Cuamba", "Lago", "Chimbunila", "Majune", "Mandimba", "Marrupa", "Maúa", "Mavago", "Mecanhelas", "Mecula", "Metarica", "Muembe", "N'gauma", "Nipepe", "Sanga"}
    };

    private String[][][] bairros = {
            {{"Central", "Polana", "Sommerschield"}, {"Alto Maé", "Malhangalene"}, {"Museu", "Coop"}, {"FPLM", "Laulane"}, {"George Dimitrov", "Inhagóia"}, {"Tembe", "Mindu"}, {"Inguide", "Incassane"}},
            // ... adicionar bairros para outras províncias
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initializeComponents();
        setupSpinners();
        setupClickListeners();
    }

    private void initializeComponents() {
        etNome = findViewById(R.id.etNome);
        etApelido = findViewById(R.id.etApelido);
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        spinnerProvincia = findViewById(R.id.spinnerProvincia);
        spinnerDistrito = findViewById(R.id.spinnerDistrito);
        spinnerBairro = findViewById(R.id.spinnerBairro);
        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        spinnerTipoViatura = findViewById(R.id.spinnerTipoViatura);
        etAnosExperiencia = findViewById(R.id.etAnosExperiencia);
        etAnoInicio = findViewById(R.id.etAnoInicio);
        btnRegister = findViewById(R.id.btnRegister);
        btnPickDate = findViewById(R.id.btnPickDate);
        tvIdade = findViewById(R.id.tvIdade);
        layoutDelivery = findViewById(R.id.layoutDelivery);

        calendar = Calendar.getInstance();
    }

    private void setupSpinners() {
        // Províncias
        String[] provincias = {
                "Maputo Cidade", "Maputo Província", "Gaza", "Inhambane", "Sofala",
                "Manica", "Tete", "Zambézia", "Nampula", "Cabo Delgado", "Niassa"
        };
        ArrayAdapter<String> provinciaAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, provincias);
        provinciaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProvincia.setAdapter(provinciaAdapter);

        // Categoria de Carta
        String[] categorias = {"Selecionar", "A", "B", "C", "CE", "D"};
        ArrayAdapter<String> categoriaAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categorias);
        categoriaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(categoriaAdapter);

        // Tipo de Viatura
        String[] viaturas = {"Selecionar", "Moto", "Txopela", "Carro Simples", "Camioneta"};
        ArrayAdapter<String> viaturaAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, viaturas);
        viaturaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipoViatura.setAdapter(viaturaAdapter);

        // Configurar spinners para entregador (CÓDIGO MOVIDO PARA AQUI)
        try {
            ArrayAdapter<CharSequence> categoriaEntregadorAdapter = ArrayAdapter.createFromResource(this,
                    R.array.categorias_entregador, android.R.layout.simple_spinner_item);
            categoriaEntregadorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerCategoria.setAdapter(categoriaEntregadorAdapter);

            ArrayAdapter<CharSequence> viaturaEntregadorAdapter = ArrayAdapter.createFromResource(this,
                    R.array.tipos_viatura, android.R.layout.simple_spinner_item);
            viaturaEntregadorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerTipoViatura.setAdapter(viaturaEntregadorAdapter);
        } catch (Exception e) {
            // Se os arrays não existirem, usar os adaptadores padrão acima
        }

        // Listener para província
        spinnerProvincia.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDistritos(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Listener para distrito
        spinnerDistrito.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateBairros(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateDistritos(int provinciaIndex) {
        if (provinciaIndex >= 0 && provinciaIndex < distritos.length) {
            ArrayAdapter<String> distritoAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, distritos[provinciaIndex]);
            distritoAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerDistrito.setAdapter(distritoAdapter);
        }
    }

    private void updateBairros(int distritoIndex) {
        int provinciaIndex = spinnerProvincia.getSelectedItemPosition();
        if (provinciaIndex >= 0 && provinciaIndex < bairros.length &&
                distritoIndex >= 0 && distritoIndex < bairros[provinciaIndex].length) {
            ArrayAdapter<String> bairroAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, bairros[provinciaIndex][distritoIndex]);
            bairroAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerBairro.setAdapter(bairroAdapter);
        }
    }

    private void setupClickListeners() {
        btnPickDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registerUser();
            }
        });
    }

    private void showDatePicker() {
        DatePickerDialog datePicker = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateAge();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        datePicker.show();
    }

    private void updateAge() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        btnPickDate.setText(sdf.format(calendar.getTime()));

        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - calendar.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < calendar.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }
        tvIdade.setText("Idade: " + age + " anos");
    }

    private void registerUser() {
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Senhas não coincidem!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Aqui você implementaria o registro no banco de dados
        Toast.makeText(this, "Registo realizado com sucesso!", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}


 */




package com.dombo.xhalungaapp;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.dombo.xhalungaapp.database.DatabaseHelper;
import com.dombo.xhalungaapp.models.User;
import com.dombo.xhalungaapp.utils.SessionManager;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNome, etApelido, etUsername, etEmail, etPassword, etConfirmPassword, etTelefone;
    private Spinner spinnerProvincia, spinnerDistrito, spinnerBairro, spinnerCategoria, spinnerTipoViatura, spinnerTipoUsuario;
    private EditText etAnosExperiencia, etAnoInicio;
    private Button btnRegister, btnPickDate;
    private TextView tvIdade, tvDeveloperInfo;
    private Calendar calendar;
    private LinearLayout layoutDelivery;
    private DatabaseHelper databaseHelper;
    private SessionManager sessionManager;

    // Dados de Moçambique
    private String[][] distritos = {
            // Maputo Cidade
            {"KaMpfumo", "Nlhamankulu", "KaMaxakeni", "KaMavota", "KaMubukwana", "KaTembe", "KaNyaka"},
            // Maputo Província
            {"Matola", "Boane", "Magude", "Manhiça", "Marracuene", "Moamba", "Namaacha"},
            // Gaza
            {"Xai-Xai", "Bilene", "Chibuto", "Chicualacuala", "Chigubo", "Chókwè", "Guijá", "Mabalane", "Manjacaze", "Massangena", "Massingir", "Limpopo"},
            // Inhambane
            {"Inhambane", "Funhalouro", "Govuro", "Homoine", "Jangamo", "Mabote", "Massinga", "Morrumbene", "Panda", "Vilanculos", "Zavala"},
            // Sofala
            {"Beira", "Búzi", "Caia", "Chemba", "Cheringoma", "Chibabava", "Dondo", "Gorongosa", "Marromeu", "Machanga", "Maringué", "Muanza", "Nhamatanda"},
            // Manica
            {"Chimoio", "Báruè", "Gondola", "Guro", "Machaze", "Macossa", "Manica", "Mossurize", "Sussundenga", "Tambara", "Vanduzi"},
            // Tete
            {"Tete", "Angónia", "Cahora-Bassa", "Changara", "Chifunde", "Chiuta", "Macanga", "Magoé", "Marávia", "Moatize", "Mutárara", "Tsangano", "Zumbo"},
            // Zambézia
            {"Quelimane", "Alto Molócuè", "Chinde", "Gilé", "Gurué", "Ile", "Inhassunge", "Luabo", "Lugela", "Maganja da Costa", "Milange", "Mocuba", "Mopeia", "Morrumbala", "Namacurra", "Namarroi", "Nicoadala", "Pebane"},
            // Nampula
            {"Nampula", "Angoche", "Eráti", "Lalaua", "Malema", "Meconta", "Mecubúri", "Memba", "Mogincual", "Mogovolas", "Moma", "Monapo", "Mossuril", "Muecate", "Murrupula", "Nacala-a-Velha", "Nacala-Porto", "Rapale"},
            // Cabo Delgado
            {"Pemba", "Ancuabe", "Balama", "Chiúre", "Ibo", "Macomia", "Mecúfi", "Meluco", "Mocímboa da Praia", "Montepuez", "Mueda", "Muidumbe", "Namuno", "Nangade", "Palma", "Quissanga"},
            // Niassa
            {"Lichinga", "Cuamba", "Lago", "Chimbunila", "Majune", "Mandimba", "Marrupa", "Maúa", "Mavago", "Mecanhelas", "Mecula", "Metarica", "Muembe", "N'gauma", "Nipepe", "Sanga"}
    };

    private String[][][] bairros = {
            {{"Central", "Polana", "Sommerschield"}, {"Alto Maé", "Malhangalene"}, {"Museu", "Coop"}, {"FPLM", "Laulane"}, {"George Dimitrov", "Inhagóia"}, {"Tembe", "Mindu"}, {"Inguide", "Incassane"}},
            // Adicionar bairros para outras províncias conforme necessário
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        databaseHelper = new DatabaseHelper(this);
        sessionManager = new SessionManager(this);

        initializeComponents();
        setupSpinners();
        setupClickListeners();
        showDeveloperInfo();
    }

    private void initializeComponents() {
        etNome = findViewById(R.id.etNome);
        etApelido = findViewById(R.id.etApelido);
        etUsername = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etTelefone = findViewById(R.id.etTelefone);
        spinnerProvincia = findViewById(R.id.spinnerProvincia);
        spinnerDistrito = findViewById(R.id.spinnerDistrito);
        spinnerBairro = findViewById(R.id.spinnerBairro);
        spinnerTipoUsuario = findViewById(R.id.spinnerTipoUsuario);
        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        spinnerTipoViatura = findViewById(R.id.spinnerTipoViatura);
        etAnosExperiencia = findViewById(R.id.etAnosExperiencia);
        etAnoInicio = findViewById(R.id.etAnoInicio);
        btnRegister = findViewById(R.id.btnRegister);
        btnPickDate = findViewById(R.id.btnPickDate);
        tvIdade = findViewById(R.id.tvIdade);
        tvDeveloperInfo = findViewById(R.id.tvDeveloperInfo);
        layoutDelivery = findViewById(R.id.layoutDelivery);

        calendar = Calendar.getInstance();
    }

    private void showDeveloperInfo() {
        String developerInfo = "Desenvolvido por Gimo Dombo\n" +
                "Email: dombo1gimo@gmail.com\n" +
                "WhatsApp: +258 84 886 0487";

        tvDeveloperInfo.setText(developerInfo);
    }

    private void setupSpinners() {
        // Tipo de Usuário
        ArrayAdapter<CharSequence> tipoUsuarioAdapter = ArrayAdapter.createFromResource(this,
                R.array.tipos_usuario, android.R.layout.simple_spinner_item);
        tipoUsuarioAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipoUsuario.setAdapter(tipoUsuarioAdapter);

        // Províncias
        ArrayAdapter<CharSequence> provinciaAdapter = ArrayAdapter.createFromResource(this,
                R.array.provincias, android.R.layout.simple_spinner_item);
        provinciaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProvincia.setAdapter(provinciaAdapter);

        // Categoria de Carta
        ArrayAdapter<CharSequence> categoriaAdapter = ArrayAdapter.createFromResource(this,
                R.array.categorias_carta, android.R.layout.simple_spinner_item);
        categoriaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(categoriaAdapter);

        // Tipo de Viatura
        ArrayAdapter<CharSequence> viaturaAdapter = ArrayAdapter.createFromResource(this,
                R.array.tipos_viatura, android.R.layout.simple_spinner_item);
        viaturaAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTipoViatura.setAdapter(viaturaAdapter);

        // Listeners
        spinnerTipoUsuario.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedType = parent.getItemAtPosition(position).toString();
                layoutDelivery.setVisibility(selectedType.equals("Delivery") ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerProvincia.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateDistritos(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerDistrito.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateBairros(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void updateDistritos(int provinciaIndex) {
        if (provinciaIndex >= 0 && provinciaIndex < distritos.length) {
            ArrayAdapter<String> distritoAdapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item, distritos[provinciaIndex]);
            distritoAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerDistrito.setAdapter(distritoAdapter);
        }
    }

    private void updateBairros(int distritoIndex) {
        int provinciaIndex = spinnerProvincia.getSelectedItemPosition();
        if (provinciaIndex >= 0 && provinciaIndex < bairros.length &&
                distritoIndex >= 0 && distritoIndex < bairros[provinciaIndex].length) {
            ArrayAdapter<String> bairroAdapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item, bairros[provinciaIndex][distritoIndex]);
            bairroAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerBairro.setAdapter(bairroAdapter);
        }
    }

    private void setupClickListeners() {
        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void showDatePicker() {
        DatePickerDialog datePicker = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            calendar.set(Calendar.YEAR, year);
            calendar.set(Calendar.MONTH, month);
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
            updateAge();
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        datePicker.show();
    }

    private void updateAge() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        btnPickDate.setText(sdf.format(calendar.getTime()));

        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - calendar.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < calendar.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }
        tvIdade.setText("Idade: " + age + " anos");
    }

    private void registerUser() {
        String nome = etNome.getText().toString().trim();
        String apelido = etApelido.getText().toString().trim();
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString();
        String confirmPassword = etConfirmPassword.getText().toString();
        String telefone = etTelefone.getText().toString().trim();
        String tipoUsuario = spinnerTipoUsuario.getSelectedItem().toString().toLowerCase();
        String provincia = spinnerProvincia.getSelectedItem().toString();
        String distrito = spinnerDistrito.getCount() > 0 ? spinnerDistrito.getSelectedItem().toString() : "";
        String bairro = spinnerBairro.getCount() > 0 ? spinnerBairro.getSelectedItem().toString() : "";

        // Validações
        if (nome.isEmpty() || apelido.isEmpty() || username.isEmpty() || email.isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty() || telefone.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos obrigatórios!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Senhas não coincidem!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 6) {
            Toast.makeText(this, "Senha deve ter pelo menos 6 caracteres!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (databaseHelper.checkUsername(username)) {
            Toast.makeText(this, "Nome de usuário já existe!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Calcular idade
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - calendar.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < calendar.get(Calendar.DAY_OF_YEAR)) {
            age--;
        }

        // Criar usuário
        User user = new User();
        user.setId(UUID.randomUUID().toString());
        user.setNome(nome);
        user.setApelido(apelido);
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setTelefone(telefone);
        user.setProvincia(provincia);
        user.setDistrito(distrito);
        user.setBairro(bairro);
        user.setDataNascimento(btnPickDate.getText().toString());
        user.setIdade(age);
        user.setTipoUsuario(tipoUsuario);

        // Campos específicos para delivery
        if (tipoUsuario.equals("delivery")) {
            user.setCategoriaCarta(spinnerCategoria.getSelectedItem().toString());
            user.setTipoViatura(spinnerTipoViatura.getSelectedItem().toString());

            try {
                user.setAnosExperiencia(Integer.parseInt(etAnosExperiencia.getText().toString()));
                user.setAnoInicio(Integer.parseInt(etAnoInicio.getText().toString()));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Preencha corretamente os campos numéricos!", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // Salvar no banco de dados
        if (databaseHelper.addUser(user)) {
            Toast.makeText(this, "Registro realizado com sucesso!", Toast.LENGTH_SHORT).show();

            // Fazer login automático
            User registeredUser = databaseHelper.getUser(username, password);
            if (registeredUser != null) {
                sessionManager.createLoginSession(registeredUser);
                redirectToDashboard(registeredUser.getTipoUsuario());
            } else {
                startActivity(new Intent(this, LoginActivity.class));
            }
            finish();
        } else {
            Toast.makeText(this, "Erro no registro. Tente novamente!", Toast.LENGTH_SHORT).show();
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
