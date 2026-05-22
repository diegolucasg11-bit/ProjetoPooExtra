package com.projetotalles.model;

public class Cliente {

    private int id;
    private String nome;
    private String email;
    private String cep;
    private String endereco;
    private String cidade;
    private String uf;

    // Construtor vazio
    public Cliente() {}

    // Construtor completo
    public Cliente(int id, String nome, String email,
                   String cep, String endereco, String cidade, String uf) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cep = cep;
        this.endereco = endereco;
        this.cidade = cidade;
        this.uf = uf;
    }

    // Getters e Setters para todos os campos
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getUf() { return uf; }
    public void setUf(String uf) { this.uf = uf; }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | %s - %s/%s",
                id, nome, email, endereco, cidade, uf);
    }
}
