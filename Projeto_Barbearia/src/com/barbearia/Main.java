package com.barbearia;

import com.barbearia.service.ClienteService;
import com.barbearia.view.MenuCliente;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClienteService clienteService = new ClienteService();
        MenuCliente menuCliente = new MenuCliente(clienteService, scanner);

        int opcao;
        do {
            System.out.println("\n===== SISTEMA BARBEARIA =====");
            System.out.println("1 - Menu de Clientes");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> menuCliente.exibirMenu();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
