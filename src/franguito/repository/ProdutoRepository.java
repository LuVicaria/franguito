package franguito.repository;

import franguito.model.Produto;

public interface ProdutoRepository {

	// Métodos do CRUD - Consulta/Cadastrar e atualizar/Deletar
		public void listarTodas();
		// objeto do tipo conta - necessário importar a Classe conta
		public void cadastrar(Produto produto);
		public void atualizar(Produto produto);
		public void procurarPorNumero (int numero);
		public void deletar (int numero);
		
}
