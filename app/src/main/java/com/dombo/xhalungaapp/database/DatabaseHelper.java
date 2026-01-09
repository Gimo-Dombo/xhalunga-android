/*
        package com.dombo.xhalungaapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.dombo.xhalungaapp.models.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Constantes do Banco de Dados
    private static final String DATABASE_NAME = "XhalungaApp.db";
    private static final int DATABASE_VERSION = 3;

    // Nomes das Tabelas
    private static final String TABLE_USERS = "users";
    private static final String TABLE_RESTAURANTS = "restaurants";
    private static final String TABLE_MENU_ITEMS = "menu_items";
    private static final String TABLE_ORDERS = "orders";
    private static final String TABLE_ORDER_ITEMS = "order_items";
    private static final String TABLE_INVENTORY = "inventory";
    private static final String TABLE_PAYMENTS = "payments";
    private static final String TABLE_REVIEWS = "reviews";
    private static final String TABLE_CATEGORIES = "categories";
    private static final String TABLE_FAVORITES = "favorites";

    // Colunas Comuns
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_CREATED_AT = "created_at";
    private static final String COLUMN_UPDATED_AT = "updated_at";

    // Colunas da Tabela USERS
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_NOME = "nome";
    private static final String COLUMN_APELIDO = "apelido";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_TELEFONE = "telefone";
    private static final String COLUMN_PROVINCIA = "provincia";
    private static final String COLUMN_DISTRITO = "distrito";
    private static final String COLUMN_BAIRRO = "bairro";
    private static final String COLUMN_DATA_NASCIMENTO = "data_nascimento";
    private static final String COLUMN_IDADE = "idade";
    private static final String COLUMN_TIPO_USUARIO = "tipo_usuario";
    private static final String COLUMN_CATEGORIA_CARTA = "categoria_carta";
    private static final String COLUMN_TIPO_VIATURA = "tipo_viatura";
    private static final String COLUMN_ANOS_EXPERIENCIA = "anos_experiencia";
    private static final String COLUMN_ANO_INICIO = "ano_inicio";
    private static final String COLUMN_FOTO_PERFIL = "foto_perfil";
    private static final String COLUMN_STATUS = "status";

    // Colunas da Tabela RESTAURANTS
    private static final String COLUMN_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_RESTAURANT_NAME = "name";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_ADDRESS = "address";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_EMAIL_RESTAURANT = "email";
    private static final String COLUMN_IMAGE_URL = "image_url";
    private static final String COLUMN_RATING = "rating";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_IS_OPEN = "is_open";
    private static final String COLUMN_OPENING_TIME = "opening_time";
    private static final String COLUMN_CLOSING_TIME = "closing_time";
    private static final String COLUMN_DELIVERY_FEE = "delivery_fee";
    private static final String COLUMN_MIN_ORDER = "min_order";
    private static final String COLUMN_OWNER_ID = "owner_id";

    // Colunas da Tabela MENU_ITEMS
    private static final String COLUMN_MENU_ITEM_ID = "menu_item_id";
    private static final String COLUMN_MENU_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_MENU_NOME = "nome";
    private static final String COLUMN_MENU_DESCRICAO = "descricao";
    private static final String COLUMN_MENU_PRECO = "preco";
    private static final String COLUMN_MENU_CATEGORIA = "categoria";
    private static final String COLUMN_MENU_DISPONIVEL = "disponivel";
    private static final String COLUMN_MENU_IMAGEM = "imagem";
    private static final String COLUMN_MENU_TEMPO_PREPARO = "tempo_preparo";
    private static final String COLUMN_MENU_INGREDIENTES = "ingredientes";

    // Colunas da Tabela ORDERS
    private static final String COLUMN_ORDER_ID = "order_id";
    private static final String COLUMN_CLIENTE_ID = "cliente_id";
    private static final String COLUMN_RESTAURANTE_ID = "restaurante_id";
    private static final String COLUMN_ENTREGADOR_ID = "entregador_id";
    private static final String COLUMN_TOTAL = "total";
    private static final String COLUMN_STATUS_ORDER = "status";
    private static final String COLUMN_TIPO_ENTREGA = "tipo_entrega";
    private static final String COLUMN_ENDERECO_ENTREGA = "endereco_entrega";
    private static final String COLUMN_DATA_PEDIDO = "data_pedido";
    private static final String COLUMN_DATA_ENTREGA = "data_entrega";
    private static final String COLUMN_METODO_PAGAMENTO = "metodo_pagamento";
    private static final String COLUMN_OBSERVACOES = "observacoes";
    private static final String COLUMN_TEMPO_ESTIMADO = "tempo_estimado";

    // Colunas da Tabela ORDER_ITEMS
    private static final String COLUMN_ORDER_ITEM_ID = "order_item_id";
    private static final String COLUMN_ORDER_ID_FK = "order_id_fk";
    private static final String COLUMN_PRODUTO_ID = "produto_id";
    private static final String COLUMN_PRODUTO_NOME = "produto_nome";
    private static final String COLUMN_QUANTIDADE = "quantidade";
    private static final String COLUMN_PRECO_UNITARIO = "preco_unitario";
    private static final String COLUMN_SUBTOTAL = "subtotal";
    private static final String COLUMN_OBSERVACOES_ITEM = "observacoes_item";

    // Colunas da Tabela INVENTORY
    private static final String COLUMN_INVENTORY_ID = "inventory_id";
    private static final String COLUMN_INVENTORY_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_ITEM_NOME = "item_nome";
    private static final String COLUMN_ITEM_CATEGORIA = "item_categoria";
    private static final String COLUMN_QUANTIDADE_STOCK = "quantidade_stock";
    private static final String COLUMN_QUANTIDADE_MINIMA = "quantidade_minima";
    private static final String COLUMN_UNIDADE_MEDIDA = "unidade_medida";
    private static final String COLUMN_FORNECEDOR = "fornecedor";
    private static final String COLUMN_CUSTO_UNITARIO = "custo_unitario";
    private static final String COLUMN_VALOR_TOTAL = "valor_total";
    private static final String COLUMN_DATA_ULTIMA_REPOSICAO = "data_ultima_reposicao";
    private static final String COLUMN_LOCALIZACAO = "localizacao";
    private static final String COLUMN_CODIGO_BARRAS = "codigo_barras";

    // Colunas da Tabela PAYMENTS
    private static final String COLUMN_PAYMENT_ID = "payment_id";
    private static final String COLUMN_PAYMENT_ORDER_ID = "order_id";
    private static final String COLUMN_PAYMENT_METHOD = "payment_method";
    private static final String COLUMN_AMOUNT = "amount";
    private static final String COLUMN_TRANSACTION_ID = "transaction_id";
    private static final String COLUMN_PAYMENT_STATUS = "payment_status";
    private static final String COLUMN_PAYMENT_DATE = "payment_date";

    // Colunas da Tabela REVIEWS
    private static final String COLUMN_REVIEW_ID = "review_id";
    private static final String COLUMN_REVIEW_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_REVIEW_USER_ID = "user_id";
    private static final String COLUMN_RATING_REVIEW = "rating";
    private static final String COLUMN_COMMENT = "comment";
    private static final String COLUMN_REVIEW_DATE = "review_date";

    // Colunas da Tabela CATEGORIES
    private static final String COLUMN_CATEGORY_ID = "category_id";
    private static final String COLUMN_CATEGORY_NAME = "category_name";
    private static final String COLUMN_CATEGORY_DESCRIPTION = "category_description";
    private static final String COLUMN_CATEGORY_IMAGE = "category_image";

    // Colunas da Tabela FAVORITES
    private static final String COLUMN_FAVORITE_ID = "favorite_id";
    private static final String COLUMN_FAVORITE_USER_ID = "user_id";
    private static final String COLUMN_FAVORITE_RESTAURANT_ID = "restaurant_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        createUsersTable(db);
        createRestaurantsTable(db);
        createMenuItemsTable(db);
        createOrdersTable(db);
        createOrderItemsTable(db);
        createInventoryTable(db);
        createPaymentsTable(db);
        createReviewsTable(db);
        createCategoriesTable(db);
        createFavoritesTable(db);

        // Inserir dados iniciais
        insertInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORITES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REVIEWS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PAYMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MENU_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESTAURANTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // ========== CRIAÇÃO DE TABELAS ==========

    private void createUsersTable(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_USER_ID + " TEXT PRIMARY KEY,"
                + COLUMN_NOME + " TEXT NOT NULL,"
                + COLUMN_APELIDO + " TEXT NOT NULL,"
                + COLUMN_USERNAME + " TEXT UNIQUE NOT NULL,"
                + COLUMN_EMAIL + " TEXT,"
                + COLUMN_PASSWORD + " TEXT NOT NULL,"
                + COLUMN_TELEFONE + " TEXT,"
                + COLUMN_PROVINCIA + " TEXT,"
                + COLUMN_DISTRITO + " TEXT,"
                + COLUMN_BAIRRO + " TEXT,"
                + COLUMN_DATA_NASCIMENTO + " TEXT,"
                + COLUMN_IDADE + " INTEGER,"
                + COLUMN_TIPO_USUARIO + " TEXT NOT NULL,"
                + COLUMN_CATEGORIA_CARTA + " TEXT,"
                + COLUMN_TIPO_VIATURA + " TEXT,"
                + COLUMN_ANOS_EXPERIENCIA + " INTEGER,"
                + COLUMN_ANO_INICIO + " INTEGER,"
                + COLUMN_FOTO_PERFIL + " TEXT,"
                + COLUMN_STATUS + " INTEGER DEFAULT 1,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";
        db.execSQL(CREATE_USERS_TABLE);
    }

    private void createRestaurantsTable(SQLiteDatabase db) {
        String CREATE_RESTAURANTS_TABLE = "CREATE TABLE " + TABLE_RESTAURANTS + "("
                + COLUMN_RESTAURANT_ID + " TEXT PRIMARY KEY,"
                + COLUMN_RESTAURANT_NAME + " TEXT NOT NULL,"
                + COLUMN_DESCRIPTION + " TEXT,"
                + COLUMN_ADDRESS + " TEXT,"
                + COLUMN_PHONE + " TEXT,"
                + COLUMN_EMAIL_RESTAURANT + " TEXT,"
                + COLUMN_IMAGE_URL + " TEXT,"
                + COLUMN_RATING + " REAL DEFAULT 0.0,"
                + COLUMN_CATEGORY + " TEXT,"
                + COLUMN_IS_OPEN + " INTEGER DEFAULT 1,"
                + COLUMN_OPENING_TIME + " TEXT,"
                + COLUMN_CLOSING_TIME + " TEXT,"
                + COLUMN_DELIVERY_FEE + " REAL DEFAULT 0.0,"
                + COLUMN_MIN_ORDER + " REAL DEFAULT 0.0,"
                + COLUMN_OWNER_ID + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_OWNER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ")" + ")";
        db.execSQL(CREATE_RESTAURANTS_TABLE);
    }

    private void createMenuItemsTable(SQLiteDatabase db) {
        String CREATE_MENU_ITEMS_TABLE = "CREATE TABLE " + TABLE_MENU_ITEMS + "("
                + COLUMN_MENU_ITEM_ID + " TEXT PRIMARY KEY,"
                + COLUMN_MENU_RESTAURANT_ID + " TEXT,"
                + COLUMN_MENU_NOME + " TEXT NOT NULL,"
                + COLUMN_MENU_DESCRICAO + " TEXT,"
                + COLUMN_MENU_PRECO + " REAL NOT NULL,"
                + COLUMN_MENU_CATEGORIA + " TEXT,"
                + COLUMN_MENU_DISPONIVEL + " INTEGER DEFAULT 1,"
                + COLUMN_MENU_IMAGEM + " TEXT,"
                + COLUMN_MENU_TEMPO_PREPARO + " INTEGER DEFAULT 15,"
                + COLUMN_MENU_INGREDIENTES + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_MENU_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + ")" + ")";
        db.execSQL(CREATE_MENU_ITEMS_TABLE);
    }

    private void createOrdersTable(SQLiteDatabase db) {
        String CREATE_ORDERS_TABLE = "CREATE TABLE " + TABLE_ORDERS + "("
                + COLUMN_ORDER_ID + " TEXT PRIMARY KEY,"
                + COLUMN_CLIENTE_ID + " TEXT,"
                + COLUMN_RESTAURANTE_ID + " TEXT,"
                + COLUMN_ENTREGADOR_ID + " TEXT,"
                + COLUMN_TOTAL + " REAL,"
                + COLUMN_STATUS_ORDER + " TEXT,"
                + COLUMN_TIPO_ENTREGA + " TEXT,"
                + COLUMN_ENDERECO_ENTREGA + " TEXT,"
                + COLUMN_DATA_PEDIDO + " INTEGER,"
                + COLUMN_DATA_ENTREGA + " INTEGER,"
                + COLUMN_METODO_PAGAMENTO + " TEXT,"
                + COLUMN_OBSERVACOES + " TEXT,"
                + COLUMN_TEMPO_ESTIMADO + " INTEGER,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_CLIENTE_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + "),"
                + "FOREIGN KEY(" + COLUMN_RESTAURANTE_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + "),"
                + "FOREIGN KEY(" + COLUMN_ENTREGADOR_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ")" + ")";
        db.execSQL(CREATE_ORDERS_TABLE);
    }

    private void createOrderItemsTable(SQLiteDatabase db) {
        String CREATE_ORDER_ITEMS_TABLE = "CREATE TABLE " + TABLE_ORDER_ITEMS + "("
                + COLUMN_ORDER_ITEM_ID + " TEXT PRIMARY KEY,"
                + COLUMN_ORDER_ID_FK + " TEXT,"
                + COLUMN_PRODUTO_ID + " TEXT,"
                + COLUMN_PRODUTO_NOME + " TEXT,"
                + COLUMN_QUANTIDADE + " INTEGER,"
                + COLUMN_PRECO_UNITARIO + " REAL,"
                + COLUMN_SUBTOTAL + " REAL,"
                + COLUMN_OBSERVACOES_ITEM + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_ORDER_ID_FK + ") REFERENCES " + TABLE_ORDERS + "(" + COLUMN_ORDER_ID + ")" + ")";
        db.execSQL(CREATE_ORDER_ITEMS_TABLE);
    }

    private void createInventoryTable(SQLiteDatabase db) {
        String CREATE_INVENTORY_TABLE = "CREATE TABLE " + TABLE_INVENTORY + "("
                + COLUMN_INVENTORY_ID + " TEXT PRIMARY KEY,"
                + COLUMN_INVENTORY_RESTAURANT_ID + " TEXT,"
                + COLUMN_ITEM_NOME + " TEXT NOT NULL,"
                + COLUMN_ITEM_CATEGORIA + " TEXT,"
                + COLUMN_QUANTIDADE_STOCK + " INTEGER,"
                + COLUMN_QUANTIDADE_MINIMA + " INTEGER,"
                + COLUMN_UNIDADE_MEDIDA + " TEXT,"
                + COLUMN_FORNECEDOR + " TEXT,"
                + COLUMN_CUSTO_UNITARIO + " REAL,"
                + COLUMN_VALOR_TOTAL + " REAL,"
                + COLUMN_DATA_ULTIMA_REPOSICAO + " INTEGER,"
                + COLUMN_LOCALIZACAO + " TEXT,"
                + COLUMN_CODIGO_BARRAS + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_INVENTORY_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + ")" + ")";
        db.execSQL(CREATE_INVENTORY_TABLE);
    }

    private void createPaymentsTable(SQLiteDatabase db) {
        String CREATE_PAYMENTS_TABLE = "CREATE TABLE " + TABLE_PAYMENTS + "("
                + COLUMN_PAYMENT_ID + " TEXT PRIMARY KEY,"
                + COLUMN_PAYMENT_ORDER_ID + " TEXT,"
                + COLUMN_PAYMENT_METHOD + " TEXT,"
                + COLUMN_AMOUNT + " REAL,"
                + COLUMN_TRANSACTION_ID + " TEXT,"
                + COLUMN_PAYMENT_STATUS + " TEXT,"
                + COLUMN_PAYMENT_DATE + " INTEGER,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_PAYMENT_ORDER_ID + ") REFERENCES " + TABLE_ORDERS + "(" + COLUMN_ORDER_ID + ")" + ")";
        db.execSQL(CREATE_PAYMENTS_TABLE);
    }

    private void createReviewsTable(SQLiteDatabase db) {
        String CREATE_REVIEWS_TABLE = "CREATE TABLE " + TABLE_REVIEWS + "("
                + COLUMN_REVIEW_ID + " TEXT PRIMARY KEY,"
                + COLUMN_REVIEW_RESTAURANT_ID + " TEXT,"
                + COLUMN_REVIEW_USER_ID + " TEXT,"
                + COLUMN_RATING_REVIEW + " REAL,"
                + COLUMN_COMMENT + " TEXT,"
                + COLUMN_REVIEW_DATE + " INTEGER,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_REVIEW_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + "),"
                + "FOREIGN KEY(" + COLUMN_REVIEW_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ")" + ")";
        db.execSQL(CREATE_REVIEWS_TABLE);
    }

    private void createCategoriesTable(SQLiteDatabase db) {
        String CREATE_CATEGORIES_TABLE = "CREATE TABLE " + TABLE_CATEGORIES + "("
                + COLUMN_CATEGORY_ID + " TEXT PRIMARY KEY,"
                + COLUMN_CATEGORY_NAME + " TEXT NOT NULL,"
                + COLUMN_CATEGORY_DESCRIPTION + " TEXT,"
                + COLUMN_CATEGORY_IMAGE + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";
        db.execSQL(CREATE_CATEGORIES_TABLE);
    }

    private void createFavoritesTable(SQLiteDatabase db) {
        String CREATE_FAVORITES_TABLE = "CREATE TABLE " + TABLE_FAVORITES + "("
                + COLUMN_FAVORITE_ID + " TEXT PRIMARY KEY,"
                + COLUMN_FAVORITE_USER_ID + " TEXT,"
                + COLUMN_FAVORITE_RESTAURANT_ID + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_FAVORITE_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + "),"
                + "FOREIGN KEY(" + COLUMN_FAVORITE_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + ")" + ")";
        db.execSQL(CREATE_FAVORITES_TABLE);
    }

    // ========== OPERAÇÕES CRUD PARA USUÁRIOS ==========

    public boolean addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_USER_ID, user.getId());
        values.put(COLUMN_NOME, user.getNome());
        values.put(COLUMN_APELIDO, user.getApelido());
        values.put(COLUMN_USERNAME, user.getUsername());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_PASSWORD, user.getPassword());
        values.put(COLUMN_TELEFONE, user.getTelefone());
        values.put(COLUMN_PROVINCIA, user.getProvincia());
        values.put(COLUMN_DISTRITO, user.getDistrito());
        values.put(COLUMN_BAIRRO, user.getBairro());
        values.put(COLUMN_DATA_NASCIMENTO, user.getDataNascimento());
        values.put(COLUMN_IDADE, user.getIdade());
        values.put(COLUMN_TIPO_USUARIO, user.getTipoUsuario());
        values.put(COLUMN_CATEGORIA_CARTA, user.getCategoriaCarta());
        values.put(COLUMN_TIPO_VIATURA, user.getTipoViatura());
        values.put(COLUMN_ANOS_EXPERIENCIA, user.getAnosExperiencia());
        values.put(COLUMN_ANO_INICIO, user.getAnoInicio());
        values.put(COLUMN_FOTO_PERFIL, user.getFotoPerfil());

        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    public User getUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        Cursor cursor = db.query(TABLE_USERS,
                null,
                COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?",
                new String[]{username, password},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            user = cursorToUser(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return user;
    }

    public User getUserById(String userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        Cursor cursor = db.query(TABLE_USERS,
                null,
                COLUMN_USER_ID + " = ?",
                new String[]{userId},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            user = cursorToUser(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return user;
    }

    public boolean updateUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NOME, user.getNome());
        values.put(COLUMN_APELIDO, user.getApelido());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_TELEFONE, user.getTelefone());
        values.put(COLUMN_PROVINCIA, user.getProvincia());
        values.put(COLUMN_DISTRITO, user.getDistrito());
        values.put(COLUMN_BAIRRO, user.getBairro());
        values.put(COLUMN_DATA_NASCIMENTO, user.getDataNascimento());
        values.put(COLUMN_IDADE, user.getIdade());
        values.put(COLUMN_FOTO_PERFIL, user.getFotoPerfil());
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int result = db.update(TABLE_USERS, values,
                COLUMN_USER_ID + " = ?",
                new String[]{user.getId()});

        db.close();
        return result > 0;
    }

    public boolean deleteUser(String userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_USERS,
                COLUMN_USER_ID + " = ?",
                new String[]{userId});
        db.close();
        return result > 0;
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, null, null, null, null, COLUMN_CREATED_AT + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                users.add(cursorToUser(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return users;
    }

    public List<User> getUsersByType(String userType) {
        List<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                null,
                COLUMN_TIPO_USUARIO + " = ?",
                new String[]{userType},
                null, null, COLUMN_NOME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                users.add(cursorToUser(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return users;
    }

    // ========== OPERAÇÕES CRUD PARA RESTAURANTES ==========

    public boolean addRestaurant(Restaurant restaurant) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_RESTAURANT_ID, restaurant.getId());
        values.put(COLUMN_RESTAURANT_NAME, restaurant.getName());
        values.put(COLUMN_DESCRIPTION, restaurant.getDescription());
        values.put(COLUMN_ADDRESS, restaurant.getAddress());
        values.put(COLUMN_PHONE, restaurant.getPhone());
        values.put(COLUMN_EMAIL_RESTAURANT, restaurant.getEmail());
        values.put(COLUMN_IMAGE_URL, restaurant.getImageUrl());
        values.put(COLUMN_RATING, restaurant.getRating());
        values.put(COLUMN_CATEGORY, restaurant.getCategory());
        values.put(COLUMN_IS_OPEN, restaurant.isOpen() ? 1 : 0);
        values.put(COLUMN_OPENING_TIME, restaurant.getOpeningTime());
        values.put(COLUMN_CLOSING_TIME, restaurant.getClosingTime());
        values.put(COLUMN_DELIVERY_FEE, restaurant.getDeliveryFee());
        values.put(COLUMN_MIN_ORDER, restaurant.getMinOrder());
        values.put(COLUMN_OWNER_ID, restaurant.getOwnerId());

        long result = db.insert(TABLE_RESTAURANTS, null, values);
        db.close();
        return result != -1;
    }

    public Restaurant getRestaurantById(String restaurantId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Restaurant restaurant = null;

        Cursor cursor = db.query(TABLE_RESTAURANTS,
                null,
                COLUMN_RESTAURANT_ID + " = ?",
                new String[]{restaurantId},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            restaurant = cursorToRestaurant(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return restaurant;
    }

    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RESTAURANTS, null, null, null, null, null, COLUMN_RESTAURANT_NAME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                restaurants.add(cursorToRestaurant(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return restaurants;
    }

    public List<Restaurant> getRestaurantsByOwner(String ownerId) {
        List<Restaurant> restaurants = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RESTAURANTS,
                null,
                COLUMN_OWNER_ID + " = ?",
                new String[]{ownerId},
                null, null, COLUMN_RESTAURANT_NAME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                restaurants.add(cursorToRestaurant(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return restaurants;
    }

    public boolean updateRestaurant(Restaurant restaurant) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_RESTAURANT_NAME, restaurant.getName());
        values.put(COLUMN_DESCRIPTION, restaurant.getDescription());
        values.put(COLUMN_ADDRESS, restaurant.getAddress());
        values.put(COLUMN_PHONE, restaurant.getPhone());
        values.put(COLUMN_EMAIL_RESTAURANT, restaurant.getEmail());
        values.put(COLUMN_IMAGE_URL, restaurant.getImageUrl());
        values.put(COLUMN_RATING, restaurant.getRating());
        values.put(COLUMN_CATEGORY, restaurant.getCategory());
        values.put(COLUMN_IS_OPEN, restaurant.isOpen() ? 1 : 0);
        values.put(COLUMN_OPENING_TIME, restaurant.getOpeningTime());
        values.put(COLUMN_CLOSING_TIME, restaurant.getClosingTime());
        values.put(COLUMN_DELIVERY_FEE, restaurant.getDeliveryFee());
        values.put(COLUMN_MIN_ORDER, restaurant.getMinOrder());
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int result = db.update(TABLE_RESTAURANTS, values,
                COLUMN_RESTAURANT_ID + " = ?",
                new String[]{restaurant.getId()});

        db.close();
        return result > 0;
    }

    public boolean deleteRestaurant(String restaurantId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_RESTAURANTS,
                COLUMN_RESTAURANT_ID + " = ?",
                new String[]{restaurantId});
        db.close();
        return result > 0;
    }

    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_USER_ID},
                COLUMN_USERNAME + " = ?",
                new String[]{username},
                null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }


    // Método para buscar pedidos por status
    public List<Order> getOrdersByStatus(String status) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_STATUS_ORDER + " = ?",
                new String[]{status},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    // Método para buscar pedidos por entregador
    public List<Order> getOrdersByDeliveryPerson(String deliveryPersonId) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_ENTREGADOR_ID + " = ?",
                new String[]{deliveryPersonId},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    // Método para buscar pedidos por entregador e status
    public List<Order> getOrdersByDeliveryPersonAndStatus(String deliveryPersonId, String status) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_ENTREGADOR_ID + " = ? AND " + COLUMN_STATUS_ORDER + " = ?",
                new String[]{deliveryPersonId, status},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }
    public boolean updateOrderDeliveryPerson(String orderId, String deliveryPersonId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("entregador_id", deliveryPersonId);
        values.put("status", newStatus);

        int rowsAffected = db.update("orders", values, "id = ?", new String[]{orderId});
        return rowsAffected > 0;
    }

    public boolean updateOrderStatus(String orderId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("status", newStatus);

        int rowsAffected = db.update("orders", values, "id = ?", new String[]{orderId});
        return rowsAffected > 0;
    }
}


// ========== OPERAÇÕES CRUD PARA MENU ITEMS ==========

public boolean addMenuItem(MenuItem menuItem) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_MENU_ITEM_ID, menuItem.getId());
    values.put(COLUMN_MENU_RESTAURANT_ID, menuItem.getRestauranteId());
    values.put(COLUMN_MENU_NOME, menuItem.getNome());
    values.put(COLUMN_MENU_DESCRICAO, menuItem.getDescricao());
    values.put(COLUMN_MENU_PRECO, menuItem.getPreco());
    values.put(COLUMN_MENU_CATEGORIA, menuItem.getCategoria());
    values.put(COLUMN_MENU_DISPONIVEL, menuItem.isDisponivel() ? 1 : 0);
    values.put(COLUMN_MENU_IMAGEM, menuItem.getImagem());
    values.put(COLUMN_MENU_TEMPO_PREPARO, menuItem.getTempoPreparo());

    // Converta a lista para string JSON
    if (menuItem.getIngredientes() != null) {
        String ingredientesJson = new Gson().toJson(menuItem.getIngredientes());
        values.put(COLUMN_MENU_INGREDIENTES, ingredientesJson);
    } else {
        values.put(COLUMN_MENU_INGREDIENTES, "");
    }

    long result = db.insert(TABLE_MENU_ITEMS, null, values);
    db.close();
    return result != -1;
}

public List<MenuItem> getMenuItemsByRestaurant(String restaurantId) {
    List<MenuItem> menuItems = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query(TABLE_MENU_ITEMS,
            null,
            COLUMN_MENU_RESTAURANT_ID + " = ?",
            new String[]{restaurantId},
            null, null, COLUMN_MENU_CATEGORIA + ", " + COLUMN_MENU_NOME);

    if (cursor != null && cursor.moveToFirst()) {
        do {
            menuItems.add(cursorToMenuItem(cursor));
        } while (cursor.moveToNext());
    }

    if (cursor != null) cursor.close();
    db.close();
    return menuItems;
}

public boolean updateMenuItem(MenuItem menuItem) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_MENU_NOME, menuItem.getNome());
    values.put(COLUMN_MENU_DESCRICAO, menuItem.getDescricao());
    values.put(COLUMN_MENU_PRECO, menuItem.getPreco());
    values.put(COLUMN_MENU_CATEGORIA, menuItem.getCategoria());
    values.put(COLUMN_MENU_DISPONIVEL, menuItem.isDisponivel() ? 1 : 0);
    values.put(COLUMN_MENU_IMAGEM, menuItem.getImagem());
    values.put(COLUMN_MENU_TEMPO_PREPARO, menuItem.getTempoPreparo());

    // Converta a lista para string JSON
    if (menuItem.getIngredientes() != null) {
        String ingredientesJson = new Gson().toJson(menuItem.getIngredientes());
        values.put(COLUMN_MENU_INGREDIENTES, ingredientesJson);
    } else {
        values.put(COLUMN_MENU_INGREDIENTES, "");
    }

    values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

    int result = db.update(TABLE_MENU_ITEMS, values,
            COLUMN_MENU_ITEM_ID + " = ?",
            new String[]{menuItem.getId()});

    db.close();
    return result > 0;
}

public boolean deleteMenuItem(String menuItemId) {
    SQLiteDatabase db = this.getWritableDatabase();
    int result = db.delete(TABLE_MENU_ITEMS,
            COLUMN_MENU_ITEM_ID + " = ?",
            new String[]{menuItemId});
    db.close();
    return result > 0;
}

// ========== OPERAÇÕES CRUD PARA INVENTORY ==========

public boolean addInventoryItem(InventoryItem item) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_INVENTORY_ID, UUID.randomUUID().toString());
    values.put(COLUMN_INVENTORY_RESTAURANT_ID, item.getRestaurantId());
    values.put(COLUMN_ITEM_NOME, item.getNome());
    values.put(COLUMN_ITEM_CATEGORIA, item.getCategoria());
    values.put(COLUMN_QUANTIDADE_STOCK, item.getQuantidade());
    values.put(COLUMN_QUANTIDADE_MINIMA, item.getQuantidadeMinima());
    values.put(COLUMN_UNIDADE_MEDIDA, item.getUnidadeMedida());
    values.put(COLUMN_FORNECEDOR, item.getFornecedor());
    values.put(COLUMN_CUSTO_UNITARIO, item.getCustoUnitario());
    values.put(COLUMN_VALOR_TOTAL, item.getValorTotal());
    values.put(COLUMN_DATA_ULTIMA_REPOSICAO, System.currentTimeMillis());
    values.put(COLUMN_LOCALIZACAO, item.getLocalizacao());
    values.put(COLUMN_CODIGO_BARRAS, item.getCodigoBarras());

    long result = db.insert(TABLE_INVENTORY, null, values);
    db.close();
    return result != -1;
}

public List<InventoryItem> getInventoryByRestaurant(String restaurantId) {
    List<InventoryItem> items = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query(TABLE_INVENTORY,
            null,
            COLUMN_INVENTORY_RESTAURANT_ID + " = ?",
            new String[]{restaurantId},
            null, null, COLUMN_ITEM_NOME);

    if (cursor != null && cursor.moveToFirst()) {
        do {
            items.add(cursorToInventoryItem(cursor));
        } while (cursor.moveToNext());
    }

    if (cursor != null) cursor.close();
    db.close();
    return items;
}

public List<InventoryItem> getLowStockItems(String restaurantId) {
    List<InventoryItem> items = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    String query = "SELECT * FROM " + TABLE_INVENTORY +
            " WHERE " + COLUMN_INVENTORY_RESTAURANT_ID + " = ? AND " +
            COLUMN_QUANTIDADE_STOCK + " <= " + COLUMN_QUANTIDADE_MINIMA;

    Cursor cursor = db.rawQuery(query, new String[]{restaurantId});

    if (cursor != null && cursor.moveToFirst()) {
        do {
            items.add(cursorToInventoryItem(cursor));
        } while (cursor.moveToNext());
    }

    if (cursor != null) cursor.close();
    db.close();
    return items;
}

public boolean updateInventoryItem(InventoryItem item) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_ITEM_NOME, item.getNome());
    values.put(COLUMN_ITEM_CATEGORIA, item.getCategoria());
    values.put(COLUMN_QUANTIDADE_STOCK, item.getQuantidade());
    values.put(COLUMN_QUANTIDADE_MINIMA, item.getQuantidadeMinima());
    values.put(COLUMN_UNIDADE_MEDIDA, item.getUnidadeMedida());
    values.put(COLUMN_FORNECEDOR, item.getFornecedor());
    values.put(COLUMN_CUSTO_UNITARIO, item.getCustoUnitario());
    values.put(COLUMN_VALOR_TOTAL, item.getValorTotal());
    values.put(COLUMN_LOCALIZACAO, item.getLocalizacao());
    values.put(COLUMN_CODIGO_BARRAS, item.getCodigoBarras());
    values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

    int result = db.update(TABLE_INVENTORY, values,
            COLUMN_INVENTORY_ID + " = ?",
            new String[]{item.getId()});

    db.close();
    return result > 0;
}

public boolean deleteInventoryItem(String inventoryId) {
    SQLiteDatabase db = this.getWritableDatabase();
    int result = db.delete(TABLE_INVENTORY,
            COLUMN_INVENTORY_ID + " = ?",
            new String[]{inventoryId});
    db.close();
    return result > 0;
}

// ========== OPERAÇÕES CRUD PARA PEDIDOS ==========

public boolean addOrder(Order order) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_ORDER_ID, order.getId());
    values.put(COLUMN_CLIENTE_ID, order.getClienteId());
    values.put(COLUMN_RESTAURANTE_ID, order.getRestauranteId());
    values.put(COLUMN_ENTREGADOR_ID, order.getEntregadorId());
    values.put(COLUMN_TOTAL, order.getTotal());
    values.put(COLUMN_STATUS_ORDER, order.getStatus());
    values.put(COLUMN_TIPO_ENTREGA, order.getTipoEntrega());
    values.put(COLUMN_ENDERECO_ENTREGA, order.getEnderecoEntrega());
    values.put(COLUMN_DATA_PEDIDO, order.getDataPedido().getTime());
    values.put(COLUMN_METODO_PAGAMENTO, order.getMetodoPagamento());
    values.put(COLUMN_OBSERVACOES, order.getObservacoes());
    values.put(COLUMN_TEMPO_ESTIMADO, order.getTempoEstimado());

    long result = db.insert(TABLE_ORDERS, null, values);

    // Adicionar itens do pedido
    if (result != -1 && order.getItens() != null) {
        for (OrderItem item : order.getItens()) {
            addOrderItem(item, order.getId());
        }
    }

    db.close();
    return result != -1;
}

public Order getOrderById(String orderId) {
    SQLiteDatabase db = this.getReadableDatabase();
    Order order = null;

    Cursor cursor = db.query(TABLE_ORDERS,
            null,
            COLUMN_ORDER_ID + " = ?",
            new String[]{orderId},
            null, null, null);

    if (cursor != null && cursor.moveToFirst()) {
        order = cursorToOrder(cursor);
        cursor.close();
    }

    if (cursor != null) cursor.close();
    db.close();
    return order;
}

public List<Order> getOrdersByUser(String userId) {
    List<Order> orders = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query(TABLE_ORDERS,
            null,
            COLUMN_CLIENTE_ID + " = ?",
            new String[]{userId},
            null, null, COLUMN_DATA_PEDIDO + " DESC");

    if (cursor != null && cursor.moveToFirst()) {
        do {
            orders.add(cursorToOrder(cursor));
        } while (cursor.moveToNext());
    }

    if (cursor != null) cursor.close();
    db.close();
    return orders;
}

public List<Order> getOrdersByRestaurant(String restaurantId) {
    List<Order> orders = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query(TABLE_ORDERS,
            null,
            COLUMN_RESTAURANTE_ID + " = ?",
            new String[]{restaurantId},
            null, null, COLUMN_DATA_PEDIDO + " DESC");

    if (cursor != null && cursor.moveToFirst()) {
        do {
            orders.add(cursorToOrder(cursor));
        } while (cursor.moveToNext());
    }

    if (cursor != null) cursor.close();
    db.close();
    return orders;
}

public boolean updateOrderStatus(String orderId, String status) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_STATUS_ORDER, status);
    values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

    if (status.equals("ENTREGUE")) {
        values.put(COLUMN_DATA_ENTREGA, System.currentTimeMillis());
    }

    int result = db.update(TABLE_ORDERS, values,
            COLUMN_ORDER_ID + " = ?",
            new String[]{orderId});

    db.close();
    return result > 0;
}

// ========== MÉTODOS DE CONVERSÃO ==========

private User cursorToUser(Cursor cursor) {
    User user = new User();
    user.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ID)));
    user.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOME)));
    user.setApelido(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_APELIDO)));
    user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME)));
    user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)));
    user.setTelefone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONE)));
    user.setProvincia(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PROVINCIA)));
    user.setDistrito(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DISTRITO)));
    user.setBairro(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BAIRRO)));
    user.setDataNascimento(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATA_NASCIMENTO)));
    user.setIdade(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IDADE)));
    user.setTipoUsuario(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_USUARIO)));
    user.setCategoriaCarta(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORIA_CARTA)));
    user.setTipoViatura(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_VIATURA)));
    user.setAnosExperiencia(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ANOS_EXPERIENCIA)));
    user.setAnoInicio(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ANO_INICIO)));
    user.setFotoPerfil(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FOTO_PERFIL)));
    return user;
}

private Restaurant cursorToRestaurant(Cursor cursor) {
    Restaurant restaurant = new Restaurant();
    restaurant.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESTAURANT_ID)));
    restaurant.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESTAURANT_NAME)));
    restaurant.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
    restaurant.setAddress(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ADDRESS)));
    restaurant.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)));
    restaurant.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL_RESTAURANT)));
    restaurant.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_URL)));
    restaurant.setRating(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_RATING)));
    restaurant.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)));
    restaurant.setOpen(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_OPEN)) == 1);
    restaurant.setOpeningTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPENING_TIME)));
    restaurant.setClosingTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLOSING_TIME)));
    restaurant.setDeliveryFee(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_DELIVERY_FEE)));
    restaurant.setMinOrder(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_MIN_ORDER)));
    restaurant.setOwnerId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OWNER_ID)));
    return restaurant;
}

private MenuItem cursorToMenuItem(Cursor cursor) {
    MenuItem menuItem = new MenuItem();
    menuItem.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_ITEM_ID)));
    menuItem.setRestauranteId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_RESTAURANT_ID)));
    menuItem.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_NOME)));
    menuItem.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_DESCRICAO)));
    menuItem.setPreco(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_MENU_PRECO)));
    menuItem.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_CATEGORIA)));
    menuItem.setDisponivel(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_MENU_DISPONIVEL)) == 1);
    menuItem.setImagem(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_IMAGEM)));
    menuItem.setTempoPreparo(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_MENU_TEMPO_PREPARO)));

    // Substitua a linha original por:
    String ingredientesJson = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_INGREDIENTES));
    if (ingredientesJson != null && !ingredientesJson.isEmpty()) {
        try {
            List<String> ingredientes = new Gson().fromJson(ingredientesJson, new TypeToken<List<String>>(){}.getType());
            menuItem.setIngredientes(ingredientes);
        } catch (Exception e) {
            menuItem.setIngredientes(new ArrayList<>());
        }
    } else {
        menuItem.setIngredientes(new ArrayList<>());
    }

    return menuItem;
}

private InventoryItem cursorToInventoryItem(Cursor cursor) {
    InventoryItem item = new InventoryItem();
    item.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INVENTORY_ID)));
    item.setRestaurantId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INVENTORY_RESTAURANT_ID)));
    item.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ITEM_NOME)));
    item.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ITEM_CATEGORIA)));
    item.setQuantidade(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE_STOCK)));
    item.setQuantidadeMinima(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE_MINIMA)));
    item.setUnidadeMedida(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UNIDADE_MEDIDA)));
    item.setFornecedor(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FORNECEDOR)));
    item.setCustoUnitario(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_CUSTO_UNITARIO)));
    item.setValorTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_VALOR_TOTAL)));
    item.setLocalizacao(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCALIZACAO)));
    item.setCodigoBarras(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODIGO_BARRAS)));
    return item;
}

private Order cursorToOrder(Cursor cursor) {
    Order order = new Order();
    order.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ORDER_ID)));
    order.setClienteId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLIENTE_ID)));
    order.setRestauranteId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESTAURANTE_ID)));
    order.setEntregadorId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ENTREGADOR_ID)));
    order.setTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL)));
    order.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS_ORDER)));
    order.setTipoEntrega(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_ENTREGA)));
    order.setEnderecoEntrega(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ENDERECO_ENTREGA)));

    long dataPedidoMillis = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_DATA_PEDIDO));
    order.setDataPedido(new java.util.Date(dataPedidoMillis));

    long dataEntregaMillis = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_DATA_ENTREGA));
    if (!cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_DATA_ENTREGA))) {
        order.setDataEntrega(new java.util.Date(dataEntregaMillis));
    }

    order.setMetodoPagamento(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_METODO_PAGAMENTO)));
    order.setObservacoes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBSERVACOES)));
    order.setTempoEstimado(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TEMPO_ESTIMADO)));

    // Carregar itens do pedido
    order.setItens(getOrderItems(order.getId()));

    return order;
}

private List<OrderItem> getOrderItems(String orderId) {
    List<OrderItem> items = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query(TABLE_ORDER_ITEMS,
            null,
            COLUMN_ORDER_ID_FK + " = ?",
            new String[]{orderId},
            null, null, null);

    if (cursor != null && cursor.moveToFirst()) {
        do {
            items.add(cursorToOrderItem(cursor));
        } while (cursor.moveToNext());
    }

    if (cursor != null) cursor.close();
    db.close();
    return items;
}

private OrderItem cursorToOrderItem(Cursor cursor) {
    OrderItem item = new OrderItem();
    item.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ORDER_ITEM_ID)));
    item.setProdutoId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUTO_ID)));
    item.setProdutoNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUTO_NOME)));
    item.setQuantidade(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE)));
    item.setPrecoUnitario(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRECO_UNITARIO)));
    item.setSubtotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SUBTOTAL)));
    item.setObservacoes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBSERVACOES_ITEM)));
    return item;
}

private boolean addOrderItem(OrderItem item, String orderId) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();

    values.put(COLUMN_ORDER_ITEM_ID, item.getId());
    values.put(COLUMN_ORDER_ID_FK, orderId);
    values.put(COLUMN_PRODUTO_ID, item.getProdutoId());
    values.put(COLUMN_PRODUTO_NOME, item.getProdutoNome());
    values.put(COLUMN_QUANTIDADE, item.getQuantidade());
    values.put(COLUMN_PRECO_UNITARIO, item.getPrecoUnitario());
    values.put(COLUMN_SUBTOTAL, item.getSubtotal());
    values.put(COLUMN_OBSERVACOES_ITEM, item.getObservacoes());

    long result = db.insert(TABLE_ORDER_ITEMS, null, values);
    db.close();
    return result != -1;
}

// ========== MÉTODOS DE ESTATÍSTICAS ==========

public int getUsersCount() {
    return getCount(TABLE_USERS);
}

public int getRestaurantsCount() {
    return getCount(TABLE_RESTAURANTS);
}

public int getUserOrdersCount(String userId) {
    SQLiteDatabase db = this.getReadableDatabase();
    Cursor cursor = db.rawQuery(
            "SELECT COUNT(*) FROM " + TABLE_ORDERS + " WHERE " + COLUMN_CLIENTE_ID + " = ?",
            new String[]{userId}
    );

    int count = 0;
    if (cursor != null && cursor.moveToFirst()) {
        count = cursor.getInt(0);
        cursor.close();
    }

    db.close();
    return count;
}

public double getTotalRevenue(String restaurantId) {
    SQLiteDatabase db = this.getReadableDatabase();
    Cursor cursor = db.rawQuery(
            "SELECT SUM(" + COLUMN_TOTAL + ") FROM " + TABLE_ORDERS +
                    " WHERE " + COLUMN_RESTAURANTE_ID + " = ? AND " + COLUMN_STATUS_ORDER + " = 'ENTREGUE'",
            new String[]{restaurantId}
    );

    double revenue = 0;
    if (cursor != null && cursor.moveToFirst()) {
        revenue = cursor.getDouble(0);
        cursor.close();
    }

    db.close();
    return revenue;
}

public int getPendingOrdersCount(String restaurantId) {
    SQLiteDatabase db = this.getReadableDatabase();
    Cursor cursor = db.rawQuery(
            "SELECT COUNT(*) FROM " + TABLE_ORDERS +
                    " WHERE " + COLUMN_RESTAURANTE_ID + " = ? AND " + COLUMN_STATUS_ORDER + " IN ('PENDENTE', 'CONFIRMADO', 'PREPARANDO')",
            new String[]{restaurantId}
    );

    int count = 0;
    if (cursor != null && cursor.moveToFirst()) {
        count = cursor.getInt(0);
        cursor.close();
    }

    db.close();
    return count;
}

private int getCount(String tableName) {
    SQLiteDatabase db = this.getReadableDatabase();
    Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + tableName, null);
    int count = 0;

    if (cursor != null && cursor.moveToFirst()) {
        count = cursor.getInt(0);
        cursor.close();
    }

    db.close();
    return count;
}

// ========== DADOS INICIAIS ==========

private void insertInitialData(SQLiteDatabase db) {
    // Inserir categorias
    insertCategories(db);

    // Inserir usuários de exemplo
    insertSampleUsers(db);

    // Inserir restaurantes de exemplo
    insertSampleRestaurants(db);
}

private void insertCategories(SQLiteDatabase db) {
    String[] categories = {
            "Moçambicana", "Portuguesa", "Italiana", "Chinesa", "Indiana",
            "Fast Food", "Vegetariana", "Frutos do Mar", "Churrasco", "Sobremesas"
    };

    for (String category : categories) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_CATEGORY_ID, UUID.randomUUID().toString());
        values.put(COLUMN_CATEGORY_NAME, category);
        values.put(COLUMN_CATEGORY_DESCRIPTION, "Pratos típicos de " + category);
        db.insert(TABLE_CATEGORIES, null, values);
    }
}

private void insertSampleUsers(SQLiteDatabase db) {
    // Admin
    ContentValues admin = new ContentValues();
    admin.put(COLUMN_USER_ID, "admin_001");
    admin.put(COLUMN_NOME, "Administrador");
    admin.put(COLUMN_APELIDO, "Sistema");
    admin.put(COLUMN_USERNAME, "admin");
    admin.put(COLUMN_EMAIL, "admin@xhalunga.com");
    admin.put(COLUMN_PASSWORD, "admin123");
    admin.put(COLUMN_TELEFONE, "+258841234567");
    admin.put(COLUMN_TIPO_USUARIO, "admin");
    db.insert(TABLE_USERS, null, admin);

    // Cliente
    ContentValues cliente = new ContentValues();
    cliente.put(COLUMN_USER_ID, "cliente_001");
    cliente.put(COLUMN_NOME, "João");
    cliente.put(COLUMN_APELIDO, "Silva");
    cliente.put(COLUMN_USERNAME, "joao");
    cliente.put(COLUMN_EMAIL, "joao@email.com");
    cliente.put(COLUMN_PASSWORD, "123456");
    cliente.put(COLUMN_TELEFONE, "+258845551234");
    cliente.put(COLUMN_PROVINCIA, "Maputo Cidade");
    cliente.put(COLUMN_DISTRITO, "KaMpfumo");
    cliente.put(COLUMN_BAIRRO, "Central");
    cliente.put(COLUMN_TIPO_USUARIO, "cliente");
    db.insert(TABLE_USERS, null, cliente);

    // Entregador
    ContentValues entregador = new ContentValues();
    entregador.put(COLUMN_USER_ID, "entregador_001");
    entregador.put(COLUMN_NOME, "Carlos");
    entregador.put(COLUMN_APELIDO, "Matsinhe");
    entregador.put(COLUMN_USERNAME, "carlos");
    entregador.put(COLUMN_EMAIL, "carlos@email.com");
    entregador.put(COLUMN_PASSWORD, "123456");
    entregador.put(COLUMN_TELEFONE, "+258846661234");
    entregador.put(COLUMN_TIPO_USUARIO, "delivery");
    entregador.put(COLUMN_CATEGORIA_CARTA, "A");
    entregador.put(COLUMN_TIPO_VIATURA, "Moto");
    entregador.put(COLUMN_ANOS_EXPERIENCIA, 3);
    db.insert(TABLE_USERS, null, entregador);
}

private void insertSampleRestaurants(SQLiteDatabase db) {
    // Restaurante 1 - Comida Moçambicana
    ContentValues rest1 = new ContentValues();
    rest1.put(COLUMN_RESTAURANT_ID, "rest_001");
    rest1.put(COLUMN_RESTAURANT_NAME, "Sabores de Moçambique");
    rest1.put(COLUMN_DESCRIPTION, "Autêntica comida moçambicana com os melhores ingredientes");
    rest1.put(COLUMN_ADDRESS, "Av. 25 de Setembro, Maputo");
    rest1.put(COLUMN_PHONE, "+25821456789");
    rest1.put(COLUMN_EMAIL_RESTAURANT, "contato@sabores.co.mz");
    rest1.put(COLUMN_RATING, 4.5);
    rest1.put(COLUMN_CATEGORY, "Moçambicana");
    rest1.put(COLUMN_IS_OPEN, 1);
    rest1.put(COLUMN_OPENING_TIME, "10:00");
    rest1.put(COLUMN_CLOSING_TIME, "22:00");
    rest1.put(COLUMN_DELIVERY_FEE, 150.0);
    rest1.put(COLUMN_MIN_ORDER, 500.0);
    rest1.put(COLUMN_OWNER_ID, "admin_001");
    db.insert(TABLE_RESTAURANTS, null, rest1);

    // Restaurante 2 - Comida Italiana
    ContentValues rest2 = new ContentValues();
    rest2.put(COLUMN_RESTAURANT_ID, "rest_002");
    rest2.put(COLUMN_RESTAURANT_NAME, "Pizza Napoli");
    rest2.put(COLUMN_DESCRIPTION, "Pizzas autênticas no forno a lenha");
    rest2.put(COLUMN_ADDRESS, "Baixa da Cidade, Maputo");
    rest2.put(COLUMN_PHONE, "+25821456790");
    rest2.put(COLUMN_EMAIL_RESTAURANT, "info@pizzanapoli.co.mz");
    rest2.put(COLUMN_RATING, 4.2);
    rest2.put(COLUMN_CATEGORY, "Italiana");
    rest2.put(COLUMN_IS_OPEN, 1);
    rest2.put(COLUMN_OPENING_TIME, "11:00");
    rest2.put(COLUMN_CLOSING_TIME, "23:00");
    rest2.put(COLUMN_DELIVERY_FEE, 120.0);
    rest2.put(COLUMN_MIN_ORDER, 400.0);
    rest2.put(COLUMN_OWNER_ID, "admin_001");
    db.insert(TABLE_RESTAURANTS, null, rest2);

    // Inserir itens do menu para os restaurantes
    insertSampleMenuItems(db);
}

private void insertSampleMenuItems(SQLiteDatabase db) {
    // Itens para Sabores de Moçambique
    insertMenuItem(db, "rest_001", "Matapa com Camarão", "Matapa tradicional com camarões frescos", 650.0, "Pratos Principais", 25, "Arroz, folhas de mandioca, camarão, leite de coco");
    insertMenuItem(db, "rest_001", "Frango à Zambeziana", "Frango grelhado com molho de amendoim", 550.0, "Pratos Principais", 20, "Frango, amendoim, cebola, alho");
    insertMenuItem(db, "rest_001", "Caril de Caranguejo", "Caranguejo fresco no caril de coco", 750.0, "Frutos do Mar", 30, "Caranguejo, coco, especiarias");
    insertMenuItem(db, "rest_001", "Coca-Cola", "Refrigerante 330ml", 80.0, "Bebidas", 2, "");

    // Itens para Pizza Napoli
    insertMenuItem(db, "rest_002", "Pizza Margherita", "Molho de tomate, mozzarella e manjericão", 450.0, "Pizzas", 15, "Massa, molho de tomate, mozzarella, manjericão");
    insertMenuItem(db, "rest_002", "Pizza Calabresa", "Calabresa, cebola e azeitonas", 550.0, "Pizzas", 15, "Massa, calabresa, cebola, azeitonas");
    insertMenuItem(db, "rest_002", "Lasagna Bolonhesa", "Lasagna tradicional com carne moída", 480.0, "Massas", 20, "Massa, carne moída, molho bechamel, queijo");
    insertMenuItem(db, "rest_002", "Água Mineral", "Água 500ml", 50.0, "Bebidas", 1, "");
}

private void insertMenuItem(SQLiteDatabase db, String restaurantId, String nome, String descricao, double preco, String categoria, int tempoPreparo, String ingredientes) {
    ContentValues values = new ContentValues();
    values.put(COLUMN_MENU_ITEM_ID, UUID.randomUUID().toString());
    values.put(COLUMN_MENU_RESTAURANT_ID, restaurantId);
    values.put(COLUMN_MENU_NOME, nome);
    values.put(COLUMN_MENU_DESCRICAO, descricao);
    values.put(COLUMN_MENU_PRECO, preco);
    values.put(COLUMN_MENU_CATEGORIA, categoria);
    values.put(COLUMN_MENU_TEMPO_PREPARO, tempoPreparo);

    // Converter string de ingredientes para lista JSON
    if (ingredientes != null && !ingredientes.isEmpty()) {
        List<String> ingredientesList = new ArrayList<>();
        String[] ingredientesArray = ingredientes.split(", ");
        for (String ingrediente : ingredientesArray) {
            ingredientesList.add(ingrediente.trim());
        }
        String ingredientesJson = new Gson().toJson(ingredientesList);
        values.put(COLUMN_MENU_INGREDIENTES, ingredientesJson);
    } else {
        values.put(COLUMN_MENU_INGREDIENTES, "");
    }

    db.insert(TABLE_MENU_ITEMS, null, values);
}
}
public boolean updateOrderDeliveryPerson(String orderId, String deliveryPersonId, String newStatus) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();
    values.put("entregador_id", deliveryPersonId);
    values.put("status", newStatus);

    int rowsAffected = db.update("orders", values, "id = ?", new String[]{orderId});
    return rowsAffected > 0;
}

public boolean updateOrderStatus(String orderId, String newStatus) {
    SQLiteDatabase db = this.getWritableDatabase();
    ContentValues values = new ContentValues();
    values.put("status", newStatus);

    int rowsAffected = db.update("orders", values, "id = ?", new String[]{orderId});
    return rowsAffected > 0;
}

// Método para obter pedidos por entregador
public List<Order> getOrdersByDeliveryPerson(String deliveryPersonId) {
    List<Order> orders = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query("orders",
            null,
            "entregador_id = ?",
            new String[]{deliveryPersonId},
            null, null, "data_criacao DESC");

    if (cursor != null) {
        while (cursor.moveToNext()) {
            Order order = cursorToOrder(cursor);
            orders.add(order);
        }
        cursor.close();
    }
    return orders;
}

// Método para obter pedidos por status
public List<Order> getOrdersByStatus(String status) {
    List<Order> orders = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query("orders",
            null,
            "status = ?",
            new String[]{status},
            null, null, "data_criacao DESC");

    if (cursor != null) {
        while (cursor.moveToNext()) {
            Order order = cursorToOrder(cursor);
            orders.add(order);
        }
        cursor.close();
    }
    return orders;
}

// Método para obter pedidos por entregador e status
public List<Order> getOrdersByDeliveryPersonAndStatus(String deliveryPersonId, String status) {
    List<Order> orders = new ArrayList<>();
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = db.query("orders",
            null,
            "entregador_id = ? AND status = ?",
            new String[]{deliveryPersonId, status},
            null, null, "data_criacao DESC");

    if (cursor != null) {
        while (cursor.moveToNext()) {
            Order order = cursorToOrder(cursor);
            orders.add(order);
        }
        cursor.close();
    }
    return orders;
}

// Método auxiliar para converter Cursor para Order
private Order cursorToOrder(Cursor cursor) {
    Order order = new Order();
    order.setId(cursor.getString(cursor.getColumnIndexOrThrow("id")));
    order.setClienteId(cursor.getString(cursor.getColumnIndexOrThrow("cliente_id")));
    order.setRestauranteId(cursor.getString(cursor.getColumnIndexOrThrow("restaurante_id")));
    order.setEntregadorId(cursor.getString(cursor.getColumnIndexOrThrow("entregador_id")));
    order.setStatus(cursor.getString(cursor.getColumnIndexOrThrow("status")));
    order.setTotal(cursor.getDouble(cursor.getColumnIndexOrThrow("total")));
    order.setEnderecoEntrega(cursor.getString(cursor.getColumnIndexOrThrow("endereco_entrega")));
    order.setDataCriacao(cursor.getString(cursor.getColumnIndexOrThrow("data_criacao")));
    return order;
}
}

 */

package com.dombo.xhalungaapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.dombo.xhalungaapp.models.*;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DatabaseHelper extends SQLiteOpenHelper {

    // ========== CONSTANTES DO BANCO DE DADOS ==========
    private static final String DATABASE_NAME = "XhalungaApp.db";
    private static final int DATABASE_VERSION = 3;

    // ========== NOMES DAS TABELAS ==========
    private static final String TABLE_USERS = "users";
    private static final String TABLE_RESTAURANTS = "restaurants";
    private static final String TABLE_MENU_ITEMS = "menu_items";
    private static final String TABLE_ORDERS = "orders";
    private static final String TABLE_ORDER_ITEMS = "order_items";
    private static final String TABLE_INVENTORY = "inventory";
    private static final String TABLE_PAYMENTS = "payments";
    private static final String TABLE_REVIEWS = "reviews";
    private static final String TABLE_CATEGORIES = "categories";
    private static final String TABLE_FAVORITES = "favorites";

    // ========== COLUNAS COMUNS ==========
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_CREATED_AT = "created_at";
    private static final String COLUMN_UPDATED_AT = "updated_at";

    // ========== COLUNAS DA TABELA USERS ==========
    private static final String COLUMN_USER_ID = "user_id";
    private static final String COLUMN_NOME = "nome";
    private static final String COLUMN_APELIDO = "apelido";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_TELEFONE = "telefone";
    private static final String COLUMN_PROVINCIA = "provincia";
    private static final String COLUMN_DISTRITO = "distrito";
    private static final String COLUMN_BAIRRO = "bairro";
    private static final String COLUMN_DATA_NASCIMENTO = "data_nascimento";
    private static final String COLUMN_IDADE = "idade";
    private static final String COLUMN_TIPO_USUARIO = "tipo_usuario";
    private static final String COLUMN_CATEGORIA_CARTA = "categoria_carta";
    private static final String COLUMN_TIPO_VIATURA = "tipo_viatura";
    private static final String COLUMN_ANOS_EXPERIENCIA = "anos_experiencia";
    private static final String COLUMN_ANO_INICIO = "ano_inicio";
    private static final String COLUMN_FOTO_PERFIL = "foto_perfil";
    private static final String COLUMN_STATUS = "status";

    // ========== COLUNAS DA TABELA RESTAURANTS ==========
    private static final String COLUMN_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_RESTAURANT_NAME = "name";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_ADDRESS = "address";
    private static final String COLUMN_PHONE = "phone";
    private static final String COLUMN_EMAIL_RESTAURANT = "email";
    private static final String COLUMN_IMAGE_URL = "image_url";
    private static final String COLUMN_RATING = "rating";
    private static final String COLUMN_CATEGORY = "category";
    private static final String COLUMN_IS_OPEN = "is_open";
    private static final String COLUMN_OPENING_TIME = "opening_time";
    private static final String COLUMN_CLOSING_TIME = "closing_time";
    private static final String COLUMN_DELIVERY_FEE = "delivery_fee";
    private static final String COLUMN_MIN_ORDER = "min_order";
    private static final String COLUMN_OWNER_ID = "owner_id";

    // ========== COLUNAS DA TABELA MENU_ITEMS ==========
    private static final String COLUMN_MENU_ITEM_ID = "menu_item_id";
    private static final String COLUMN_MENU_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_MENU_NOME = "nome";
    private static final String COLUMN_MENU_DESCRICAO = "descricao";
    private static final String COLUMN_MENU_PRECO = "preco";
    private static final String COLUMN_MENU_CATEGORIA = "categoria";
    private static final String COLUMN_MENU_DISPONIVEL = "disponivel";
    private static final String COLUMN_MENU_IMAGEM = "imagem";
    private static final String COLUMN_MENU_TEMPO_PREPARO = "tempo_preparo";
    private static final String COLUMN_MENU_INGREDIENTES = "ingredientes";

    // ========== COLUNAS DA TABELA ORDERS ==========
    private static final String COLUMN_ORDER_ID = "order_id";
    private static final String COLUMN_CLIENTE_ID = "cliente_id";
    private static final String COLUMN_RESTAURANTE_ID = "restaurante_id";
    private static final String COLUMN_ENTREGADOR_ID = "entregador_id";
    private static final String COLUMN_TOTAL = "total";
    private static final String COLUMN_STATUS_ORDER = "status";
    private static final String COLUMN_TIPO_ENTREGA = "tipo_entrega";
    private static final String COLUMN_ENDERECO_ENTREGA = "endereco_entrega";
    private static final String COLUMN_DATA_PEDIDO = "data_pedido";
    private static final String COLUMN_DATA_ENTREGA = "data_entrega";
    private static final String COLUMN_METODO_PAGAMENTO = "metodo_pagamento";
    private static final String COLUMN_OBSERVACOES = "observacoes";
    private static final String COLUMN_TEMPO_ESTIMADO = "tempo_estimado";

    // ========== COLUNAS DA TABELA ORDER_ITEMS ==========
    private static final String COLUMN_ORDER_ITEM_ID = "order_item_id";
    private static final String COLUMN_ORDER_ID_FK = "order_id_fk";
    private static final String COLUMN_PRODUTO_ID = "produto_id";
    private static final String COLUMN_PRODUTO_NOME = "produto_nome";
    private static final String COLUMN_QUANTIDADE = "quantidade";
    private static final String COLUMN_PRECO_UNITARIO = "preco_unitario";
    private static final String COLUMN_SUBTOTAL = "subtotal";
    private static final String COLUMN_OBSERVACOES_ITEM = "observacoes_item";

    // ========== COLUNAS DA TABELA INVENTORY ==========
    private static final String COLUMN_INVENTORY_ID = "inventory_id";
    private static final String COLUMN_INVENTORY_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_ITEM_NOME = "item_nome";
    private static final String COLUMN_ITEM_CATEGORIA = "item_categoria";
    private static final String COLUMN_QUANTIDADE_STOCK = "quantidade_stock";
    private static final String COLUMN_QUANTIDADE_MINIMA = "quantidade_minima";
    private static final String COLUMN_UNIDADE_MEDIDA = "unidade_medida";
    private static final String COLUMN_FORNECEDOR = "fornecedor";
    private static final String COLUMN_CUSTO_UNITARIO = "custo_unitario";
    private static final String COLUMN_VALOR_TOTAL = "valor_total";
    private static final String COLUMN_DATA_ULTIMA_REPOSICAO = "data_ultima_reposicao";
    private static final String COLUMN_LOCALIZACAO = "localizacao";
    private static final String COLUMN_CODIGO_BARRAS = "codigo_barras";

    // ========== COLUNAS DA TABELA PAYMENTS ==========
    private static final String COLUMN_PAYMENT_ID = "payment_id";
    private static final String COLUMN_PAYMENT_ORDER_ID = "order_id";
    private static final String COLUMN_PAYMENT_METHOD = "payment_method";
    private static final String COLUMN_AMOUNT = "amount";
    private static final String COLUMN_TRANSACTION_ID = "transaction_id";
    private static final String COLUMN_PAYMENT_STATUS = "payment_status";
    private static final String COLUMN_PAYMENT_DATE = "payment_date";

    // ========== COLUNAS DA TABELA REVIEWS ==========
    private static final String COLUMN_REVIEW_ID = "review_id";
    private static final String COLUMN_REVIEW_RESTAURANT_ID = "restaurant_id";
    private static final String COLUMN_REVIEW_USER_ID = "user_id";
    private static final String COLUMN_RATING_REVIEW = "rating";
    private static final String COLUMN_COMMENT = "comment";
    private static final String COLUMN_REVIEW_DATE = "review_date";

    // ========== COLUNAS DA TABELA CATEGORIES ==========
    private static final String COLUMN_CATEGORY_ID = "category_id";
    private static final String COLUMN_CATEGORY_NAME = "category_name";
    private static final String COLUMN_CATEGORY_DESCRIPTION = "category_description";
    private static final String COLUMN_CATEGORY_IMAGE = "category_image";

    // ========== COLUNAS DA TABELA FAVORITES ==========
    private static final String COLUMN_FAVORITE_ID = "favorite_id";
    private static final String COLUMN_FAVORITE_USER_ID = "user_id";
    private static final String COLUMN_FAVORITE_RESTAURANT_ID = "restaurant_id";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        createUsersTable(db);
        createRestaurantsTable(db);
        createMenuItemsTable(db);
        createOrdersTable(db);
        createOrderItemsTable(db);
        createInventoryTable(db);
        createPaymentsTable(db);
        createReviewsTable(db);
        createCategoriesTable(db);
        createFavoritesTable(db);

        insertInitialData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FAVORITES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REVIEWS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PAYMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MENU_ITEMS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESTAURANTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // ========== CRIAÇÃO DE TABELAS ==========

    private void createUsersTable(SQLiteDatabase db) {
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_USER_ID + " TEXT PRIMARY KEY,"
                + COLUMN_NOME + " TEXT NOT NULL,"
                + COLUMN_APELIDO + " TEXT NOT NULL,"
                + COLUMN_USERNAME + " TEXT UNIQUE NOT NULL,"
                + COLUMN_EMAIL + " TEXT,"
                + COLUMN_PASSWORD + " TEXT NOT NULL,"
                + COLUMN_TELEFONE + " TEXT,"
                + COLUMN_PROVINCIA + " TEXT,"
                + COLUMN_DISTRITO + " TEXT,"
                + COLUMN_BAIRRO + " TEXT,"
                + COLUMN_DATA_NASCIMENTO + " TEXT,"
                + COLUMN_IDADE + " INTEGER,"
                + COLUMN_TIPO_USUARIO + " TEXT NOT NULL,"
                + COLUMN_CATEGORIA_CARTA + " TEXT,"
                + COLUMN_TIPO_VIATURA + " TEXT,"
                + COLUMN_ANOS_EXPERIENCIA + " INTEGER,"
                + COLUMN_ANO_INICIO + " INTEGER,"
                + COLUMN_FOTO_PERFIL + " TEXT,"
                + COLUMN_STATUS + " INTEGER DEFAULT 1,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";
        db.execSQL(CREATE_USERS_TABLE);
    }

    private void createRestaurantsTable(SQLiteDatabase db) {
        String CREATE_RESTAURANTS_TABLE = "CREATE TABLE " + TABLE_RESTAURANTS + "("
                + COLUMN_RESTAURANT_ID + " TEXT PRIMARY KEY,"
                + COLUMN_RESTAURANT_NAME + " TEXT NOT NULL,"
                + COLUMN_DESCRIPTION + " TEXT,"
                + COLUMN_ADDRESS + " TEXT,"
                + COLUMN_PHONE + " TEXT,"
                + COLUMN_EMAIL_RESTAURANT + " TEXT,"
                + COLUMN_IMAGE_URL + " TEXT,"
                + COLUMN_RATING + " REAL DEFAULT 0.0,"
                + COLUMN_CATEGORY + " TEXT,"
                + COLUMN_IS_OPEN + " INTEGER DEFAULT 1,"
                + COLUMN_OPENING_TIME + " TEXT,"
                + COLUMN_CLOSING_TIME + " TEXT,"
                + COLUMN_DELIVERY_FEE + " REAL DEFAULT 0.0,"
                + COLUMN_MIN_ORDER + " REAL DEFAULT 0.0,"
                + COLUMN_OWNER_ID + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_OWNER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ")" + ")";
        db.execSQL(CREATE_RESTAURANTS_TABLE);
    }

    private void createMenuItemsTable(SQLiteDatabase db) {
        String CREATE_MENU_ITEMS_TABLE = "CREATE TABLE " + TABLE_MENU_ITEMS + "("
                + COLUMN_MENU_ITEM_ID + " TEXT PRIMARY KEY,"
                + COLUMN_MENU_RESTAURANT_ID + " TEXT,"
                + COLUMN_MENU_NOME + " TEXT NOT NULL,"
                + COLUMN_MENU_DESCRICAO + " TEXT,"
                + COLUMN_MENU_PRECO + " REAL NOT NULL,"
                + COLUMN_MENU_CATEGORIA + " TEXT,"
                + COLUMN_MENU_DISPONIVEL + " INTEGER DEFAULT 1,"
                + COLUMN_MENU_IMAGEM + " TEXT,"
                + COLUMN_MENU_TEMPO_PREPARO + " INTEGER DEFAULT 15,"
                + COLUMN_MENU_INGREDIENTES + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_MENU_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + ")" + ")";
        db.execSQL(CREATE_MENU_ITEMS_TABLE);
    }

    private void createOrdersTable(SQLiteDatabase db) {
        String CREATE_ORDERS_TABLE = "CREATE TABLE " + TABLE_ORDERS + "("
                + COLUMN_ORDER_ID + " TEXT PRIMARY KEY,"
                + COLUMN_CLIENTE_ID + " TEXT,"
                + COLUMN_RESTAURANTE_ID + " TEXT,"
                + COLUMN_ENTREGADOR_ID + " TEXT,"
                + COLUMN_TOTAL + " REAL,"
                + COLUMN_STATUS_ORDER + " TEXT,"
                + COLUMN_TIPO_ENTREGA + " TEXT,"
                + COLUMN_ENDERECO_ENTREGA + " TEXT,"
                + COLUMN_DATA_PEDIDO + " INTEGER,"
                + COLUMN_DATA_ENTREGA + " INTEGER,"
                + COLUMN_METODO_PAGAMENTO + " TEXT,"
                + COLUMN_OBSERVACOES + " TEXT,"
                + COLUMN_TEMPO_ESTIMADO + " INTEGER,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_CLIENTE_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + "),"
                + "FOREIGN KEY(" + COLUMN_RESTAURANTE_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + "),"
                + "FOREIGN KEY(" + COLUMN_ENTREGADOR_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ")" + ")";
        db.execSQL(CREATE_ORDERS_TABLE);
    }

    private void createOrderItemsTable(SQLiteDatabase db) {
        String CREATE_ORDER_ITEMS_TABLE = "CREATE TABLE " + TABLE_ORDER_ITEMS + "("
                + COLUMN_ORDER_ITEM_ID + " TEXT PRIMARY KEY,"
                + COLUMN_ORDER_ID_FK + " TEXT,"
                + COLUMN_PRODUTO_ID + " TEXT,"
                + COLUMN_PRODUTO_NOME + " TEXT,"
                + COLUMN_QUANTIDADE + " INTEGER,"
                + COLUMN_PRECO_UNITARIO + " REAL,"
                + COLUMN_SUBTOTAL + " REAL,"
                + COLUMN_OBSERVACOES_ITEM + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_ORDER_ID_FK + ") REFERENCES " + TABLE_ORDERS + "(" + COLUMN_ORDER_ID + ")" + ")";
        db.execSQL(CREATE_ORDER_ITEMS_TABLE);
    }

    private void createInventoryTable(SQLiteDatabase db) {
        String CREATE_INVENTORY_TABLE = "CREATE TABLE " + TABLE_INVENTORY + "("
                + COLUMN_INVENTORY_ID + " TEXT PRIMARY KEY,"
                + COLUMN_INVENTORY_RESTAURANT_ID + " TEXT,"
                + COLUMN_ITEM_NOME + " TEXT NOT NULL,"
                + COLUMN_ITEM_CATEGORIA + " TEXT,"
                + COLUMN_QUANTIDADE_STOCK + " INTEGER,"
                + COLUMN_QUANTIDADE_MINIMA + " INTEGER,"
                + COLUMN_UNIDADE_MEDIDA + " TEXT,"
                + COLUMN_FORNECEDOR + " TEXT,"
                + COLUMN_CUSTO_UNITARIO + " REAL,"
                + COLUMN_VALOR_TOTAL + " REAL,"
                + COLUMN_DATA_ULTIMA_REPOSICAO + " INTEGER,"
                + COLUMN_LOCALIZACAO + " TEXT,"
                + COLUMN_CODIGO_BARRAS + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + COLUMN_UPDATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_INVENTORY_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + ")" + ")";
        db.execSQL(CREATE_INVENTORY_TABLE);
    }

    private void createPaymentsTable(SQLiteDatabase db) {
        String CREATE_PAYMENTS_TABLE = "CREATE TABLE " + TABLE_PAYMENTS + "("
                + COLUMN_PAYMENT_ID + " TEXT PRIMARY KEY,"
                + COLUMN_PAYMENT_ORDER_ID + " TEXT,"
                + COLUMN_PAYMENT_METHOD + " TEXT,"
                + COLUMN_AMOUNT + " REAL,"
                + COLUMN_TRANSACTION_ID + " TEXT,"
                + COLUMN_PAYMENT_STATUS + " TEXT,"
                + COLUMN_PAYMENT_DATE + " INTEGER,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_PAYMENT_ORDER_ID + ") REFERENCES " + TABLE_ORDERS + "(" + COLUMN_ORDER_ID + ")" + ")";
        db.execSQL(CREATE_PAYMENTS_TABLE);
    }

    private void createReviewsTable(SQLiteDatabase db) {
        String CREATE_REVIEWS_TABLE = "CREATE TABLE " + TABLE_REVIEWS + "("
                + COLUMN_REVIEW_ID + " TEXT PRIMARY KEY,"
                + COLUMN_REVIEW_RESTAURANT_ID + " TEXT,"
                + COLUMN_REVIEW_USER_ID + " TEXT,"
                + COLUMN_RATING_REVIEW + " REAL,"
                + COLUMN_COMMENT + " TEXT,"
                + COLUMN_REVIEW_DATE + " INTEGER,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_REVIEW_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + "),"
                + "FOREIGN KEY(" + COLUMN_REVIEW_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + ")" + ")";
        db.execSQL(CREATE_REVIEWS_TABLE);
    }

    private void createCategoriesTable(SQLiteDatabase db) {
        String CREATE_CATEGORIES_TABLE = "CREATE TABLE " + TABLE_CATEGORIES + "("
                + COLUMN_CATEGORY_ID + " TEXT PRIMARY KEY,"
                + COLUMN_CATEGORY_NAME + " TEXT NOT NULL,"
                + COLUMN_CATEGORY_DESCRIPTION + " TEXT,"
                + COLUMN_CATEGORY_IMAGE + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP" + ")";
        db.execSQL(CREATE_CATEGORIES_TABLE);
    }

    private void createFavoritesTable(SQLiteDatabase db) {
        String CREATE_FAVORITES_TABLE = "CREATE TABLE " + TABLE_FAVORITES + "("
                + COLUMN_FAVORITE_ID + " TEXT PRIMARY KEY,"
                + COLUMN_FAVORITE_USER_ID + " TEXT,"
                + COLUMN_FAVORITE_RESTAURANT_ID + " TEXT,"
                + COLUMN_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP,"
                + "FOREIGN KEY(" + COLUMN_FAVORITE_USER_ID + ") REFERENCES " + TABLE_USERS + "(" + COLUMN_USER_ID + "),"
                + "FOREIGN KEY(" + COLUMN_FAVORITE_RESTAURANT_ID + ") REFERENCES " + TABLE_RESTAURANTS + "(" + COLUMN_RESTAURANT_ID + ")" + ")";
        db.execSQL(CREATE_FAVORITES_TABLE);
    }

    // ========== OPERAÇÕES CRUD PARA USUÁRIOS ==========

    public boolean addUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_USER_ID, user.getId());
        values.put(COLUMN_NOME, user.getNome());
        values.put(COLUMN_APELIDO, user.getApelido());
        values.put(COLUMN_USERNAME, user.getUsername());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_PASSWORD, user.getPassword());
        values.put(COLUMN_TELEFONE, user.getTelefone());
        values.put(COLUMN_PROVINCIA, user.getProvincia());
        values.put(COLUMN_DISTRITO, user.getDistrito());
        values.put(COLUMN_BAIRRO, user.getBairro());
        values.put(COLUMN_DATA_NASCIMENTO, user.getDataNascimento());
        values.put(COLUMN_IDADE, user.getIdade());
        values.put(COLUMN_TIPO_USUARIO, user.getTipoUsuario());
        values.put(COLUMN_CATEGORIA_CARTA, user.getCategoriaCarta());
        values.put(COLUMN_TIPO_VIATURA, user.getTipoViatura());
        values.put(COLUMN_ANOS_EXPERIENCIA, user.getAnosExperiencia());
        values.put(COLUMN_ANO_INICIO, user.getAnoInicio());
        values.put(COLUMN_FOTO_PERFIL, user.getFotoPerfil());

        long result = db.insert(TABLE_USERS, null, values);
        db.close();
        return result != -1;
    }

    public User getUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        Cursor cursor = db.query(TABLE_USERS,
                null,
                COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?",
                new String[]{username, password},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            user = cursorToUser(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return user;
    }

    public User getUserById(String userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;

        Cursor cursor = db.query(TABLE_USERS,
                null,
                COLUMN_USER_ID + " = ?",
                new String[]{userId},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            user = cursorToUser(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return user;
    }

    public boolean updateUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_NOME, user.getNome());
        values.put(COLUMN_APELIDO, user.getApelido());
        values.put(COLUMN_EMAIL, user.getEmail());
        values.put(COLUMN_TELEFONE, user.getTelefone());
        values.put(COLUMN_PROVINCIA, user.getProvincia());
        values.put(COLUMN_DISTRITO, user.getDistrito());
        values.put(COLUMN_BAIRRO, user.getBairro());
        values.put(COLUMN_DATA_NASCIMENTO, user.getDataNascimento());
        values.put(COLUMN_IDADE, user.getIdade());
        values.put(COLUMN_FOTO_PERFIL, user.getFotoPerfil());
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int result = db.update(TABLE_USERS, values,
                COLUMN_USER_ID + " = ?",
                new String[]{user.getId()});

        db.close();
        return result > 0;
    }

    public boolean deleteUser(String userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_USERS,
                COLUMN_USER_ID + " = ?",
                new String[]{userId});
        db.close();
        return result > 0;
    }

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, null, null, null, null, null, COLUMN_CREATED_AT + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                users.add(cursorToUser(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return users;
    }

    public List<User> getUsersByType(String userType) {
        List<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                null,
                COLUMN_TIPO_USUARIO + " = ?",
                new String[]{userType},
                null, null, COLUMN_NOME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                users.add(cursorToUser(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return users;
    }

    public boolean checkUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS,
                new String[]{COLUMN_USER_ID},
                COLUMN_USERNAME + " = ?",
                new String[]{username},
                null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }

    // ========== OPERAÇÕES CRUD PARA RESTAURANTES ==========

    public boolean addRestaurant(Restaurant restaurant) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_RESTAURANT_ID, restaurant.getId());
        values.put(COLUMN_RESTAURANT_NAME, restaurant.getName());
        values.put(COLUMN_DESCRIPTION, restaurant.getDescription());
        values.put(COLUMN_ADDRESS, restaurant.getAddress());
        values.put(COLUMN_PHONE, restaurant.getPhone());
        values.put(COLUMN_EMAIL_RESTAURANT, restaurant.getEmail());
        values.put(COLUMN_IMAGE_URL, restaurant.getImageUrl());
        values.put(COLUMN_RATING, restaurant.getRating());
        values.put(COLUMN_CATEGORY, restaurant.getCategory());
        values.put(COLUMN_IS_OPEN, restaurant.isOpen() ? 1 : 0);
        values.put(COLUMN_OPENING_TIME, restaurant.getOpeningTime());
        values.put(COLUMN_CLOSING_TIME, restaurant.getClosingTime());
        values.put(COLUMN_DELIVERY_FEE, restaurant.getDeliveryFee());
        values.put(COLUMN_MIN_ORDER, restaurant.getMinOrder());
        values.put(COLUMN_OWNER_ID, restaurant.getOwnerId());

        long result = db.insert(TABLE_RESTAURANTS, null, values);
        db.close();
        return result != -1;
    }

    public Restaurant getRestaurantById(String restaurantId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Restaurant restaurant = null;

        Cursor cursor = db.query(TABLE_RESTAURANTS,
                null,
                COLUMN_RESTAURANT_ID + " = ?",
                new String[]{restaurantId},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            restaurant = cursorToRestaurant(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return restaurant;
    }

    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RESTAURANTS, null, null, null, null, null, COLUMN_RESTAURANT_NAME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                restaurants.add(cursorToRestaurant(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return restaurants;
    }

    public List<Restaurant> getRestaurantsByOwner(String ownerId) {
        List<Restaurant> restaurants = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_RESTAURANTS,
                null,
                COLUMN_OWNER_ID + " = ?",
                new String[]{ownerId},
                null, null, COLUMN_RESTAURANT_NAME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                restaurants.add(cursorToRestaurant(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return restaurants;
    }

    public boolean updateRestaurant(Restaurant restaurant) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_RESTAURANT_NAME, restaurant.getName());
        values.put(COLUMN_DESCRIPTION, restaurant.getDescription());
        values.put(COLUMN_ADDRESS, restaurant.getAddress());
        values.put(COLUMN_PHONE, restaurant.getPhone());
        values.put(COLUMN_EMAIL_RESTAURANT, restaurant.getEmail());
        values.put(COLUMN_IMAGE_URL, restaurant.getImageUrl());
        values.put(COLUMN_RATING, restaurant.getRating());
        values.put(COLUMN_CATEGORY, restaurant.getCategory());
        values.put(COLUMN_IS_OPEN, restaurant.isOpen() ? 1 : 0);
        values.put(COLUMN_OPENING_TIME, restaurant.getOpeningTime());
        values.put(COLUMN_CLOSING_TIME, restaurant.getClosingTime());
        values.put(COLUMN_DELIVERY_FEE, restaurant.getDeliveryFee());
        values.put(COLUMN_MIN_ORDER, restaurant.getMinOrder());
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int result = db.update(TABLE_RESTAURANTS, values,
                COLUMN_RESTAURANT_ID + " = ?",
                new String[]{restaurant.getId()});

        db.close();
        return result > 0;
    }

    public boolean deleteRestaurant(String restaurantId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_RESTAURANTS,
                COLUMN_RESTAURANT_ID + " = ?",
                new String[]{restaurantId});
        db.close();
        return result > 0;
    }

    // ========== OPERAÇÕES CRUD PARA MENU ITEMS ==========

    public boolean addMenuItem(MenuItem menuItem) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_MENU_ITEM_ID, menuItem.getId());
        values.put(COLUMN_MENU_RESTAURANT_ID, menuItem.getRestauranteId());
        values.put(COLUMN_MENU_NOME, menuItem.getNome());
        values.put(COLUMN_MENU_DESCRICAO, menuItem.getDescricao());
        values.put(COLUMN_MENU_PRECO, menuItem.getPreco());
        values.put(COLUMN_MENU_CATEGORIA, menuItem.getCategoria());
        values.put(COLUMN_MENU_DISPONIVEL, menuItem.isDisponivel() ? 1 : 0);
        values.put(COLUMN_MENU_IMAGEM, menuItem.getImagem());
        values.put(COLUMN_MENU_TEMPO_PREPARO, menuItem.getTempoPreparo());

        if (menuItem.getIngredientes() != null) {
            String ingredientesJson = new Gson().toJson(menuItem.getIngredientes());
            values.put(COLUMN_MENU_INGREDIENTES, ingredientesJson);
        } else {
            values.put(COLUMN_MENU_INGREDIENTES, "");
        }

        long result = db.insert(TABLE_MENU_ITEMS, null, values);
        db.close();
        return result != -1;
    }

    public List<MenuItem> getMenuItemsByRestaurant(String restaurantId) {
        List<MenuItem> menuItems = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_MENU_ITEMS,
                null,
                COLUMN_MENU_RESTAURANT_ID + " = ?",
                new String[]{restaurantId},
                null, null, COLUMN_MENU_CATEGORIA + ", " + COLUMN_MENU_NOME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                menuItems.add(cursorToMenuItem(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return menuItems;
    }

    public boolean updateMenuItem(MenuItem menuItem) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_MENU_NOME, menuItem.getNome());
        values.put(COLUMN_MENU_DESCRICAO, menuItem.getDescricao());
        values.put(COLUMN_MENU_PRECO, menuItem.getPreco());
        values.put(COLUMN_MENU_CATEGORIA, menuItem.getCategoria());
        values.put(COLUMN_MENU_DISPONIVEL, menuItem.isDisponivel() ? 1 : 0);
        values.put(COLUMN_MENU_IMAGEM, menuItem.getImagem());
        values.put(COLUMN_MENU_TEMPO_PREPARO, menuItem.getTempoPreparo());

        if (menuItem.getIngredientes() != null) {
            String ingredientesJson = new Gson().toJson(menuItem.getIngredientes());
            values.put(COLUMN_MENU_INGREDIENTES, ingredientesJson);
        } else {
            values.put(COLUMN_MENU_INGREDIENTES, "");
        }

        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int result = db.update(TABLE_MENU_ITEMS, values,
                COLUMN_MENU_ITEM_ID + " = ?",
                new String[]{menuItem.getId()});

        db.close();
        return result > 0;
    }

    public boolean deleteMenuItem(String menuItemId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_MENU_ITEMS,
                COLUMN_MENU_ITEM_ID + " = ?",
                new String[]{menuItemId});
        db.close();
        return result > 0;
    }

    // ========== OPERAÇÕES CRUD PARA INVENTORY ==========

    public List<InventoryItem> getAllInventoryItems() {
        List<InventoryItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_INVENTORY,
                null,
                null, null,
                null, null, COLUMN_ITEM_NOME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                items.add(cursorToInventoryItem(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return items;
    }

    public boolean addInventoryItem(InventoryItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_INVENTORY_ID, UUID.randomUUID().toString());
        values.put(COLUMN_INVENTORY_RESTAURANT_ID, item.getRestaurantId());
        values.put(COLUMN_ITEM_NOME, item.getNome());
        values.put(COLUMN_ITEM_CATEGORIA, item.getCategoria());
        values.put(COLUMN_QUANTIDADE_STOCK, item.getQuantidade());
        values.put(COLUMN_QUANTIDADE_MINIMA, item.getQuantidadeMinima());
        values.put(COLUMN_UNIDADE_MEDIDA, item.getUnidadeMedida());
        values.put(COLUMN_FORNECEDOR, item.getFornecedor());
        values.put(COLUMN_CUSTO_UNITARIO, item.getCustoUnitario());
        values.put(COLUMN_VALOR_TOTAL, item.getValorTotal());
        values.put(COLUMN_DATA_ULTIMA_REPOSICAO, System.currentTimeMillis());
        values.put(COLUMN_LOCALIZACAO, item.getLocalizacao());
        values.put(COLUMN_CODIGO_BARRAS, item.getCodigoBarras());

        long result = db.insert(TABLE_INVENTORY, null, values);
        db.close();
        return result != -1;
    }

    public List<InventoryItem> getInventoryByRestaurant(String restaurantId) {
        List<InventoryItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_INVENTORY,
                null,
                COLUMN_INVENTORY_RESTAURANT_ID + " = ?",
                new String[]{restaurantId},
                null, null, COLUMN_ITEM_NOME);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                items.add(cursorToInventoryItem(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return items;
    }

    public List<InventoryItem> getLowStockItems(String restaurantId) {
        List<InventoryItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_INVENTORY +
                " WHERE " + COLUMN_INVENTORY_RESTAURANT_ID + " = ? AND " +
                COLUMN_QUANTIDADE_STOCK + " <= " + COLUMN_QUANTIDADE_MINIMA;

        Cursor cursor = db.rawQuery(query, new String[]{restaurantId});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                items.add(cursorToInventoryItem(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return items;
    }

    public boolean updateInventoryItem(InventoryItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_ITEM_NOME, item.getNome());
        values.put(COLUMN_ITEM_CATEGORIA, item.getCategoria());
        values.put(COLUMN_QUANTIDADE_STOCK, item.getQuantidade());
        values.put(COLUMN_QUANTIDADE_MINIMA, item.getQuantidadeMinima());
        values.put(COLUMN_UNIDADE_MEDIDA, item.getUnidadeMedida());
        values.put(COLUMN_FORNECEDOR, item.getFornecedor());
        values.put(COLUMN_CUSTO_UNITARIO, item.getCustoUnitario());
        values.put(COLUMN_VALOR_TOTAL, item.getValorTotal());
        values.put(COLUMN_LOCALIZACAO, item.getLocalizacao());
        values.put(COLUMN_CODIGO_BARRAS, item.getCodigoBarras());
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int result = db.update(TABLE_INVENTORY, values,
                COLUMN_INVENTORY_ID + " = ?",
                new String[]{item.getId()});

        db.close();
        return result > 0;
    }

    public boolean deleteInventoryItem(String inventoryId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_INVENTORY,
                COLUMN_INVENTORY_ID + " = ?",
                new String[]{inventoryId});
        db.close();
        return result > 0;
    }

    // ========== OPERAÇÕES CRUD PARA PEDIDOS ==========

    public boolean addOrder(Order order) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_ORDER_ID, order.getId());
        values.put(COLUMN_CLIENTE_ID, order.getClienteId());
        values.put(COLUMN_RESTAURANTE_ID, order.getRestauranteId());
        values.put(COLUMN_ENTREGADOR_ID, order.getEntregadorId());
        values.put(COLUMN_TOTAL, order.getTotal());
        values.put(COLUMN_STATUS_ORDER, order.getStatus());
        values.put(COLUMN_TIPO_ENTREGA, order.getTipoEntrega());
        values.put(COLUMN_ENDERECO_ENTREGA, order.getEnderecoEntrega());
        values.put(COLUMN_DATA_PEDIDO, order.getDataPedido().getTime());
        values.put(COLUMN_METODO_PAGAMENTO, order.getMetodoPagamento());
        values.put(COLUMN_OBSERVACOES, order.getObservacoes());
        values.put(COLUMN_TEMPO_ESTIMADO, order.getTempoEstimado());

        long result = db.insert(TABLE_ORDERS, null, values);

        if (result != -1 && order.getItens() != null) {
            for (OrderItem item : order.getItens()) {
                addOrderItem(item, order.getId());
            }
        }

        db.close();
        return result != -1;
    }

    public Order getOrderById(String orderId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Order order = null;

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_ORDER_ID + " = ?",
                new String[]{orderId},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            order = cursorToOrder(cursor);
            cursor.close();
        }

        if (cursor != null) cursor.close();
        db.close();
        return order;
    }

    public List<Order> getOrdersByUser(String userId) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_CLIENTE_ID + " = ?",
                new String[]{userId},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    public List<Order> getOrdersByRestaurant(String restaurantId) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_RESTAURANTE_ID + " = ?",
                new String[]{restaurantId},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    public List<Order> getOrdersByStatus(String status) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_STATUS_ORDER + " = ?",
                new String[]{status},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    public List<Order> getOrdersByDeliveryPerson(String deliveryPersonId) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_ENTREGADOR_ID + " = ?",
                new String[]{deliveryPersonId},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    public List<Order> getOrdersByDeliveryPersonAndStatus(String deliveryPersonId, String status) {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDERS,
                null,
                COLUMN_ENTREGADOR_ID + " = ? AND " + COLUMN_STATUS_ORDER + " = ?",
                new String[]{deliveryPersonId, status},
                null, null, COLUMN_DATA_PEDIDO + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                orders.add(cursorToOrder(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return orders;
    }

    public boolean updateOrderStatus(String orderId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_STATUS_ORDER, status);
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        if (status.equals("ENTREGUE")) {
            values.put(COLUMN_DATA_ENTREGA, System.currentTimeMillis());
        }

        int result = db.update(TABLE_ORDERS, values,
                COLUMN_ORDER_ID + " = ?",
                new String[]{orderId});

        db.close();
        return result > 0;
    }

    public boolean updateOrderDeliveryPerson(String orderId, String deliveryPersonId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ENTREGADOR_ID, deliveryPersonId);
        values.put(COLUMN_STATUS_ORDER, newStatus);
        values.put(COLUMN_UPDATED_AT, System.currentTimeMillis());

        int rowsAffected = db.update(TABLE_ORDERS, values,
                COLUMN_ORDER_ID + " = ?",
                new String[]{orderId});
        db.close();
        return rowsAffected > 0;
    }

    // ========== MÉTODOS DE CONVERSÃO ==========

    private User cursorToUser(Cursor cursor) {
        User user = new User();
        user.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ID)));
        user.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOME)));
        user.setApelido(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_APELIDO)));
        user.setUsername(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME)));
        user.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL)));
        user.setTelefone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TELEFONE)));
        user.setProvincia(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PROVINCIA)));
        user.setDistrito(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DISTRITO)));
        user.setBairro(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_BAIRRO)));
        user.setDataNascimento(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATA_NASCIMENTO)));
        user.setIdade(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IDADE)));
        user.setTipoUsuario(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_USUARIO)));
        user.setCategoriaCarta(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORIA_CARTA)));
        user.setTipoViatura(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_VIATURA)));
        user.setAnosExperiencia(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ANOS_EXPERIENCIA)));
        user.setAnoInicio(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ANO_INICIO)));
        user.setFotoPerfil(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FOTO_PERFIL)));
        return user;
    }

    private Restaurant cursorToRestaurant(Cursor cursor) {
        Restaurant restaurant = new Restaurant();
        restaurant.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESTAURANT_ID)));
        restaurant.setName(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESTAURANT_NAME)));
        restaurant.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION)));
        restaurant.setAddress(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ADDRESS)));
        restaurant.setPhone(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PHONE)));
        restaurant.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_EMAIL_RESTAURANT)));
        restaurant.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IMAGE_URL)));
        restaurant.setRating(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_RATING)));
        restaurant.setCategory(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY)));
        restaurant.setOpen(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_OPEN)) == 1);
        restaurant.setOpeningTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OPENING_TIME)));
        restaurant.setClosingTime(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLOSING_TIME)));
        restaurant.setDeliveryFee(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_DELIVERY_FEE)));
        restaurant.setMinOrder(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_MIN_ORDER)));
        restaurant.setOwnerId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OWNER_ID)));
        return restaurant;
    }

    private MenuItem cursorToMenuItem(Cursor cursor) {
        MenuItem menuItem = new MenuItem();
        menuItem.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_ITEM_ID)));
        menuItem.setRestauranteId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_RESTAURANT_ID)));
        menuItem.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_NOME)));
        menuItem.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_DESCRICAO)));
        menuItem.setPreco(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_MENU_PRECO)));
        menuItem.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_CATEGORIA)));
        menuItem.setDisponivel(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_MENU_DISPONIVEL)) == 1);
        menuItem.setImagem(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_IMAGEM)));
        menuItem.setTempoPreparo(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_MENU_TEMPO_PREPARO)));

        String ingredientesJson = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_MENU_INGREDIENTES));
        if (ingredientesJson != null && !ingredientesJson.isEmpty()) {
            try {
                List<String> ingredientes = new Gson().fromJson(ingredientesJson, new TypeToken<List<String>>(){}.getType());
                menuItem.setIngredientes(ingredientes);
            } catch (Exception e) {
                menuItem.setIngredientes(new ArrayList<>());
            }
        } else {
            menuItem.setIngredientes(new ArrayList<>());
        }

        return menuItem;
    }

    private InventoryItem cursorToInventoryItem(Cursor cursor) {
        InventoryItem item = new InventoryItem();
        item.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INVENTORY_ID)));
        item.setRestaurantId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_INVENTORY_RESTAURANT_ID)));
        item.setNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ITEM_NOME)));
        item.setCategoria(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ITEM_CATEGORIA)));
        item.setQuantidade(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE_STOCK)));
        item.setQuantidadeMinima(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE_MINIMA)));
        item.setUnidadeMedida(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_UNIDADE_MEDIDA)));
        item.setFornecedor(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FORNECEDOR)));
        item.setCustoUnitario(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_CUSTO_UNITARIO)));
        item.setValorTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_VALOR_TOTAL)));
        item.setLocalizacao(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCALIZACAO)));
        item.setCodigoBarras(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CODIGO_BARRAS)));
        return item;
    }

    private Order cursorToOrder(Cursor cursor) {
        Order order = new Order();
        order.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ORDER_ID)));
        order.setClienteId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CLIENTE_ID)));
        order.setRestauranteId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESTAURANTE_ID)));
        order.setEntregadorId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ENTREGADOR_ID)));
        order.setTotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TOTAL)));
        order.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_STATUS_ORDER)));
        order.setTipoEntrega(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIPO_ENTREGA)));
        order.setEnderecoEntrega(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ENDERECO_ENTREGA)));

        long dataPedidoMillis = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_DATA_PEDIDO));
        order.setDataPedido(new java.util.Date(dataPedidoMillis));

        long dataEntregaMillis = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_DATA_ENTREGA));
        if (!cursor.isNull(cursor.getColumnIndexOrThrow(COLUMN_DATA_ENTREGA))) {
            order.setDataEntrega(new java.util.Date(dataEntregaMillis));
        }

        order.setMetodoPagamento(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_METODO_PAGAMENTO)));
        order.setObservacoes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBSERVACOES)));
        order.setTempoEstimado(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_TEMPO_ESTIMADO)));

        order.setItens(getOrderItems(order.getId()));

        return order;
    }

    private List<OrderItem> getOrderItems(String orderId) {
        List<OrderItem> items = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query(TABLE_ORDER_ITEMS,
                null,
                COLUMN_ORDER_ID_FK + " = ?",
                new String[]{orderId},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                items.add(cursorToOrderItem(cursor));
            } while (cursor.moveToNext());
        }

        if (cursor != null) cursor.close();
        db.close();
        return items;
    }

    private OrderItem cursorToOrderItem(Cursor cursor) {
        OrderItem item = new OrderItem();
        item.setId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ORDER_ITEM_ID)));
        item.setProdutoId(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUTO_ID)));
        item.setProdutoNome(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PRODUTO_NOME)));
        item.setQuantidade(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_QUANTIDADE)));
        item.setPrecoUnitario(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_PRECO_UNITARIO)));
        item.setSubtotal(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SUBTOTAL)));
        item.setObservacoes(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_OBSERVACOES_ITEM)));
        return item;
    }

    private boolean addOrderItem(OrderItem item, String orderId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_ORDER_ITEM_ID, item.getId());
        values.put(COLUMN_ORDER_ID_FK, orderId);
        values.put(COLUMN_PRODUTO_ID, item.getProdutoId());
        values.put(COLUMN_PRODUTO_NOME, item.getProdutoNome());
        values.put(COLUMN_QUANTIDADE, item.getQuantidade());
        values.put(COLUMN_PRECO_UNITARIO, item.getPrecoUnitario());
        values.put(COLUMN_SUBTOTAL, item.getSubtotal());
        values.put(COLUMN_OBSERVACOES_ITEM, item.getObservacoes());

        long result = db.insert(TABLE_ORDER_ITEMS, null, values);
        db.close();
        return result != -1;
    }

    // ========== MÉTODOS DE ESTATÍSTICAS ==========

    public int getUsersCount() {
        return getCount(TABLE_USERS);
    }

    public int getRestaurantsCount() {
        return getCount(TABLE_RESTAURANTS);
    }

    public int getUserOrdersCount(String userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_ORDERS + " WHERE " + COLUMN_CLIENTE_ID + " = ?",
                new String[]{userId}
        );

        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }

        db.close();
        return count;
    }

    public double getTotalRevenue(String restaurantId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT SUM(" + COLUMN_TOTAL + ") FROM " + TABLE_ORDERS +
                        " WHERE " + COLUMN_RESTAURANTE_ID + " = ? AND " + COLUMN_STATUS_ORDER + " = 'ENTREGUE'",
                new String[]{restaurantId}
        );

        double revenue = 0;
        if (cursor != null && cursor.moveToFirst()) {
            revenue = cursor.getDouble(0);
            cursor.close();
        }

        db.close();
        return revenue;
    }

    public int getPendingOrdersCount(String restaurantId) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_ORDERS +
                        " WHERE " + COLUMN_RESTAURANTE_ID + " = ? AND " + COLUMN_STATUS_ORDER + " IN ('PENDENTE', 'CONFIRMADO', 'PREPARANDO')",
                new String[]{restaurantId}
        );

        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }

        db.close();
        return count;
    }

    private int getCount(String tableName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + tableName, null);
        int count = 0;

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }

        db.close();
        return count;
    }

    // ========== DADOS INICIAIS ==========

    private void insertInitialData(SQLiteDatabase db) {
        insertCategories(db);
        insertSampleUsers(db);
        insertSampleRestaurants(db);
    }

    private void insertCategories(SQLiteDatabase db) {
        String[] categories = {
                "Moçambicana", "Portuguesa", "Italiana", "Chinesa", "Indiana",
                "Fast Food", "Vegetariana", "Frutos do Mar", "Churrasco", "Sobremesas"
        };

        for (String category : categories) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_CATEGORY_ID, UUID.randomUUID().toString());
            values.put(COLUMN_CATEGORY_NAME, category);
            values.put(COLUMN_CATEGORY_DESCRIPTION, "Pratos típicos de " + category);
            db.insert(TABLE_CATEGORIES, null, values);
        }
    }

    private void insertSampleUsers(SQLiteDatabase db) {
        // Admin
        ContentValues admin = new ContentValues();
        admin.put(COLUMN_USER_ID, "admin_001");
        admin.put(COLUMN_NOME, "Administrador");
        admin.put(COLUMN_APELIDO, "Sistema");
        admin.put(COLUMN_USERNAME, "admin");
        admin.put(COLUMN_EMAIL, "admin@xhalunga.com");
        admin.put(COLUMN_PASSWORD, "admin123");
        admin.put(COLUMN_TELEFONE, "+258841234567");
        admin.put(COLUMN_TIPO_USUARIO, "admin");
        db.insert(TABLE_USERS, null, admin);

        // Cliente
        ContentValues cliente = new ContentValues();
        cliente.put(COLUMN_USER_ID, "cliente_001");
        cliente.put(COLUMN_NOME, "João");
        cliente.put(COLUMN_APELIDO, "Silva");
        cliente.put(COLUMN_USERNAME, "joao");
        cliente.put(COLUMN_EMAIL, "joao@email.com");
        cliente.put(COLUMN_PASSWORD, "123456");
        cliente.put(COLUMN_TELEFONE, "+258845551234");
        cliente.put(COLUMN_PROVINCIA, "Maputo Cidade");
        cliente.put(COLUMN_DISTRITO, "KaMpfumo");
        cliente.put(COLUMN_BAIRRO, "Central");
        cliente.put(COLUMN_TIPO_USUARIO, "cliente");
        db.insert(TABLE_USERS, null, cliente);

        // Entregador
        ContentValues entregador = new ContentValues();
        entregador.put(COLUMN_USER_ID, "entregador_001");
        entregador.put(COLUMN_NOME, "Carlos");
        entregador.put(COLUMN_APELIDO, "Matsinhe");
        entregador.put(COLUMN_USERNAME, "carlos");
        entregador.put(COLUMN_EMAIL, "carlos@email.com");
        entregador.put(COLUMN_PASSWORD, "123456");
        entregador.put(COLUMN_TELEFONE, "+258846661234");
        entregador.put(COLUMN_TIPO_USUARIO, "delivery");
        entregador.put(COLUMN_CATEGORIA_CARTA, "A");
        entregador.put(COLUMN_TIPO_VIATURA, "Moto");
        entregador.put(COLUMN_ANOS_EXPERIENCIA, 3);
        db.insert(TABLE_USERS, null, entregador);
    }

    private void insertSampleRestaurants(SQLiteDatabase db) {
        // Restaurante 1 - Comida Moçambicana
        ContentValues rest1 = new ContentValues();
        rest1.put(COLUMN_RESTAURANT_ID, "rest_001");
        rest1.put(COLUMN_RESTAURANT_NAME, "Sabores de Moçambique");
        rest1.put(COLUMN_DESCRIPTION, "Autêntica comida moçambicana com os melhores ingredientes");
        rest1.put(COLUMN_ADDRESS, "Av. 25 de Setembro, Maputo");
        rest1.put(COLUMN_PHONE, "+25821456789");
        rest1.put(COLUMN_EMAIL_RESTAURANT, "contato@sabores.co.mz");
        rest1.put(COLUMN_RATING, 4.5);
        rest1.put(COLUMN_CATEGORY, "Moçambicana");
        rest1.put(COLUMN_IS_OPEN, 1);
        rest1.put(COLUMN_OPENING_TIME, "10:00");
        rest1.put(COLUMN_CLOSING_TIME, "22:00");
        rest1.put(COLUMN_DELIVERY_FEE, 150.0);
        rest1.put(COLUMN_MIN_ORDER, 500.0);
        rest1.put(COLUMN_OWNER_ID, "admin_001");
        db.insert(TABLE_RESTAURANTS, null, rest1);

        // Restaurante 2 - Comida Italiana
        ContentValues rest2 = new ContentValues();
        rest2.put(COLUMN_RESTAURANT_ID, "rest_002");
        rest2.put(COLUMN_RESTAURANT_NAME, "Pizza Napoli");
        rest2.put(COLUMN_DESCRIPTION, "Pizzas autênticas no forno a lenha");
        rest2.put(COLUMN_ADDRESS, "Baixa da Cidade, Maputo");
        rest2.put(COLUMN_PHONE, "+25821456790");
        rest2.put(COLUMN_EMAIL_RESTAURANT, "info@pizzanapoli.co.mz");
        rest2.put(COLUMN_RATING, 4.2);
        rest2.put(COLUMN_CATEGORY, "Italiana");
        rest2.put(COLUMN_IS_OPEN, 1);
        rest2.put(COLUMN_OPENING_TIME, "11:00");
        rest2.put(COLUMN_CLOSING_TIME, "23:00");
        rest2.put(COLUMN_DELIVERY_FEE, 120.0);
        rest2.put(COLUMN_MIN_ORDER, 400.0);
        rest2.put(COLUMN_OWNER_ID, "admin_001");
        db.insert(TABLE_RESTAURANTS, null, rest2);

        insertSampleMenuItems(db);
    }

    private void insertSampleMenuItems(SQLiteDatabase db) {
        // Itens para Sabores de Moçambique
        insertMenuItem(db, "rest_001", "Matapa com Camarão", "Matapa tradicional com camarões frescos", 650.0, "Pratos Principais", 25, "Arroz, folhas de mandioca, camarão, leite de coco");
        insertMenuItem(db, "rest_001", "Frango à Zambeziana", "Frango grelhado com molho de amendoim", 550.0, "Pratos Principais", 20, "Frango, amendoim, cebola, alho");
        insertMenuItem(db, "rest_001", "Caril de Caranguejo", "Caranguejo fresco no caril de coco", 750.0, "Frutos do Mar", 30, "Caranguejo, coco, especiarias");
        insertMenuItem(db, "rest_001", "Coca-Cola", "Refrigerante 330ml", 80.0, "Bebidas", 2, "");

        // Itens para Pizza Napoli
        insertMenuItem(db, "rest_002", "Pizza Margherita", "Molho de tomate, mozzarella e manjericão", 450.0, "Pizzas", 15, "Massa, molho de tomate, mozzarella, manjericão");
        insertMenuItem(db, "rest_002", "Pizza Calabresa", "Calabresa, cebola e azeitonas", 550.0, "Pizzas", 15, "Massa, calabresa, cebola, azeitonas");
        insertMenuItem(db, "rest_002", "Lasagna Bolonhesa", "Lasagna tradicional com carne moída", 480.0, "Massas", 20, "Massa, carne moída, molho bechamel, queijo");
        insertMenuItem(db, "rest_002", "Água Mineral", "Água 500ml", 50.0, "Bebidas", 1, "");
    }

    private void insertMenuItem(SQLiteDatabase db, String restaurantId, String nome, String descricao, double preco, String categoria, int tempoPreparo, String ingredientes) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_MENU_ITEM_ID, UUID.randomUUID().toString());
        values.put(COLUMN_MENU_RESTAURANT_ID, restaurantId);
        values.put(COLUMN_MENU_NOME, nome);
        values.put(COLUMN_MENU_DESCRICAO, descricao);
        values.put(COLUMN_MENU_PRECO, preco);
        values.put(COLUMN_MENU_CATEGORIA, categoria);
        values.put(COLUMN_MENU_TEMPO_PREPARO, tempoPreparo);

        if (ingredientes != null && !ingredientes.isEmpty()) {
            List<String> ingredientesList = new ArrayList<>();
            String[] ingredientesArray = ingredientes.split(", ");
            for (String ingrediente : ingredientesArray) {
                ingredientesList.add(ingrediente.trim());
            }
            String ingredientesJson = new Gson().toJson(ingredientesList);
            values.put(COLUMN_MENU_INGREDIENTES, ingredientesJson);
        } else {
            values.put(COLUMN_MENU_INGREDIENTES, "");
        }

        db.insert(TABLE_MENU_ITEMS, null, values);
    }
}