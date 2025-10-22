package com.barbearia.view;

import com.barbearia.service.ClienteService;
import com.barbearia.model.Cliente;
import java.util.Scanner;

public class MenuCliente {
    private ClienteService clienteService;
    private Scanner scanner;

    public MenuCliente(ClienteService clienteService, Scanner scanner) {
        this.clienteService = clienteService;
        this.scanner = scanner;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== MENU CLIENTES =====");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Buscar Cliente por ID");
            System.out.println("4 - Editar Cliente");
            System.out.println("5 - Remover Cliente");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> editar();
                case 5 -> remover();
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        clienteService.cadastrarCliente(nome, telefone);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Clientes ---");
        for (Cliente c : clienteService.listarClientes()) {
            System.out.println(c);
        }
    }

    private void buscar() {
        System.out.print("Digite o ID do cliente: ");
        int id = scanner.nextInt();
        Cliente cliente = clienteService.buscarCliente(id);
        if (cliente != null) {
            System.out.println("Encontrado: " + cliente);
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    private void editar() {
        System.out.print("ID do cliente a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Novo telefone: ");
        String telefone = scanner.nextLine();

        if (clienteService.editarCliente(id, nome, telefone)) {
            System.out.println("Cliente atualizado!");
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    private void remover() {
        System.out.print("ID do cliente a remover: ");
        int id = scanner.nextInt();
        if (clienteService.removerCliente(id)) {
            System.out.println("Cliente removido!");
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }
}
