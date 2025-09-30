package franguito.model;

public class Acompanhamento extends Produto {
    private String tipo; // Ex.: "Batatas" ou "Mandioca"
    
	 /**
	 * @param id
	 * @param nome
	 * @param preco
	 * @param tipo
	 */
	public Acompanhamento(int id, String nome, double preco, String tipo) {
		super(id, nome, preco);
		this.tipo = tipo;
	}

	 public String getTipo() {
		return tipo;
	}

	 public void setTipo(String tipo) {
		 this.tipo = tipo;
	 }

	 @Override
	    public void exibirDetalhes() {
	        super.exibirDetalhes();
	        System.out.println("Tipo de acompanhamento: " + tipo);
	    }	  
}
