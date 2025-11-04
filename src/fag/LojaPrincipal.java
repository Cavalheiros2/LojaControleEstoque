package fag;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import fag.Objetos.Notas;
import fag.Objetos.Produto;

public class LojaPrincipal {
	static Scanner ler=new Scanner(System.in);
	static List<Produto> produtosLoja = new ArrayList<>();
	static List<Produto> carrinhoCompras = new ArrayList<>();
	static List<Notas> notasCaixa = new ArrayList<>();
	static List<Notas> troco = new ArrayList<>();
	
	public static void main(String[] args) {
		
		popularCaixa();
		popularLoja();
		mostrarMenu();
		
	}
	
	public static void mostrarMenu() {
		int escolha=0;
		while(escolha!=5) {
			System.out.println("-----Menu-----");
			System.out.println("1-Cadastrar produtos");
			System.out.println("2-Listar produtos");
			System.out.println("3-Realizar venda");
			System.out.println("4-Exibir saldo do caixa e quantidade de notas");
			System.out.println("5-Sair");
			escolha=ler.nextInt();
			ler.nextLine();
			validarEscolha(escolha);
		}
	}
	
	public static void validarEscolha(int escolha) {
		switch (escolha){
		case 1:
			cadastrarProduto();
			break;
		case 2:
			listarProdutos();
			break;
		case 3:
			realizarCompra();
			break;
		case 4:
			listarNotas();
			break;
		case 5:
			System.out.println("Obrigado por usar nosso sistema❤");
			break;
		default:
			System.out.println("Escolha uma opção válida");
		}
	}
	
	public static void realizarCompra() {
		int x=1,escolhap=0,qtd=0;
		while(x!=2) {
			listarProdutos();
			System.out.println("Escolha um produto que deseja comprar:");
			escolhap=ler.nextInt();
			ler.nextLine();
			
			if(escolhap>produtosLoja.size()) {
				System.out.println("Produto não encontrado");
				return;
			}
			
			System.out.println("Qual a quantia que deseja comprar desse produto?");
			qtd=ler.nextInt();
			ler.nextLine();
			
			if(qtd>produtosLoja.get(escolhap-1).getQuantidade()) {
				System.out.println("Quantidade inválida");
				return;
			}else {
				int quantini=produtosLoja.get(escolhap-1).getQuantidade();
				produtosLoja.get(escolhap-1).setQuantidade(quantini-qtd);
			}
			
			if(!containsByName(produtosLoja.get(escolhap-1).getNome())) {
				Produto carrinhos = new Produto(produtosLoja.get(escolhap-1).getPreco(),produtosLoja.get(escolhap-1).getNome(),qtd);
				carrinhoCompras.add(carrinhos);
			}else {
				for (int i = 0; i < carrinhoCompras.size(); i++) {
					if(carrinhoCompras.get(i).getNome().equals(produtosLoja.get(escolhap-1).getNome())) {
						int quanteatual=carrinhoCompras.get(i).getQuantidade();
						carrinhoCompras.get(i).setQuantidade(quanteatual+qtd);
					}
				}
			}
			
			listarCarrinho();
			
			System.out.println("Deseja realizar outra compra [1]Sim [2]Não");
			x=ler.nextInt();
			ler.nextLine();
			
			if(x==1) {
				
			}else {
				if(x!=2) {
					devolucaoProdPrateleira();
					System.out.println("Opção inválida");
					return;
				}
			}
		}
		pagamento();
	}
	
	public static void pagamento() {
		double valorT=0, valorP=0,trocoC=0;
		int qtd=0;
		//CalcularValorCompra
		for (int i = 0; i < carrinhoCompras.size(); i++) {
			valorT+=carrinhoCompras.get(i).getQuantidade()*carrinhoCompras.get(i).getPreco();
		}
		System.out.printf("O valor total da compra foi de %.2f\n",valorT);
		System.out.println("OBS:O valor deve ser igual ou maior o Valor total da compra");
		System.out.println("Qual a quantia de dinheiro que deseja pagar?");
		valorP=ler.nextDouble();
		
		if(valorP>=valorT) {
			trocoC=valorP-valorT;
		}else {
			devolucaoProdPrateleira();
			System.out.println("Valor inserido é considerado inválido pelo sistema");
			return;
		}
		
		double auxTroc=trocoC;
		
		//VerificarSeÉPossivelDarTrocoParte1
		for(int i=0;i<notasCaixa.size();i++) {
			for(int x=0;x<notasCaixa.get(i).getQuantidade();x++) {
				if(auxTroc%notasCaixa.get(i).getValor()==0) {
					auxTroc=auxTroc-notasCaixa.get(i).getValor();
				}
			}
		}
		
		//VerificarSeÉPossivelDarTrocoParte2
		if(auxTroc>0) {
			devolucaoProdPrateleira();
			System.out.println("O caixa não tem dinheiro para o troco");
			return;
		}else {
			//CalcularTroco
			for(int i=0;i<notasCaixa.size();i++) {
				qtd=0;
				while(trocoC>=notasCaixa.get(i).getValor()&& qtd<notasCaixa.get(i).getQuantidade()) {
					if(trocoC>=notasCaixa.get(i).getValor()){
						trocoC=trocoC-notasCaixa.get(i).getValor();	
						qtd++;
						if(!containsByValor(notasCaixa.get(i).getValor())) {
							Notas nota = new Notas(qtd,notasCaixa.get(i).getValor());
							troco.add(nota);
						}else {
							for(int x=0;x<troco.size() ;x++) {
								if(troco.get(x).getValor()==(notasCaixa.get(i).getValor())) {
									troco.get(x).setQuantidade(qtd);
								}
							}
						}
					}	
				}
				 notasCaixa.get(i).setQuantidade(notasCaixa.get(i).getQuantidade() - qtd);
			}
		}
		
		System.out.println("Seu troco é:");
		for( int i=0;i<troco.size();i++) {
			System.out.printf("Quantidade de Nota(s):%d Valor:%d\n",troco.get(i).getQuantidade(),troco.get(i).getValor());
		}
		carrinhoCompras.clear();
		System.out.println("Obrigado por comprar conosco❤");
	}
	
	public static void devolucaoProdPrateleira() {
		for (Produto produtoC : carrinhoCompras) {
			for (Produto produtoL : produtosLoja) {
				if(produtoC.getNome().equals(produtoL.getNome())) {
					int quantcar = produtoC.getQuantidade();
					int quantloja=produtoL.getQuantidade();
					produtoL.setQuantidade(quantcar+quantloja);
				}
			}
		}
		carrinhoCompras.clear();
	}

	public static void listarProdutos() {
		for (int i = 0; i < produtosLoja.size(); i++) {
			System.out.printf("Produto %d-", i+1);
			produtosLoja.get(i).mostrarProduto();
		}
	}
	
	private static void listarCarrinho() {
		for (int i = 0; i < carrinhoCompras.size(); i++) {
			System.out.printf("Produto - Carrinho: %d - ",i+1);
			carrinhoCompras.get(i).mostrarProduto();
		}

	}
			
	
	public static void listarNotas() {
		int saldot=0;
		for (int i = 0; i < notasCaixa.size(); i++) {
			System.out.printf("Nota %d-", i+1);
			notasCaixa.get(i).mostrarNotas();
			saldot=saldot+(notasCaixa.get(i).getQuantidade()*notasCaixa.get(i).getValor());
		}
		System.out.printf("O saldo total da loja atualmente é : %d\n",saldot);
	}

	public static void cadastrarProduto() {
		Produto produto = new Produto();
		System.out.println("Digite o nome do produto:");
		produto.setNome(ler.nextLine());

		for(int i=0;i<produtosLoja.size();i++) {
			if(produto.getNome().equalsIgnoreCase(produtosLoja.get(i).getNome())) {
				System.out.println("Esse produto já existe no sistema");
				return;
			}
		}
		
		System.out.println("Digite o preço do produto:");
		produto.setPreco(ler.nextDouble());
		System.out.println("Digite a quantidade de produtos que deseja adicionar:");
		produto.setQuantidade(ler.nextInt());
		ler.nextLine();
		produtosLoja.add(produto);
	}
	
	public static void popularCaixa() {
		Notas notaum=new Notas(5,50);
		Notas notadois=new Notas(5,20);
		Notas notatres=new Notas(5,10);
		notasCaixa.add(notaum);
		notasCaixa.add(notadois);
		notasCaixa.add(notatres);
	
	}
	
	public static void popularLoja() {
		Produto produtoUm=new Produto(2,"Ovo",30);
		Produto produtoDois=new Produto(5,"Maça",30);
		Produto produtoTres=new Produto(1.5,"Pão",30);
		produtosLoja.add(produtoUm);
		produtosLoja.add(produtoDois);
		produtosLoja.add(produtoTres);
	}
	
	public static boolean containsByName(String nome) {
		for (Produto produto : carrinhoCompras) {
			if(produto.getNome() == nome) {
				return true;
			}
		}
		return false;
	}
	
	public static boolean containsByValor(int valor) {
		for (Notas notasL : troco) {
			if(notasL.getValor() == valor) {
				return true;
			}
		}
		return false;
	}
}
