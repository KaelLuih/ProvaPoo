package com.appSimulado;

import com.appSimulado.model.*;
import com.appSimulado.service.*;
import com.appSimulado.view.*;

public class Main {

	
	public static void main(String[] args) { 
		
		Menu menu = new Menu();
		EstoqueService service = new EstoqueService();
		Equipamento equipamentos = new Equipamento();
		MotorEletrico motor = new MotorEletrico();
		PainelEletrico painel = new PainelEletrico();
	
		while(true) {
			int EscolhaDoMenu = menu.MenuPrincipal();
		
			service.GerenciarEscolha(EscolhaDoMenu, menu, motor, painel);
			
			
	
		}
		
		
		
	}
	
	
	
	
}
