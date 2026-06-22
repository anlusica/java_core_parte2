package venda;

import estoque.Bateria;
import estoque.Estoque;
import estoque.Pneu;
import estoque.Produto;
import oficina.Servico;

public class VendaDeProduto {
	
	public static Integer qtdeVenda  = 0;
	public static Double receitaTotal = 0.0;
	public static Double lucroOficina = 0.0;
	
	public void registraVenda(Produto produto, Integer quantidade, Cliente cliente, Estoque estoque) {
		
		System.out.println();
		System.out.println("Registrando venda para o cliente: " + cliente.getNome());
		
		Produto prod = estoque.getProdutos().stream().filter(p -> p.getCodigo() == produto.getCodigo()).findFirst().orElse(null);

		if(quantidade <= prod.getQuantidade()) {
			prod.setQuantidade(prod.getQuantidade() - quantidade);
		
			if(produto instanceof Pneu pneu) {
				receitaTotal += pneu.getValorVenda() * quantidade;
			} else if (produto instanceof Bateria bateria) {
				receitaTotal += bateria.getValorVenda() * quantidade;
			}
			
			qtdeVenda++;
						
		} else {
			System.out.println("Erro: Estoque insuficiente para realizar a venda.");
		}
		
	}
	
	public void registraServico(Servico servico) {
		qtdeVenda++;
		receitaTotal += servico.getValor();
		lucroOficina += servico.getValor();
	}

	public void imprimeEstoque(Estoque estoque) {
		System.out.println();
		System.out.println("SALDO EM ESTOQUE: ");
		for(Produto produto: estoque.getProdutos()) {
			System.out.println("Produto: " + produto.getClass() + " - " + "Quantidade em estoque: " + produto.getQuantidade());
		}
	}
	
}
