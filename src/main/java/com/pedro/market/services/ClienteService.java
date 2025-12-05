package com.pedro.market.services;

import com.pedro.market.data.BancoClientes;
import com.pedro.market.models.Cliente;

public class ClienteService {

    public static void cadastrar(String cpf) {
        BancoClientes.clientes.add(new Cliente(cpf));
    }

    public static void listar() {
        for (Cliente c : BancoClientes.clientes) {
            System.out.println("CPF: " + c.cpf + " | Valor gasto: R$" + c.valorGasto);
        }
    }
}
