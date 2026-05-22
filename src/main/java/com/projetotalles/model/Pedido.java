package com.projetotalles.model;

import java.time.LocalDate;

public class Pedido {

        private int id;
        private String descricao;
        private double valor;
        private LocalDate dataPedido;
        private int clienteId;

        public Pedido() {}

        public Pedido(int id, String descricao, double valor,
                      LocalDate dataPedido, int clienteId) {
            this.id = id;
            this.descricao = descricao;
            this.valor = valor;
            this.dataPedido = dataPedido;
            this.clienteId = clienteId;
        }

        // Getters e Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getDescricao() { return descricao; }
        public void setDescricao(String descricao) { this.descricao = descricao; }

        public double getValor() { return valor; }
        public void setValor(double valor) { this.valor = valor; }

        public LocalDate getDataPedido() { return dataPedido; }
        public void setDataPedido(LocalDate dataPedido) { this.dataPedido = dataPedido; }

        public int getClienteId() { return clienteId; }
        public void setClienteId(int clienteId) { this.clienteId = clienteId; }

        @Override
        public String toString() {
            return String.format("[%d] %s | R$ %.2f | %s | Cliente ID: %d",
                    id, descricao, valor, dataPedido, clienteId);
        }
    }

