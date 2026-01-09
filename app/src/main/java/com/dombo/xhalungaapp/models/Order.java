
/*package com.dombo.xhalungaapp.models;

import java.util.Date;
import java.util.List;

public class Order {
    private String id;
    private String clienteId;
    private String restauranteId;
    private String entregadorId;
    private List<OrderItem> itens;
    private double total;
    private String status; // PENDENTE, CONFIRMADO, PREPARANDO, PRONTO, ENTREGUE, CANCELADO
    private String tipoEntrega; // DELIVERY, RETIRADA
    private String enderecoEntrega;
    private Date dataPedido;
    private Date dataEntrega;
    private String metodoPagamento;
    private String observacoes;

    public Order() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getClienteId() { return clienteId; }
    public void setClienteId(String clienteId) { this.clienteId = clienteId; }

    public String getRestauranteId() { return restauranteId; }
    public void setRestauranteId(String restauranteId) { this.restauranteId = restauranteId; }

    public String getEntregadorId() { return entregadorId; }
    public void setEntregadorId(String entregadorId) { this.entregadorId = entregadorId; }

    public List<OrderItem> getItens() { return itens; }
    public void setItens(List<OrderItem> itens) { this.itens = itens; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTipoEntrega() { return tipoEntrega; }
    public void setTipoEntrega(String tipoEntrega) { this.tipoEntrega = tipoEntrega; }

    public String getEnderecoEntrega() { return enderecoEntrega; }
    public void setEnderecoEntrega(String enderecoEntrega) { this.enderecoEntrega = enderecoEntrega; }

    public Date getDataPedido() { return dataPedido; }
    public void setDataPedido(Date dataPedido) { this.dataPedido = dataPedido; }

    public Date getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(Date dataEntrega) { this.dataEntrega = dataEntrega; }

    public String getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(String metodoPagamento) { this.metodoPagamento = metodoPagamento; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
}

 */


package com.dombo.xhalungaapp.models;

import java.util.Date;
import java.util.List;

public class Order {
    private String id;
    private String userId;
    private String restaurantId;
    private String status;
    private double total;
    private Date dataPedido;
    private String enderecoEntrega;
    private String metodoPagamento;
    private int tempoEstimado;
    private List<OrderItem> itens;
    private String entregadorId;
    private String tipoEntrega;
    private String observacoes;
    private Date dataEntrega;

    // Construtores
    public Order() {}

    public Order(String id, String userId, String restaurantId, String status, double total) {
        this.id = id;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.status = status;
        this.total = total;
        this.dataPedido = new Date();
    }

    public Integer getItensCount() {
        // Implementação temporária - retorna 1 como padrão
        return 1;
    }

    // REMOVER ESTE MÉTODO DUPLICADO - já existe o getter padrão abaixo
    // public Integer getTempoEstimado() {
    //     // Implementação temporária - retorna 30 minutos como padrão
    //     return 30;
    // }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public Date getDataPedido() { return dataPedido; }
    public void setDataPedido(Date dataPedido) { this.dataPedido = dataPedido; }

    public String getEnderecoEntrega() { return enderecoEntrega; }
    public void setEnderecoEntrega(String enderecoEntrega) { this.enderecoEntrega = enderecoEntrega; }

    public String getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(String metodoPagamento) { this.metodoPagamento = metodoPagamento; }

    public int getTempoEstimado() { return tempoEstimado; }
    public void setTempoEstimado(int tempoEstimado) { this.tempoEstimado = tempoEstimado; }

    public List<OrderItem> getItens() { return itens; }
    public void setItens(List<OrderItem> itens) { this.itens = itens; }

    public String getEntregadorId() { return entregadorId; }
    public void setEntregadorId(String entregadorId) { this.entregadorId = entregadorId; }

    public String getTipoEntrega() { return tipoEntrega; }
    public void setTipoEntrega(String tipoEntrega) { this.tipoEntrega = tipoEntrega; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public Date getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(Date dataEntrega) { this.dataEntrega = dataEntrega; }

    // Métodos para compatibilidade
    public String getClienteId() { return userId; }
    public void setClienteId(String clienteId) { this.userId = clienteId; }

    public String getRestauranteId() { return restaurantId; }
    public void setRestauranteId(String restauranteId) { this.restaurantId = restauranteId; }
}
