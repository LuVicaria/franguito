package franguito.repository;

import franguito.model.Produto;

public interface ProdutoRepository {

	// Métodos do CRUD - Consulta/Cadastrar e atualizar/Deletar
		public void listarTodas();
		public void cadastrar(Produto produto);
		public void atualizar(Produto produto);
		public void listarPorTitular (String nome);
		public void deletar (int numero);
		
}
