package com.appSimulado.model;

public class MotorEletrico extends Equipamento{
    double potencia;
    public MotorEletrico(){
    	this.codigo="";
    	this.nome="";
    	this.preco=0.0;
    	this.quantidade=0;
    	this.potencia=0;
    }
public MotorEletrico(String nome,  String codigo, int quantidade, double potencia , double preco){
	
    super( nome,
            codigo,  quantidade,   preco);
    
    this.potencia=potencia;



}

@Override
public String toString() {
    return "Equipamento [codigo=" + codigo + ", nome=" + nome + ", quantidade=" + quantidade + ", preco=" + preco
            +  "Potencia=" + potencia +"] \n";
}




}
