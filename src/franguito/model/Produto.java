package franguito.model;

public abstract class Produto {

	private int id;
	private String nome;
	private double preco;
	
	
	/** Método Construtor

	 * @param id
	 * @param nome
	 * @param preco
	 */
	
	public Produto(int id, String nome, double preco) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
	}

	/** Gerando automáticamente os Getters and Setters **/
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}
	
	//Método visualizar
	public void exibirDetalhes() {
		
		System.out.println("\n***************************************");
		System.out.println("detalhes do pedido");
		System.out.println("***************************************");
		System.out.println("Produto: " + nome + " | Preço: R$" + preco);
	}
	
}
