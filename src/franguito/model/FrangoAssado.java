package franguito.model;

// iniciando a Herança
public class FrangoAssado extends Produto{
    private String tamanho; // Ex: Inteiro, Meio, Porção


	/**
	 * @param id
	 * @param nome
	 * @param preco
	 * @param tamanho
	 */
	public FrangoAssado(int id, String nome, double preco, String tamanho) {
		super(id, nome, preco);
		this.tamanho = tamanho;}
	
	
	public String getTamanho() {
			return tamanho;
		}


		public void setTamanho(String tamanho) {
			this.tamanho = tamanho;
		}
	

	@Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Tamanho: " + tamanho);
	}

	
}
