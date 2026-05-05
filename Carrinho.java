package appecomerce;

import java.util.Arrays;

public class Carrinho {
	private int quantidade;
	private Produto[] itens;
	private double desconto;
	private int chave;
	
	public Carrinho(int quantidade) {
		this.quantidade = quantidade;
		this.itens = new Produto[this.quantidade];
		this.desconto = 1.0;
		this.chave = 0;
	}
	
	public int getQuantidade() {
		return this.quantidade;
	}
	
	public Produto[] getItens() {
		return this.itens;
	}
	
	public double getDesconto() {
		return this.desconto;
	}
	
	public void setDesconto(double desconto) {
		this.desconto = desconto;
	}
	
	public String toString() {
		return Arrays.toString(itens) + " Desconto: " + desconto;
	}
	
	public void adicionarProduto(Produto item) {
		this.itens[this.chave] = item;
		this.chave++;
	}
	
	public void listarProdutos() {
		for (int i = 0; i < this.itens.length; i++) {
			System.out.println(this.itens[i]);
		}
	}
		
	public double calculaTotal() {
		double soma = 0.0;
		
		for (int i = 0; i < this.itens.length; i++) {
			soma += this.itens[i].getPreco();
		}
		
		return soma;
	}
	
}
