package com.pedro.market.menus;

import java.util.Scanner;
import com.pedro.market.services.VendaService;
import com.pedro.market.services.EstoqueService;
import com.pedro.market.data.BancoVendas;

public class MenuVendas {

    public static void exibir() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n-- VENDAS --");
            System.out.println("1 - Registrar Venda");
						System.out.println("2 - Listar Vendas");
						System.out.println("3 - Listar Itens");
            System.out.println("0 - Voltar");
						System.out.println("Escolha uma opção: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                System.out.print("Item: ");
                String nome = scanner.nextLine();

                System.out.print("Quantidade: ");
                int qtd = scanner.nextInt();
                scanner.nextLine();

                System.out.print("CPF Cliente: ");
                String cpf = scanner.nextLine();

                VendaService.vender(nome, qtd, cpf);
            } else if (option == 2) {
							for (String i : BancoVendas.vendas) {
								System.out.println(i);
							} 
						} else if (option == 3) {
							EstoqueService.listar();
						} else if (option == 0) break;
						else System.out.println("Opção Inválida!");
        }
    }
}

