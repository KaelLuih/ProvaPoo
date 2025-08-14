package com.appSimulado.service;

import java.util.*;
import com.appSimulado.model.Equipamento;
import com.appSimulado.model.MotorEletrico;
import com.appSimulado.model.PainelEletrico;
import com.appSimulado.view.Menu;

public class EstoqueService {

	Scanner input = new Scanner(System.in);
	List<Equipamento> equipamentos = new ArrayList<>();

	public void GerenciarEscolha(int escolhaDoMenu, Menu menu, MotorEletrico motor, PainelEletrico painel) {
		switch (escolhaDoMenu) {
		case 1:

			int escolhaEquipamento =Integer.parseInt(menu.MenuEquipamento());
			switch ( escolhaEquipamento) {
			case 1:

				String nome = menu.CadastrarNome();
				String codigo = menu.CadastrarCodigo();
				int quantidade = menu.CadastarQuantidade();
				double preco = menu.CadastrarPreco();
				double potencia = menu.CadastrarPotencia();

				motor = new MotorEletrico(nome, codigo, quantidade, preco, potencia);
				equipamentos.add(motor);

				break;

			case 2:
				nome = menu.CadastrarNome();
				codigo = menu.CadastrarCodigo();
				quantidade = menu.CadastarQuantidade();
				preco = menu.CadastrarPreco();
				String tensao = menu.CadastrarTensao();
				painel = new PainelEletrico(nome, codigo, quantidade, tensao, preco);
				equipamentos.add(painel);
			
				break;
			}

			return;

		case 2:
			menu.ListarTodos(equipamentos);
			return;

		case 3:
			int escolhaEquipamentoListar = Integer.parseInt(menu.MenuEquipamentoListar());

			switch (escolhaEquipamentoListar) {
			case 1:
				System.out.println("Lista do motores eletricos");
				for(Equipamento e: equipamentos) {
					if(e instanceof MotorEletrico) {
						menu.ListarMotor((MotorEletrico)e);			
					}
				}
			
				return;
			case 2:
				System.out.println("Lista de Paineis Eletricos");
				for(Equipamento e: equipamentos) {
					if(e instanceof PainelEletrico) {
						menu.ListarPainel((PainelEletrico)e);
					}
				}
				menu.ListarPainel(painel);
				return;
			}
			return;
		case 4:
			String BuscarCodigo = menu.PesquisarPorCodigo();
			boolean encontrada = false;
			for (Equipamento equip : equipamentos) {
				if (equip.getCodigo().equalsIgnoreCase(BuscarCodigo)) {
					System.out.println(equip);
					encontrada = true;
				}
			}

			return;
		case 5:

			String deletar = menu.remover();
			boolean removido =  equipamentos.removeIf(e -> deletar.equalsIgnoreCase(e.getCodigo()));
			if(removido) {
				System.out.println("Removido com sucesso");
			}else {
				System.out.println("Nenhum produto removido");
			}
				

			
			return;

		case 6:
			BuscarCodigo = menu.PesquisarPorCodigo();
			encontrada = false;
			for (Equipamento equip : equipamentos) {
				if (equip.getCodigo().equalsIgnoreCase(BuscarCodigo)) {
					System.out.println(equip);
					encontrada = true;
					
					if (encontrada == true) {
						int escolhaMovimetacao = menu.EscolhaMOvimentação();
						
						switch (escolhaMovimetacao) {
						
						case 1:
							System.out.println("Digite quanto deseja adicionar a mais.");
							int AdicionarValor = input.nextInt();
							input.nextLine();
							int soma = equip.getQuantidade() + AdicionarValor;
					equip.setQuantidade(soma);
				System.out.println("Nova Quantidade:" + soma);
					break;
						case 2:
							System.out.println("Digite quanto deseja adicionar a mais.");
							int retirarValor = input.nextInt();
							input.nextLine();
							int subtracao = equip.getQuantidade() - retirarValor;
							subtracao = menu.CadastarQuantidade();
							System.out.println("Nova quantidade:" + subtracao);
							break;
						}

					} else {
						return;
					}
				}
			}

			return;
			
		case 7:
			System.out.println("===================================");
			System.out.println("     Relatórios de Estoque");
			System.out.println("===================================");

	
			System.out.println("\n---  Quantidade Total ---");
			menu.quantidadeTotal(equipamentos);

		
			System.out.println("\n---  Equipamento com Maior Preço ---");
			menu.equipamentoMaisCaroRegistrado(equipamentos);
			
			System.out.println("\n---  Produto com a Maior Quantidade ---\n");
			menu.EquipamentoEmMaiorQuantidade(equipamentos);
			
			System.out.println("\n---  Produtos que estão em baixa ---\n");
			menu.QuantidadeBaixa(equipamentos);
			System.out.println("===================================");
		
			return;
			
		case 8:
			System.out.println("===================================");
			System.out.println("     Pesquisa Avançada");
			System.out.println("===================================");
			int escolhaDoMenuBusca=menu.EscolhaMenuBusca();
			
			switch(escolhaDoMenuBusca) {
			
			case 1:
				System.out.println("Digite o nome do equipamento");
				String busca  = input.nextLine().trim();
				
				menu.BuscaAvancadaNome(equipamentos, busca);
				return;
			case 2:
				System.out.println("Digite o preço do equipamento");
				double buscaPreco=input.nextDouble();
				menu.BuscaAvancadaPreco(equipamentos, buscaPreco);
			}
			
			

			
			
			
			
		}
	}
}
