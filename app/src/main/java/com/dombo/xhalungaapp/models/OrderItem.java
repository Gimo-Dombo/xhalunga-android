/*
package com.dombo.xhalungaapp.models;

public class OrderItem {
    private String id;
    private String produtoId;
    private String produtoNome;
    private int quantidade;
    private double precoUnitario;
    private double subtotal;
    private String observacoes;

    public OrderItem() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProdutoId() { return produtoId; }
    public void setProdutoId(String produtoId) { this.produtoId = produtoId; }

    public String getProdutoNome() { return produtoNome; }
    public void setProdutoNome(String produtoNome) { this.produtoNome = produtoNome; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}


 */

package com.dombo.xhalungaapp.models;

public class OrderItem {
    private String id;
    private String orderId;
    private String menuItemId;
    private String nomeItem;
    private int quantidade;
    private double precoUnitario;
    private double subtotal;
    private String observacoes;

    // Construtores
    public OrderItem() {}

    public OrderItem(String menuItemId, String nomeItem, int quantidade, double precoUnitario) {
        this.menuItemId = menuItemId;
        this.nomeItem = nomeItem;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.subtotal = quantidade * precoUnitario;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getMenuItemId() { return menuItemId; }
    public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }

    public String getNomeItem() { return nomeItem; }
    public void setNomeItem(String nomeItem) { this.nomeItem = nomeItem; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
        this.subtotal = quantidade * precoUnitario;
    }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
        this.subtotal = quantidade * precoUnitario;
    }

    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    // Métodos para compatibilidade
    public String getProdutoId() { return menuItemId; }
    public void setProdutoId(String produtoId) { this.menuItemId = produtoId; }

    public String getProdutoNome() { return nomeItem; }
    public void setProdutoNome(String produtoNome) { this.nomeItem = produtoNome; }
}
