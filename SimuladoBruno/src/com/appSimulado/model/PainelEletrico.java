package com.appSimulado.model;

public class PainelEletrico extends Equipamento{

	public PainelEletrico() {
		this.codigo="";
    	this.nome="";
    	this.preco=0.0;
    	this.quantidade=0;
    	this.tensao="";
	}


	String tensao;
	public PainelEletrico(String nome,  String codigo, int quantidade, String tensao , double preco){
		
	    super(nome, codigo , quantidade , preco);
	    
	    this.tensao=tensao;



	}

	@Override
	public String toString() {
	    return "Equipamento [codigo=" + codigo + ", nome=" + nome + ", quantidade=" + quantidade + ", preco=" + preco
	            +  "tensao=" + tensao +"] \n";
	}


	
}
