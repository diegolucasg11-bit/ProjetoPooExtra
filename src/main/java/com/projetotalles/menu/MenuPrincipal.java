package com.projetotalles.menu;

import com.projetotalles.service.ClienteService;
import com.projetotalles.service.PedidoService;

import java.util.Scanner;

public class MenuPrincipal {
    private final Scanner sc = new Scanner(System.in);
    private final ClienteService clienteService = new ClienteService(sc);
    private final PedidoService pedidoService   = new PedidoService(sc);

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n========= SISTEMA DE CLIENTES E PEDIDOS =========");
            System.out.println("--- CLIENTES ---");
            System.out.println("1. Cadastrar cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Atualizar cliente");
            System.out.println("4. Deletar cliente");
            System.out.println("--- PEDIDOS ---");
            System.out.println("5. Cadastrar pedido");
            System.out.println("6. Listar pedidos");
            System.out.println("7. Atualizar pedido");
            System.out.println("8. Deletar pedido");
            System.out.println("0. Sair");
            System.out.print("Opção: ");

            opcao = lerInt();

            switch (opcao) {
                case 1 -> clienteService.cadastrar();
                case 2 -> clienteService.listar();
                case 3 -> clienteService.atualizar();
                case 4 -> clienteService.deletar();
                case 5 -> pedidoService.cadastrar();
                case 6 -> pedidoService.listar();
                case 7 -> pedidoService.atualizar();
                case 8 -> pedidoService.deletar();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private int lerInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Digite um número: "); }
        }
    }
}
