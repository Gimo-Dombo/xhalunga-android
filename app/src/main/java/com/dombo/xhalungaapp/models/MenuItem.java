/*
package com.dombo.xhalungaapp.models;

import java.util.List;

public class MenuItem {
    private String id;
    private String restauranteId;
    private String nome;
    private String descricao;
    private double preco;
    private String categoria;
    private boolean disponivel;
    private String imagem;
    private int tempoPreparo; // em minutos
    private List<String> ingredientes;

    public MenuItem() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRestauranteId() { return restauranteId; }
    public void setRestauranteId(String restauranteId) { this.restauranteId = restauranteId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public String getImagem() { return imagem; }
    public void setImagem(String imagem) { this.imagem = imagem; }

    public int getTempoPreparo() { return tempoPreparo; }
    public void setTempoPreparo(int tempoPreparo) { this.tempoPreparo = tempoPreparo; }

    public List<String> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<String> ingredientes) { this.ingredientes = ingredientes; }
}


 */


package com.dombo.xhalungaapp.models;

import java.util.List;

public class MenuItem {
    private String id;
    private String restaurantId;
    private String nome;
    private String descricao;
    private double preco;
    private String categoria;
    private String imagemUrl;
    private boolean disponivel;
    private List<String> ingredientes;
    private int tempoPreparo;

    // Construtores
    public MenuItem() {}

    public MenuItem(String id, String restaurantId, String nome, String descricao,
                    double preco, String categoria) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = true;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public List<String> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<String> ingredientes) { this.ingredientes = ingredientes; }

    public int getTempoPreparo() { return tempoPreparo; }
    public void setTempoPreparo(int tempoPreparo) { this.tempoPreparo = tempoPreparo; }

    // Métodos para compatibilidade
    public String getRestauranteId() { return restaurantId; }
    public void setRestauranteId(String restauranteId) { this.restaurantId = restauranteId; }

    public String getImagem() { return imagemUrl; }
    public void setImagem(String imagem) { this.imagemUrl = imagem; }
}
