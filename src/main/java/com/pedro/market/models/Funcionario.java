package com.pedro.market.models;

public class Funcionario {
	public String nome;
	public String cargo;
  public String funcao;
  public double salario;

  public Funcionario(String nome, String cargo, String funcao, double salario) {
		this.nome = nome;
    this.cargo = cargo;
    this.funcao = funcao;
    this.salario = salario;
  }
}
