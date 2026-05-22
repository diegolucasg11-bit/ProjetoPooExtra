package com.projetotalles.service;

import com.google.gson.JsonObject;
import com.projetotalles.model.Cliente;
import com.projetotalles.repository.ClienteRepository;

import java.util.List;
import java.util.Scanner;

public class ClienteService {
    private final ClienteRepository repo = new ClienteRepository();
    private final ViaCepService viaCepService = new ViaCepService();
    private final Scanner sc;

    public ClienteService(Scanner sc) {
        this.sc = sc;
    }

    public void cadastrar() {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) { System.out.println("Nome obrigatório!"); return; }

        System.out.print("Email: ");
        String email = sc.nextLine().trim();
        if (!email.contains("@")) { System.out.println("Email inválido!"); return; }

        System.out.print("CEP (somente números): ");
        String cep = sc.nextLine().trim();

        // Integração ViaCEP
        JsonObject dados = viaCepService.buscarCep(cep);
        String endereco = "", cidade = "", uf = "";
        if (dados != null) {
            endereco = dados.get("logradouro").getAsString();
            cidade   = dados.get("localidade").getAsString();
            uf       = dados.get("uf").getAsString();
            System.out.println("Endereço encontrado: " + endereco + ", " + cidade + "/" + uf);
        } else {
            System.out.print("Endereço manual: ");
            endereco = sc.nextLine();
            System.out.print("Cidade: ");
            cidade = sc.nextLine();
            System.out.print("UF: ");
            uf = sc.nextLine();
        }

        Cliente c = new Cliente(0, nome, email, cep, endereco, cidade, uf);
        repo.salvar(c);
    }

    public void listar() {
        List<Cliente> lista = repo.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        lista.forEach(System.out::println);
    }

    public void atualizar() {
        listar();
        System.out.print("ID do cliente a atualizar: ");
        int id = lerInt();
        Cliente c = repo.buscarPorId(id);
        if (c == null) { System.out.println("Cliente não encontrado."); return; }

        System.out.print("Novo nome (" + c.getNome() + "): ");
        String nome = sc.nextLine().trim();
        if (!nome.isEmpty()) c.setNome(nome);

        System.out.print("Novo email (" + c.getEmail() + "): ");
        String email = sc.nextLine().trim();
        if (!email.isEmpty()) c.setEmail(email);

        repo.atualizar(c);
    }

    public void deletar() {
        listar();
        System.out.print("ID do cliente a deletar: ");
        int id = lerInt();
        repo.deletar(id);
    }

    private int lerInt() {
        while (true) {
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.print("Digite um número válido: ");
            }
        }
    }
}
