package fag.Objetos;

public class Notas {
	private int quantidade;
	private int valor;
	
	public Notas() {
		
	}
	
	public Notas(int quantidade, int valor) {
		setQuantidade(quantidade);
		setValor(valor);
	}
	
	public int getValor() {
		return valor;
	}
	public void setValor(int valor) {
		if(valor>0) {
			this.valor = valor;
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
	
	public void mostrarNotas() {
		System.out.printf("Quantidade: %d - Valor: %d\n",quantidade,valor);
	}
	
}
