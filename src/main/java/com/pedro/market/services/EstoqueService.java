package com.pedro.market.services;

import com.pedro.market.data.BancoEstoque;
import com.pedro.market.models.Estoque;

public class EstoqueService {

    public static void cadastrar(String nome, int qtd, double compra, double venda) {
        BancoEstoque.itens.add(new Estoque(nome, qtd, compra, venda));
    }

    public static void listar() {
        for (Estoque item : BancoEstoque.itens) {
            System.out.println(item.nome + " | Qtd: " + item.quantidade + " | R$" + item.precoVenda);
        }
    }
}
