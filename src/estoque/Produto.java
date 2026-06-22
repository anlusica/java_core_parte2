package estoque;

public class Produto {
	
	private Integer codigo;
	private Double precoCusto;
	private Integer quantidade;
	
	public Produto(Integer codigo, Double precoCusto, Integer quantidade) {
		this.codigo = codigo;
		this.precoCusto = precoCusto;
		this.quantidade = quantidade;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}

	public Double getPrecoCusto() {
		return precoCusto;
	}

	public void setPrecoCusto(Double precoCusto) {
		this.precoCusto = precoCusto;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

}
