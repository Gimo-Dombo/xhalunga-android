package com.dombo.xhalungaapp.utils;

public class AppConstants {

    // Tipos de Usuário
    public static final String USER_TYPE_CLIENTE = "cliente";
    public static final String USER_TYPE_FUNCIONARIO = "funcionario";
    public static final String USER_TYPE_DELIVERY = "delivery";
    public static final String USER_TYPE_GERENTE = "gerente";
    public static final String USER_TYPE_ADMIN = "admin";
    public static final String USER_TYPE_PROPRIETARIO = "proprietario";

    // Status de Pedidos
    public static final String ORDER_STATUS_PENDENTE = "PENDENTE";
    public static final String ORDER_STATUS_CONFIRMADO = "CONFIRMADO";
    public static final String ORDER_STATUS_PREPARANDO = "PREPARANDO";
    public static final String ORDER_STATUS_PRONTO = "PRONTO";
    public static final String ORDER_STATUS_ENTREGUE = "ENTREGUE";
    public static final String ORDER_STATUS_CANCELADO = "CANCELADO";

    // Províncias de Moçambique
    public static final String[] PROVINCIAS = {
            "Maputo Cidade", "Maputo Província", "Gaza", "Inhambane", "Sofala",
            "Manica", "Tete", "Zambézia", "Nampula", "Cabo Delgado", "Niassa"
    };

    // Categorias de Carta de Condução
    public static final String[] CATEGORIAS_CARTA = {
            "A", "B", "C", "CE", "D"
    };

    // Tipos de Viatura
    public static final String[] TIPOS_VIATURA = {
            "Moto", "Txopela", "Carro Simples", "Camioneta"
    };
}