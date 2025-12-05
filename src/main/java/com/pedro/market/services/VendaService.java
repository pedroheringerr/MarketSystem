package com.pedro.market.services;

import com.pedro.market.data.*;
import com.pedro.market.models.*;

public class VendaService {

    public static void vender(String nomeItem, int qtd, String cpfCliente) {
        for (Estoque item : BancoEstoque.itens) {
            if (item.nome.equalsIgnoreCase(nomeItem)) {

                if (item.quantidade < qtd) {
                    System.out.println("Estoque insuficiente!");
                    return;
                }
								for (Cliente cliente : BancoClientes.clientes) {
									if (cliente.cpf.equals(cpfCliente)) {
													
										item.quantidade -= qtd;
										item.totalVendido += qtd;

										double total = qtd * item.precoVenda;

										for (Cliente c : BancoClientes.clientes) {
												if (c.cpf.equals(cpfCliente)) {
														c.valorGasto += total;
												}
										}

										BancoVendas.vendas.add("Venda: " + nomeItem + " x" + qtd + " = R$" + total);

										System.out.println("Venda registrada!");
										return;

									}
									System.out.println("Não existe cliente com esse CPF.");
									return;
								}
            }
        }

        System.out.println("Item não encontrado.");
    }
}
