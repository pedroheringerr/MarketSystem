package com.pedro.market.menus;

import java.util.Scanner;
import com.pedro.market.services.EstoqueService;

public class MenuEstoque {

    public static void exibir() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n-- ESTOQUE --");
            System.out.println("1 - Cadastrar Item");
            System.out.println("2 - Listar Itens");
            System.out.println("0 - Voltar");
						System.out.println("Escolha uma opção: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Quantidade: ");
                int qtd = scanner.nextInt();

                System.out.print("Preço compra: ");
                double pc = scanner.nextDouble();

                System.out.print("Preço venda: ");
                double pv = scanner.nextDouble();

                EstoqueService.cadastrar(nome, qtd, pc, pv);
            }
            else if (option == 2) {
                EstoqueService.listar();
            }
            else if (option == 0) break;
            else System.out.println("Opção Inválida!");
        }
    }
}
