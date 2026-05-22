package com.projetotalles.service;

import com.projetotalles.model.Pedido;
import com.projetotalles.repository.PedidoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class PedidoService {
    private final PedidoRepository repo = new PedidoRepository();
    private final Scanner sc;

    public PedidoService(Scanner sc) { this.sc = sc; }

    public void cadastrar() {
        System.out.print("ID do cliente: ");
        int clienteId = lerInt();

        System.out.print("Descrição do pedido: ");
        String descricao = sc.nextLine().trim();
        if (descricao.isEmpty()) { System.out.println("Descrição obrigatória!"); return; }

        System.out.print("Valor (ex: 99.90): ");
        double valor = lerDouble();

        Pedido p = new Pedido(0, descricao, valor, LocalDate.now(), clienteId);
        repo.salvar(p);
    }

    public void listar() {
        List<Pedido> lista = repo.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }
        lista.forEach(System.out::println);
    }

    public void atualizar() {
        listar();
        System.out.print("ID do pedido a atualizar: ");
        int id = lerInt();
        Pedido p = repo.buscarPorId(id);
        if (p == null) { System.out.println("Pedido não encontrado."); return; }

        System.out.print("Nova descrição (" + p.getDescricao() + "): ");
        String desc = sc.nextLine().trim();
        if (!desc.isEmpty()) p.setDescricao(desc);

        System.out.print("Novo valor (" + p.getValor() + "): ");
        String valStr = sc.nextLine().trim();
        if (!valStr.isEmpty()) {
            try { p.setValor(Double.parseDouble(valStr)); }
            catch (NumberFormatException e) { System.out.println("Valor inválido, mantendo o atual."); }
        }

        repo.atualizar(p);
    }

    public void deletar() {
        listar();
        System.out.print("ID do pedido a deletar: ");
        int id = lerInt();
        repo.deletar(id);
    }

    private int lerInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Número inválido, tente novamente: "); }
        }
    }

    private double lerDouble() {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Valor inválido, tente novamente: "); }
        }
    }
}
