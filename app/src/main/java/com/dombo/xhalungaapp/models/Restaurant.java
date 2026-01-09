/*
package com.dombo.xhalungaapp.models;

public class Restaurant {
    private String id;
    private String nome;
    private String descricao;
    private String localizacao;
    private String avaliacao;
    private String proprietarioId;
    private String telefone;
    private String email;
    private String horarioFuncionamento;
    private String tipoCozinha;
    private String foto;

    public Restaurant() {}

    public Restaurant(String nome, String descricao, String localizacao, String avaliacao) {
        this.nome = nome;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.avaliacao = avaliacao;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getAvaliacao() { return avaliacao; }
    public void setAvaliacao(String avaliacao) { this.avaliacao = avaliacao; }

    public String getProprietarioId() { return proprietarioId; }
    public void setProprietarioId(String proprietarioId) { this.proprietarioId = proprietarioId; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getHorarioFuncionamento() { return horarioFuncionamento; }
    public void setHorarioFuncionamento(String horarioFuncionamento) { this.horarioFuncionamento = horarioFuncionamento; }

    public String getTipoCozinha() { return tipoCozinha; }
    public void setTipoCozinha(String tipoCozinha) { this.tipoCozinha = tipoCozinha; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    @Override
    public String toString() {
        return nome;
    }
}

 */


package com.dombo.xhalungaapp.models;

public class Restaurant {
    private String id;
    private String nome;
    private String descricao;
    private String endereco;
    private String telefone;
    private String email;
    private String provincia;
    private String distrito;
    private String bairro;
    private String categoria;
    private double rating;
    private String horarioAbertura;
    private String horarioFechamento;
    private double taxaEntrega;
    private double pedidoMinimo;
    private String imagemUrl;
    private String ownerId;
    private boolean isOpen;

    // Construtores
    public Restaurant() {}

    public Restaurant(String id, String nome, String descricao, String endereco,
                      String telefone, String categoria) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.endereco = endereco;
        this.telefone = telefone;
        this.categoria = categoria;
        this.isOpen = true;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getOpeningTime() { return horarioAbertura; }
    public void setOpeningTime(String openingTime) { this.horarioAbertura = openingTime; }

    public String getClosingTime() { return horarioFechamento; }
    public void setClosingTime(String closingTime) { this.horarioFechamento = closingTime; }

    public double getDeliveryFee() { return taxaEntrega; }
    public void setDeliveryFee(double deliveryFee) { this.taxaEntrega = deliveryFee; }

    public double getMinOrder() { return pedidoMinimo; }
    public void setMinOrder(double minOrder) { this.pedidoMinimo = minOrder; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public boolean isOpen() { return isOpen; }
    public void setOpen(boolean open) { isOpen = open; }

    // Métodos para compatibilidade
    public String getName() { return nome; }
    public void setName(String name) { this.nome = name; }

    public String getDescription() { return descricao; }
    public void setDescription(String description) { this.descricao = description; }

    public String getAddress() { return endereco; }
    public void setAddress(String address) { this.endereco = address; }

    public String getPhone() { return telefone; }
    public void setPhone(String phone) { this.telefone = phone; }

    public String getCategory() { return categoria; }
    public void setCategory(String category) { this.categoria = category; }

    public String getImageUrl() { return imagemUrl; }
    public void setImageUrl(String imageUrl) { this.imagemUrl = imageUrl; }
}
