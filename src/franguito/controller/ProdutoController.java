package franguito.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import franguito.model.Produto;
import franguito.repository.ProdutoRepository;

public class ProdutoController implements ProdutoRepository {
	private List<Produto> produtos = new ArrayList<>();
	
	int numero = 0;
	
	@Override
	public void listarTodas() {
		// TODO Auto-generated method stub
		//FOR IT
		 if (produtos.isEmpty()) {
			 System.out.println("Nenhum produto cadastrado.");
		 }else {
				for(var produtos : produtos) {
					produtos.exibirDetalhes();
					System.out.println("------------------");
					}	 
		 }
	}

	@Override
	public void cadastrar(Produto produto) {
        produtos.add(produto);
	}

	@Override
	public void atualizar(Produto produto) {

		var buscarProduto = buscarNaCollection(produto.getId());

		if (buscarProduto != null){
			produtos.set(produtos.indexOf(buscarProduto), produto);
			System.out.printf("\nO produto número %d  foi atualizado com sucesso!!%n", produtos.get(numero));
		}else {
			System.out.printf("\nO produto número %d não foi atualizada com sucesso!%n", numero);
			}
		
	}

	//@Override
	public void listarPorTitular(String nome) {
		
		List<Produto> listaTitulares = produtos.stream()
			.filter(c -> c.getNome().toUpperCase().contains(nome.toUpperCase()))
			.collect(Collectors.toList());
		if (listaTitulares.isEmpty()) {
			System.out.printf("\n Nenhum produto foi encontrado que possuam o nome: %s",nome);
		}else {
			
		for(var produto : produtos) {
			produto.exibirDetalhes();
		}
		}
		
	}

	@Override
	public void deletar(int numero) {
		// TODO Auto-generated method stub

		var produto = buscarNaCollection(numero);

		if (produto != null){
			if(produtos.remove(produto) == true) {
				System.out.printf("\nO produto número %d foi deletado com sucesso!%n", numero);
		}else {
			System.out.println("\nO Produto número: %d não foi encontrada!%,numero");
			}
		}
		
	}
	
	// Métodos auxiliares
		public int gerarNumero() {
			return ++ numero;
		}

		public Produto buscarNaCollection(int numero) {
			for(var produto : produtos) {
				if(produto.getId() == numero) {
					return produto;
				}
			}
			return null;
		}
}
