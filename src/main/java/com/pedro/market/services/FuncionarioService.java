package com.pedro.market.services;

import com.pedro.market.models.Funcionario;
import com.pedro.market.data.BancoFuncionarios;

public class FuncionarioService {

    public static void cadastrar(String nome, String cargo, String funcao, double salario) {
        BancoFuncionarios.funcionarios.add(new Funcionario(nome, cargo, funcao, salario));
    }

    public static void listar() {
        for (Funcionario f : BancoFuncionarios.funcionarios) {
            System.out.println("Nome: " + f.nome + " | Cargo: " + f.cargo +
                    " | Função: " + f.funcao + " | Salário: " + f.salario);
        }
    }
}
