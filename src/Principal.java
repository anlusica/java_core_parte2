

import estoque.Bateria;
import estoque.Estoque;
import estoque.Pneu;
import estoque.Produto;
import oficina.Alinhamento;
import oficina.Balanceamento;
import oficina.Funcionario;
import oficina.Oficina;
import oficina.Servico;
import oficina.TrocaOleo;
import venda.Cliente;
import venda.VendaDeProduto;

public class Principal {

	public static void main(String[] args) {
		
		imprimeLinha("ATIVIDADES 1, 2 E 3");
		
		Oficina oficina = new Oficina(1, "OFICINA MENOR PREÇO", "DE SEGUNDA A SEXTA DAS 8H ÀS 17H");
		
		Servico alinhamento = new Alinhamento(1, 100.0, 1);
		Servico balanceamento = new Balanceamento(1, 80.0, 1);
		Servico trocaDeOleo = new TrocaOleo(1, 180.0, 1);
		
		oficina.setServico(alinhamento);
		oficina.setServico(balanceamento);
		oficina.setServico(trocaDeOleo);

		Funcionario funcionario1 = new Funcionario(1, "João", 1.300, true);
		Funcionario funcionario2 = new Funcionario(2, "José", 1.300, true);
		Funcionario funcionario3 = new Funcionario(3, "Carlos", 1.300, false);
		Funcionario funcionario4 = new Funcionario(4, "Rodrigo", 1.300, false);
		Funcionario funcionario5 = new Funcionario(5, "Mateus", 1.300, false);
		
		oficina.setFuncionario(funcionario1);
		oficina.setFuncionario(funcionario2);
		oficina.setFuncionario(funcionario3);
		oficina.setFuncionario(funcionario4);
		oficina.setFuncionario(funcionario5);
		oficina.abreOficina();

		imprimeLinha("ATIVIDADE 4");

		Produto bateria = new Bateria(1, 70.0, 50);
		Produto pneu = new Pneu(2, 100.0, 400);
		
		Estoque estoque = new Estoque();
		estoque.setProduto(bateria);
		estoque.setProduto(pneu);
		estoque.imprimeSaldoTotalEstoque();
		
		imprimeLinha("ATIVIDADE 5");

		Cliente cliente1 = new Cliente(1, "Fulano");
		Cliente cliente2 = new Cliente(1, "Siclano");
				

		VendaDeProduto venda = new VendaDeProduto();
		venda.imprimeEstoque(estoque);
		venda.registraVenda(bateria, 20, cliente1, estoque);
		venda.registraVenda(pneu, 150, cliente2, estoque);
		venda.imprimeEstoque(estoque);
		
		imprimeLinha("ATIVIDADE 6");
		venda.registraServico(trocaDeOleo);
		venda.registraServico(trocaDeOleo);
		venda.registraServico(trocaDeOleo);

		venda.registraServico(balanceamento);
		venda.registraServico(balanceamento);
		venda.registraServico(balanceamento);
		venda.registraServico(balanceamento);
		venda.registraServico(balanceamento);
		venda.registraServico(balanceamento);
		venda.registraServico(balanceamento);
	
		venda.registraServico(alinhamento);

		System.out.println("Quantidade de vendas realizadas nas duas últimas semanas");
		System.out.println(VendaDeProduto.qtdeVenda);
		System.out.println();
		System.out.println("Receita total de vendas realizadas nas duas últimas semanas");
		System.out.println(VendaDeProduto.receitaTotal);
		System.out.println();
		System.out.println("Lucro da oficina nas duas últimas semanas");
		System.out.println(VendaDeProduto.lucroOficina);

		
	}

	public static void imprimeLinha(String nome) {
		System.out.println();
		System.out.println("----------------------------------------------------------------------------------------------------");
		System.out.println("                                              " + nome + "                                          ");                              
		System.out.println("----------------------------------------------------------------------------------------------------");
		System.out.println();
	}
	
}
