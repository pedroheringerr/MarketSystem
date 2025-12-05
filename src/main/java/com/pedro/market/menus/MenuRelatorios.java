package com.pedro.market.menus;

import com.pedro.market.data.*;
import com.pedro.market.models.*;

public class MenuRelatorios {

    public static void exibir() {
        System.out.println("\n-- RELATÓRIOS --");

        double lucroTotal = 0;

        for (Estoque item : BancoEstoque.itens) {
            double lucroItem = item.totalVendido * (item.precoVenda - item.precoCompra);
            lucroTotal += lucroItem;
        }

        System.out.println("Lucro total: R$" + lucroTotal);

        System.out.println("\nItens mais vendidos:");
        for (Estoque item : BancoEstoque.itens) {
            if (item.totalVendido > 0) {
                System.out.println(item.nome + " — Vendidos: " + item.totalVendido);
            }
        }

        System.out.println("\nVendas registradas:");
        for (String i : BancoVendas.vendas) {
            System.out.println(i);
        }
    }
}
