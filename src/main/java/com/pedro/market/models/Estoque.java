package com.pedro.market.models;

public class Estoque {
    public String nome;
    public int quantidade;
    public double precoCompra;
    public double precoVenda;

    public int totalVendido = 0;

    public Estoque(String nome, int quantidade, double precoCompra, double precoVenda) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.precoCompra = precoCompra;
        this.precoVenda = precoVenda;
    }
}
