package com.appSimulado.view;

import java.util.*;

import com.appSimulado.model.Equipamento;
import com.appSimulado.model.MotorEletrico;
import com.appSimulado.model.PainelEletrico;

import TratamentoDeErros.ErroMenuPrincipal;

public class Menu {

    Scanner input = new Scanner(System.in);
    String escolha;
    String escolhaMenuEquipamento;
    
public int MenuPrincipal() {
	System.out.println("===================================");
	System.out.println("       Sistema Weg 2.0             ");
	System.out.println("===================================");
	System.out.println(" 1 → Cadastrar Equipamento");
	System.out.println(" 2 → Listar Todos");
	System.out.println(" 3 → Listar por Tipo");
	System.out.println(" 4 → Pesquisar por Código");
	System.out.println(" 5 → Remover por Código");
	System.out.println(" 6 → Movimentar Estoque");
	System.out.println(" 7 → Ver Relatorios");
	System.out.println(" 8 → Busca Avançadas");
	System.out.println(" 0 → Sair");
	System.out.println("===================================");


	return ErroMenuPrincipal.ErroMenu();



}
public String MenuEquipamento() {
    System.out.println("===================================");
    System.out.println("      Escolher Tipo de Equipamento ");
    System.out.println("===================================");
    System.out.println(" 1 → Equipamento: Motor Elétrico");
    System.out.println(" 2 → Equipamento: Painel de Controle");
    System.out.println("===================================");
    System.out.print(" Escolha uma opção: ");
    return input.nextLine();
}

public String MenuEquipamentoListar() {
    System.out.println("===================================");
    System.out.println("      Listar Equipamentos por Tipo ");
    System.out.println("===================================");
    System.out.println(" 1 → Motor Elétrico");
    System.out.println(" 2 → Painel de Controle");
    System.out.println("===================================");
    System.out.print(" Escolha uma opção: ");
    return input.nextLine();
}

public String CadastrarNome() {
    System.out.print("  Digite o nome do equipamento: ");
    return input.nextLine();
}

public String CadastrarCodigo() {
    System.out.print("  Digite o código: ");
    return input.nextLine();
}

public int CadastarQuantidade() {
    System.out.print("  Digite a quantidade: ");
    int quantidade = input.nextInt();
    input.nextLine();
    return quantidade;
}

public double CadastrarPreco() {
    System.out.print("  Digite o preço: ");
    double preco = input.nextDouble();
    input.nextLine();
    return preco;
}

public String CadastrarTensao() {
    System.out.print("  Digite a tensão: ");
    return input.nextLine();
}

public double CadastrarPotencia() {
    System.out.print("  Digite a potência: ");
    double potencia = input.nextDouble();
    input.nextLine();
    return potencia;
}

public void ListarTodos(List<Equipamento> equipamentos) {
    System.out.println("===================================");
    System.out.println("      Lista de Todos Equipamentos ");
    System.out.println("===================================");
    if (equipamentos.isEmpty()) {
        System.out.println("Nenhum equipamento registrado.");
    } else {
        equipamentos.forEach(System.out::println);
    }
}

public void ListarMotor(  MotorEletrico m) {
    System.out.println("===================================");
    System.out.println("       Lista de Motores Elétricos  ");
    System.out.println("===================================");
    System.out.println(m);
    }

public void ListarPainel(PainelEletrico e) {
    System.out.println("===================================");
    System.out.println("       Lista de Painéis Elétricos  ");
    System.out.println("===================================");
    System.out.println(e);
}

public String PesquisarPorCodigo() {
    System.out.print("  Digite o código do produto: ");
    return input.nextLine();
}

public String remover() {
    System.out.print("  Digite o código do produto para remover: ");
    return input.nextLine();
}

public String MovimentarEstouqe() {
    System.out.print("  Digite o código do produto para movimentar: ");
    return input.nextLine();
}

public int EscolhaMOvimentação() {
    System.out.println("===================================");
    System.out.println("        Movimentar Estoque");
    System.out.println("===================================");
    System.out.println(" 1 → Adicionar");
    System.out.println(" 2 → Retirar");
    System.out.println("===================================");
    System.out.print(" Escolha uma opção: ");
    int escolha = input.nextInt();
    input.nextLine();
    return escolha;
}

public int quantidadeTotal(List<Equipamento> equipamentos) {
    int total = 0;
    for (Equipamento e : equipamentos) {
        total += e.getQuantidade();
    }
    System.out.println(" Quantidade total em estoque: " + total);
    return total;
}

public Equipamento equipamentoMaisCaroRegistrado(List<Equipamento> equipamentos) {
    if (equipamentos.isEmpty()) return null;
    Equipamento maisCaro = equipamentos.get(0);
    for (Equipamento e : equipamentos) {
        if (e.getPreco() > maisCaro.getPreco()) {
            maisCaro = e;
        }
    }
    System.out.println(" Produto mais caro: " +
        "\n Nome: " + maisCaro.getNome() +
        "\n Preço: R$" + maisCaro.getPreco());
    return maisCaro;
}

public Equipamento EquipamentoEmMaiorQuantidade(List<Equipamento> equipamentos) {
    if (equipamentos.isEmpty()) return null;
    Equipamento maiorQtd = equipamentos.get(0);
    for (Equipamento e : equipamentos) {
        if (e.getQuantidade() > maiorQtd.getQuantidade()) {
            maiorQtd = e;
        }
    }
    System.out.println(" Produto com maior quantidade: "
    + "\n Nome: "  + maiorQtd.getNome() 
    + "\nQuantidade: " + maiorQtd.getQuantidade() );
    return maiorQtd;
}
public int QuantidadeBaixa(List<Equipamento >equipamentos) {
	int quantidadebaixa=0;
	for(Equipamento e: equipamentos) {
		quantidadebaixa += e.getQuantidade();
		if(quantidadebaixa<5) {
		System.out.println("Ese produto esta em baixa" + e.getNome());
			quantidadebaixa++;
		}
	}
	return quantidadebaixa;
}
public int EscolhaMenuBusca() {


    System.out.println("===================================");
    System.out.println(" 1 → Buscar por nome");
    System.out.println(" 2 → Buscar por preço");
    System.out.println("===================================");
    System.out.print(" Escolha uma opção: ");
    int escolha = input.nextInt();
    input.nextLine();
    return escolha;
}

public void BuscaAvancadaNome(List<Equipamento> equipamentos, String termoDaBusca) {
	String termo = termoDaBusca.trim().toLowerCase();
	boolean encontrado = false;
	
	for(Equipamento e : equipamentos) {
		if(e.getNome().toLowerCase().contains(termo)) {
			System.out.println(e);
			encontrado = true;
	}
}
	
	if(!encontrado) {
		System.out.println("Digite um nome valido");
	}
}
public void BuscaAvancadaPreco(List<Equipamento> equipamentos, double termoDaBusca) {

	boolean encontrado = false;
	 
	for(Equipamento e: equipamentos) {
		if(e.getPreco()==termoDaBusca) {
		System.out.println("Nome:" + e.getNome() + "\n--- R$" + e.getPreco());
		encontrado = true;
		}
	
	
	
	}
if(!encontrado) {
	System.out.println("Esse preço ainda não esta presente");
}
}


}

