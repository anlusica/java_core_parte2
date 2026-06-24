package estoque;

public class Bateria extends Produto {
	
	private Double precoVenda;
		
	public Bateria(Integer codigo, Double precoCusto, Integer quantidade) {
		super(codigo, precoCusto, quantidade);
		this.precoVenda = precoCusto * 2;
	}

	@Override
	public Double getPrecoVenda() {
		return precoVenda;
	}	
	
}
