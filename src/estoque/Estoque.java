package estoque;

import java.util.ArrayList;
import java.util.List;

public class Estoque {
	
	private static List<Produto> produtos = new ArrayList<>();
	private static Double saldoTotalEstoque = 0.0;

	public List<Produto> getProdutos() {
		return produtos;
	}

	public void setProduto(Produto produto) {
		produtos.add(produto);
	}
	
	public void imprimeSaldoTotalEstoque() {
		
		for(Produto produto : produtos) {
			saldoTotalEstoque += produto.getPrecoCusto() * produto.getQuantidade();
		}
		
		System.out.println("Saldo Total do Estoque a preço de custo: R$ " + saldoTotalEstoque);
	}	

}
