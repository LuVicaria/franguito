package franguito;

import java.util.InputMismatchException;
import java.util.Scanner;
import franguito.util.Cores;

public class Menu {
	private static final Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		int opcao;
		// criarContasTeste();
		while (true) {

			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("           Franguito: o sabor que abraça!            ");
			System.out.println("                                                     ");
			System.out.println("*****************************************************");
			System.out.println("                                                     ");
			System.out.println("            1 - Cadastrar produtos	'	             ");
			System.out.println("            2 - Listar Produtos		                 ");
			System.out.println("            3 - Fazer pedido		                 ");
			System.out.println("            4 - Finalizar Pedido		             ");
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
				System.out.println("\nDigite um número inteiro entre 0 e 4");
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
					 System.out.println("Nome do produto: ");
	                    String nome = teclado.nextLine();
	                    System.out.println("Preço: R$ ");
	                    double preco = teclado.nextDouble();
	                    teclado.nextLine(); // Limpa o buffer
	                    System.out.println("Tipo (Frango ou Acompanhamento): ");
	                    String tipo = teclado.nextLine();

	                    System.out.println("Produto cadastrado: " + nome + " | R$" + preco + " | Tipo: " + tipo);
	                    // Adicionar à lista de produtos
					
					keyPress();
					break;
				case 2:
                    System.out.println("Você escolheu listar os produtos.\n");
                    // listarProdutos();
					keyPress();
					break;
				case 3:
					System.out.println("Você escolheu fazer um pedido.\n");
                    // fazerPedido();
					keyPress();
					break;
				case 4:
					 System.out.println("Você escolheu finalizar o pedido.\n");
	                 // finalizarPedido();
					keyPress();
					break;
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
}
