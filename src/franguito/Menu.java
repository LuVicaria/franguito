package franguito;

//import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import franguito.controller.ProdutoController;
import franguito.model.Acompanhamento;
import franguito.model.FrangoAssado;
import franguito.model.Produto;
import franguito.util.Cores;


public class Menu {
	private static final Scanner teclado = new Scanner(System.in);
	public static final ProdutoController controller = new ProdutoController();
	
	public static void main(String[] args) {
	//	ArrayList<Produto> produtos = new ArrayList<>();
		/*Teste
		Produto p1 = new FrangoAssado(1,"Frango Assado", 50, "Grande");
		p1.exibirDetalhes();

		Produto p2 = new FrangoAssado(2,"Frango a passarinho", 30, "Batatas");
		p2.exibirDetalhes();

		Produto pp2 = new Acompanhamento(2,"Frango a passarinho", 30, "Mandioca");
		pp2.exibirDetalhes();*/
		
		int opcao;
		
		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("           Franguito: o sabor que abraça!            ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar produtos		             ");
			System.out.println("            2 - Listar produtos		      	         ");
			System.out.println("            3 - Fazer pedido		                 ");
			System.out.println("            4 - Finalizar pedido		             ");
			System.out.println("            5 - Deletar produto		                 ");
			System.out.println("            6 - Atualizar produto	                 ");
			System.out.println("            7 - Pesquisar por nome do produto	     ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("Entre com a opção desejada:                          ");
			System.out.println("                                                     ");
			
			
			try {
				opcao = teclado.nextInt();
				teclado.nextLine();
			}catch(InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 7");
				teclado.nextLine();
			}
			if (opcao == 0) {
				System.out.println("\nSaindo... Obrigado por visitar o Franguito!");
				sobre();
                 teclado.close();
				System.exit(0);
			}

			switch (opcao) {
				case 1:
					System.out.println("\"=== Cadastro de Produto ===\"\n");
					cadastrar();
					keyPress();
					break;
				case 2:
                    System.out.println("Você escolheu listar os produtos.\n");
                    listarProdutos();
					keyPress();
					break;
				case 3:
					System.out.println("Você escolheu fazer um pedido.\n");
                    fazerPedido();
					keyPress();
					break;
				case 4:
					 System.out.println("Você escolheu finalizar o pedido.\n");
	                 finalizarPedido();
					keyPress();
					break;
				case 5:
					 System.out.println("Você escolheu deletar o produto.\n");
					deletarProduto();
					keyPress();
				case 6:
					 System.out.println("Você escolheu atualizar o produto.\n");
					atualizarProduto();
					keyPress();
				case 7:
					 System.out.println("Você escolheu Pesquisar o produto por Nome.\n");
					 procurarPorNome();
					keyPress();
				default:
					System.out.println("Opção inválida. Tente novamente.\n");
					keyPress();
					break;
			}
	}
	
	}
	// Métodos
	// Sobre a desenvolvedora :)
		public static void sobre() {
			System.out.println("\n*********************************************************");
			System.out.println("Projeto Desenvolvido por: ");
			System.out.println("Luana Vicaria");
			System.out.println("https://github.com/LuVicaria/franguito");
			System.out.println("*********************************************************");
		}
		public static void keyPress() {
			System.out.println(Cores.TEXT_RESET + "\n\nPressione enter para continuar...");
			teclado.nextLine();
		}
	//Cadastrar produtos
		private static void cadastrar() {
		
			System.out.print("Tipo (1 - Frango Assado | 2 - Acompanhamento): ");
			int tipo = teclado.nextInt();
			teclado.nextLine();

			System.out.print("Nome do produto: ");
			String nome = teclado.nextLine();

			System.out.print("Preço: R$ ");
			double preco = teclado.nextDouble();
			teclado.nextLine();

			Produto produto;

			if (tipo == 1) {
				System.out.print("Tamanho (Inteiro, Meio, Porção): ");
				String tamanho = teclado.nextLine();
				produto = new FrangoAssado(controller.gerarNumero(), nome, preco, tamanho);
			} else if (tipo == 2) {
				System.out.print("Tipo de acompanhamento (Batatas ou Mandioca): ");
				String tipoAcomp = teclado.nextLine();
				produto = new Acompanhamento(controller.gerarNumero(), nome, preco, tipoAcomp);
			} else {
				System.out.println("Tipo inválido.");
				return;
			}
			
		controller.cadastrar(produto);
       System.out.println("Produto cadastrado com sucesso!");
		}
		//Listar Produtos
		private static void listarProdutos() {

	        controller.listarTodas();
	           
	    }
		
		private static void fazerPedido() {
	        System.out.println("Função de fazer pedido ainda não implementada.");
	        // Montar posteriormente - carrinho
	    }

	    private static void finalizarPedido() {
	        System.out.println("Função de finalizar pedido ainda não implementada.");
	        // montar posteriormente - Exibir resumo
	    }
	    //deletarProduto
		private static void deletarProduto() {
			System.out.print("Digite o número do Produto: ");
			int numero = teclado.nextInt();
			teclado.nextLine();
		
			Produto produto = controller.buscarNaCollection(numero);
		
		if(produto != null) {
		
			System.out.print("\nTem certeza que deseja excluir o produto? (S/N): ");
			String confirmacao = teclado.nextLine();
			
			if(confirmacao.equalsIgnoreCase("S")) {
				controller.deletar(numero);
			}else {
				System.out.println("\nOperação cancelada!");
			}
			
		}else {
			System.out.printf("\no produto número %d não foi encontrado!", numero);
			}
		}
		
		private static void atualizarProduto() {
			System.out.print("Digite o número do produto: ");
			int numero = teclado.nextInt();
			teclado.nextLine();
			
			Produto produto = controller.buscarNaCollection(numero);
			
			if(produto != null) {
			
				String nome = produto.getNome();
				double preco = produto.getPreco();
		
				System.out.printf("Produto atual: %s\nNovo produto (pressione ENTER para manter): ", nome);
				String entrada = teclado.nextLine();
				nome = entrada.isEmpty() ? nome : entrada;

				System.out.printf("Preço atual: R$ %.2f\nNovo preço (pressione ENTER para manter): ", preco);
				entrada = teclado.nextLine();
				preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(',', '.'));	
				
				}else {
					System.out.printf("\nA conta número %d não foi encontrada!\n", numero);
				}
			}
		private static void procurarPorNome() {
			System.out.print("Digite o nome do produto: ");
			String nome = teclado.next();
			
			controller.listarPorTitular(nome);
		}
}	
