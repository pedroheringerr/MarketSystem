package com.pedro.market;

import java.util.Scanner;
import com.pedro.market.menus.*;
import com.pedro.market.services.EstoqueService;

public class App {
  public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
    EstoqueService.cadastrar("Requeijão", 10, 5, 12);
    EstoqueService.cadastrar("Coca-Cola 1L", 7, 3, 8);
    EstoqueService.cadastrar("Pepsi 1L", 9, 2, 6);
    EstoqueService.cadastrar("Arroz 1Kg", 15, 3, 7);

		while (true) {
			System.out.println("\n--- MENU PRINCIPAL ---");
			System.out.println("1. Módulo Funcionários");
			System.out.println("2. Módulo Estoque");
			System.out.println("3. Módulo Vendas");
			System.out.println("4. Módulo Clientes");
			System.out.println("5. Relatórios e Financeiro");
			System.out.println("0. Sair");
			System.out.print("Escolha uma opção: ");
			
			int option = scanner.nextInt();

			if (option == 1) MenuFuncionarios.exibir();
			else if (option == 2) MenuEstoque.exibir();
			else if (option == 3) MenuVendas.exibir();
			else if (option == 4) MenuClientes.exibir();
			else if (option == 5) MenuRelatorios.exibir();
			else if (option == 0) {
				System.out.println("Sistema Encerrado.");
				break;
			} else {
				System.out.println("Opção inválida!");
			}
		}
	}
}
