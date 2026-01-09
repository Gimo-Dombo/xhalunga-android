/*
package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.dombo.xhalungaapp.models.User;

public class SessionManager {
    private static final String PREF_NAME = "XhalungaSession";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_TIPO_USUARIO = "tipoUsuario";
    private static final String KEY_NOME = "nome";
    private static final String KEY_APELIDO = "apelido";
    private static final String KEY_PROVINCIA = "provincia";
    private static final String KEY_DISTRITO = "distrito";
    private static final String KEY_BAIRRO = "bairro";

    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(User user) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_USER_ID, user.getId());
        editor.putString(KEY_USERNAME, user.getUsername());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.putString(KEY_TIPO_USUARIO, user.getTipoUsuario());
        editor.putString(KEY_NOME, user.getNome());
        editor.putString(KEY_APELIDO, user.getApelido());
        editor.putString(KEY_PROVINCIA, user.getProvincia());
        editor.putString(KEY_DISTRITO, user.getDistrito());
        editor.putString(KEY_BAIRRO, user.getBairro());
        editor.apply();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getUserId() {
        return pref.getString(KEY_USER_ID, "");
    }

    public String getUsername() {
        return pref.getString(KEY_USERNAME, "");
    }

    public String getEmail() {
        return pref.getString(KEY_EMAIL, "");
    }

    public String getTipoUsuario() {
        return pref.getString(KEY_TIPO_USUARIO, "");
    }

    public String getNome() {
        return pref.getString(KEY_NOME, "");
    }

    public String getApelido() {
        return pref.getString(KEY_APELIDO, "");
    }

    public String getNomeCompleto() {
        return getNome() + " " + getApelido();
    }

    public String getProvincia() {
        return pref.getString(KEY_PROVINCIA, "");
    }

    public String getDistrito() {
        return pref.getString(KEY_DISTRITO, "");
    }

    public String getBairro() {
        return pref.getString(KEY_BAIRRO, "");
    }

    public void logoutUser() {
        editor.clear();
        editor.apply();
    }

    public User getCurrentUser() {
        if (!isLoggedIn()) {
            return null;
        }

        User user = new User();
        user.setId(getUserId());
        user.setUsername(getUsername());
        user.setEmail(getEmail());
        user.setTipoUsuario(getTipoUsuario());
        user.setNome(getNome());
        user.setApelido(getApelido());
        user.setProvincia(getProvincia());
        user.setDistrito(getDistrito());
        user.setBairro(getBairro());

        return user;
    }
}


 */
package com.dombo.xhalungaapp.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.dombo.xhalungaapp.models.User;



public class SessionManager {
    private static final String PREF_NAME = "XhalungaAppPref";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_ID = "userId";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_NOME = "nome";
    private static final String KEY_APELIDO = "apelido";
    private static final String KEY_EMAIL = "email";
    private static final String KEY_TIPO_USUARIO = "tipoUsuario";
    private static final String KEY_PROVINCIA = "provincia";
    private static final String KEY_DISTRITO = "distrito";
    private static final String KEY_BAIRRO = "bairro";
    private static final String KEY_TELEFONE = "telefone"; // Adicionar constante para telefone

    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(User user) {
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.putString(KEY_USER_ID, user.getId());
        editor.putString(KEY_USERNAME, user.getUsername());
        editor.putString(KEY_NOME, user.getNome());
        editor.putString(KEY_APELIDO, user.getApelido());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.putString(KEY_TIPO_USUARIO, user.getTipoUsuario());
        editor.putString(KEY_PROVINCIA, user.getProvincia());
        editor.putString(KEY_DISTRITO, user.getDistrito());
        editor.putString(KEY_BAIRRO, user.getBairro());
        editor.apply();
    }

    // CORRIGIR: usar a variável 'pref' em vez de 'sharedPreferences'
    public String getTelefone() {
        return pref.getString(KEY_TELEFONE, "");
    }

    // REMOVER ESTE MÉTODO DUPLICADO - já existe outro getTipoUsuario() abaixo
    // public String getTipoUsuario() {
    //     return sharedPreferences.getString("tipo_usuario", "CLIENTE");
    // }

    public boolean isLoggedIn() {
        return pref.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public String getUserId() {
        return pref.getString(KEY_USER_ID, null);
    }

    public String getUsername() {
        return pref.getString(KEY_USERNAME, null);
    }

    public String getUserName() {
        return getNomeCompleto();
    }

    public String getNome() {
        return pref.getString(KEY_NOME, "");
    }

    public String getApelido() {
        return pref.getString(KEY_APELIDO, "");
    }

    public String getNomeCompleto() {
        return getNome() + " " + getApelido();
    }

    public String getEmail() {
        return pref.getString(KEY_EMAIL, null);
    }

    // MANTER APENAS ESTE MÉTODO getTipoUsuario
    public String getTipoUsuario() {
        return pref.getString(KEY_TIPO_USUARIO, "CLIENTE");
    }

    public String getProvincia() {
        return pref.getString(KEY_PROVINCIA, "");
    }

    public String getDistrito() {
        return pref.getString(KEY_DISTRITO, "");
    }

    public String getBairro() {
        return pref.getString(KEY_BAIRRO, "");
    }

    public User getCurrentUser() {
        if (!isLoggedIn()) {
            return null;
        }

        User user = new User();
        user.setId(getUserId());
        user.setUsername(getUsername());
        user.setNome(getNome());
        user.setApelido(getApelido());
        user.setEmail(getEmail());
        user.setTipoUsuario(getTipoUsuario());
        user.setProvincia(getProvincia());
        user.setDistrito(getDistrito());
        user.setBairro(getBairro());

        return user;
    }

    public void updateUserProfile(String nome, String apelido, String email, String provincia, String distrito, String bairro) {
        editor.putString(KEY_NOME, nome);
        editor.putString(KEY_APELIDO, apelido);
        editor.putString(KEY_EMAIL, email);
        editor.putString(KEY_PROVINCIA, provincia);
        editor.putString(KEY_DISTRITO, distrito);
        editor.putString(KEY_BAIRRO, bairro);
        editor.apply();
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
