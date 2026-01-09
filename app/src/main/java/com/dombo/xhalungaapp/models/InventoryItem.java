/*
package com.dombo.xhalungaapp.models;

import java.io.Serializable;

public class InventoryItem implements Serializable {
    private String id;
    private String restaurantId;
    private String name;
    private String category;
    private int quantity;
    private double price;
    private int minStock;
    private String unit;
    private String createdAt;
    private String updatedAt;

    // Construtores
    public InventoryItem() {}

    public InventoryItem(String id, String restaurantId, String name, String category,
                         int quantity, double price, int minStock, String unit) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.minStock = minStock;
        this.unit = unit;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getMinStock() { return minStock; }
    public void setMinStock(int minStock) { this.minStock = minStock; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

    public boolean isLowStock() {
        return quantity <= minStock;
    }

    public double getTotalValue() {
        return quantity * price;
    }
}


 */



package com.dombo.xhalungaapp.models;

public class InventoryItem {
    private String id;
    private String restaurantId;
    private String nome;
    private String categoria;
    private int quantidade;
    private int quantidadeMinima;
    private String unidadeMedida;
    private String fornecedor;
    private double custoUnitario;
    private double valorTotal;
    private String localizacao;
    private String codigoBarras;

    // Construtores
    public InventoryItem() {}

    public InventoryItem(String id, String restaurantId, String nome, String categoria,
                         int quantidade, int quantidadeMinima, String unidadeMedida) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.quantidadeMinima = quantidadeMinima;
        this.unidadeMedida = unidadeMedida;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public int getQuantidadeMinima() { return quantidadeMinima; }
    public void setQuantidadeMinima(int quantidadeMinima) { this.quantidadeMinima = quantidadeMinima; }

    public String getUnidadeMedida() { return unidadeMedida; }
    public void setUnidadeMedida(String unidadeMedida) { this.unidadeMedida = unidadeMedida; }

    public String getFornecedor() { return fornecedor; }
    public void setFornecedor(String fornecedor) { this.fornecedor = fornecedor; }

    public double getCustoUnitario() { return custoUnitario; }
    public void setCustoUnitario(double custoUnitario) { this.custoUnitario = custoUnitario; }

    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getCodigoBarras() { return codigoBarras; }
    public void setCodigoBarras(String codigoBarras) { this.codigoBarras = codigoBarras; }

    // Métodos auxiliares
    public boolean isLowStock() {
        return quantidade <= quantidadeMinima;
    }

    public double calculateTotalValue() {
        return quantidade * custoUnitario;
    }
}
