package com.barbearia.view;

import com.barbearia.service.ServicoService;
import com.barbearia.model.Servico;
import java.util.Scanner;

public class MenuServico {
    private ServicoService servicoService;
    private Scanner scanner;

    public MenuServico(ServicoService servicoService, Scanner scanner) {
        this.servicoService = servicoService;
        this.scanner = scanner;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== MENU SERVIÇOS =====");
            System.out.println("1 - Cadastrar Serviço");
            System.out.println("2 - Listar Serviços");
            System.out.println("3 - Buscar Serviço por ID");
            System.out.println("4 - Editar Serviço");
            System.out.println("5 - Remover Serviço");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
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
        System.out.print("Nome do serviço: ");
        String nome = scanner.nextLine();
        System.out.print("Preço (R$): ");
        double preco = scanner.nextDouble();
        System.out.print("Duração (minutos): ");
        int duracao = scanner.nextInt();
        scanner.nextLine();

        servicoService.cadastrarServico(nome, preco, duracao);
        System.out.println("Serviço cadastrado com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Serviços ---");
        for (Servico s : servicoService.listarServicos()) {
            System.out.println(s);
        }
    }

    private void buscar() {
        System.out.print("ID do serviço: ");
        int id = scanner.nextInt();
        Servico servico = servicoService.buscarServico(id);
        if (servico != null) {
            System.out.println("Encontrado: " + servico);
        } else {
            System.out.println("Serviço não encontrado.");
        }
    }

    private void editar() {
        System.out.print("ID do serviço a editar: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();
        System.out.print("Novo preço (R$): ");
        double preco = scanner.nextDouble();
        System.out.print("Nova duração (minutos): ");
        int duracao = scanner.nextInt();
        scanner.nextLine();

        if (servicoService.editarServico(id, nome, preco, duracao)) {
            System.out.println("Serviço atualizado!");
        } else {
            System.out.println("Serviço não encontrado.");
        }
    }

    private void remover() {
        System.out.print("ID do serviço a remover: ");
        int id = scanner.nextInt();
        if (servicoService.removerServico(id)) {
            System.out.println("Serviço removido!");
        } else {
            System.out.println("Serviço não encontrado.");
        }
    }
}

