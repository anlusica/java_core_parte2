package estoque;

public class Pneu extends Produto {
	
	private Double precoVenda;

	public Pneu(Integer codigo, Double precoCusto, Integer quantidade) {
		super(codigo, precoCusto, quantidade);
		this.precoVenda = precoCusto * 3;
	}

	public Double getValorVenda() {
		return precoVenda;
	}	
	
}
