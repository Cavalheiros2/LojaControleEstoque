package fag.Objetos;

public class Produto {
	private String nome;
	private int quantidade;
	private double preco;
	
	public Produto() {
		
	}
	
	public Produto(double preco, String nome,int quantidade) {
		setPreco(preco);
		setNome(nome);
		setQuantidade(quantidade);
	}
	
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		if(preco>0) {
			this.preco = preco;
		}
	}
	
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		if(quantidade>=0) {
			this.quantidade = quantidade;
		}
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}	
	}
	public void mostrarProduto() {
		System.out.printf("Nome: %s - Preço: %.2f - Quantidade: %d\n",nome,preco,quantidade);
	}
}
