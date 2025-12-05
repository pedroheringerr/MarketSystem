package com.pedro.market.menus;

import java.util.Scanner;
import com.pedro.market.services.FuncionarioService;

public class MenuFuncionarios {

    public static void exibir() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n-- FUNCIONÁRIOS --");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("0 - Voltar");
						System.out.println("Escolha uma opção: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Cargo: ");
                String cargo = scanner.nextLine();

                System.out.print("Função: ");
                String funcao = scanner.nextLine();

                System.out.print("Salário: ");
                double salario = scanner.nextDouble();

                FuncionarioService.cadastrar(nome, cargo, funcao, salario);
            }
            else if (option == 2) {
                FuncionarioService.listar();
            }
            else if (option == 0) break;
            else System.out.println("Opção inválida!");
        }
    }
}

