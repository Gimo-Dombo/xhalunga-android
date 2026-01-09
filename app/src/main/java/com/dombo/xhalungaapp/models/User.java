/*
package com.dombo.xhalungaapp.models;

import java.io.Serializable;

public class User implements Serializable {
    private String id;
    private String nome;
    private String apelido;
    private String username;
    private String email;
    private String password;
    private String provincia;
    private String distrito;
    private String bairro;
    private String dataNascimento;
    private int idade;
    private String tipoUsuario; // funcionario, delivery, admin, etc.
    private String categoriaCarta;
    private String tipoViatura;
    private int anosExperiencia;
    private int anoInicio;
    private String fotoPerfil;

    public User() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getApelido() { return apelido; }
    public void setApelido(String apelido) { this.apelido = apelido; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public String getCategoriaCarta() { return categoriaCarta; }
    public void setCategoriaCarta(String categoriaCarta) { this.categoriaCarta = categoriaCarta; }

    public String getTipoViatura() { return tipoViatura; }
    public void setTipoViatura(String tipoViatura) { this.tipoViatura = tipoViatura; }

    public int getAnosExperiencia() { return anosExperiencia; }
    public void setAnosExperiencia(int anosExperiencia) { this.anosExperiencia = anosExperiencia; }

    public int getAnoInicio() { return anoInicio; }
    public void setAnoInicio(int anoInicio) { this.anoInicio = anoInicio; }

    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }
}

 */

package com.dombo.xhalungaapp.models;

public class User {
    private String id;
    private String username;
    private String email;
    private String password;
    private String telefone;
    private String tipoUsuario;
    private String nome;
    private String apelido;
    private String dataNascimento;
    private String provincia;
    private String distrito;
    private String bairro;
    private int idade;
    private String categoriaCarta;
    private String tipoViatura;
    private int anosExperiencia;
    private int anoInicio;
    private String fotoPerfil;

    // Construtores
    public User() {}

    public User(String id, String username, String email, String password, String telefone,
                String tipoUsuario, String nome, String apelido) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.telefone = telefone;
        this.tipoUsuario = tipoUsuario;
        this.nome = nome;
        this.apelido = apelido;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getApelido() { return apelido; }
    public void setApelido(String apelido) { this.apelido = apelido; }

    public String getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(String dataNascimento) { this.dataNascimento = dataNascimento; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getCategoriaCarta() { return categoriaCarta; }
    public void setCategoriaCarta(String categoriaCarta) { this.categoriaCarta = categoriaCarta; }

    public String getTipoViatura() { return tipoViatura; }
    public void setTipoViatura(String tipoViatura) { this.tipoViatura = tipoViatura; }

    public int getAnosExperiencia() { return anosExperiencia; }
    public void setAnosExperiencia(int anosExperiencia) { this.anosExperiencia = anosExperiencia; }

    public int getAnoInicio() { return anoInicio; }
    public void setAnoInicio(int anoInicio) { this.anoInicio = anoInicio; }

    public String getFotoPerfil() { return fotoPerfil; }
    public void setFotoPerfil(String fotoPerfil) { this.fotoPerfil = fotoPerfil; }
}
