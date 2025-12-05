package com.pedro.market.menus;

import java.util.Scanner;
import com.pedro.market.services.ClienteService;

public class MenuClientes {

    public static void exibir() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n-- CLIENTES --");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("0 - Voltar");
						System.out.println("Escolha uma opção: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                ClienteService.cadastrar(cpf);
            }
            else if (option == 2) {
                ClienteService.listar();
            }
            else if (option == 0) break;
						else System.out.println("Opção Inválida!");
        }
    }
}
