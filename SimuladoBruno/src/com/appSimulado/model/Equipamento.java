package com.appSimulado.model;

public class Equipamento {





        protected String codigo;
        protected String nome;
        protected int quantidade;
        protected double preco;


        public Equipamento() {
            this.codigo="";
            this.nome="";
            this.preco=0.0;
            this.quantidade=0;
        }
        public Equipamento(String codigo, String nome , int quantidade , double preco){
            this.codigo=codigo;
            this.nome = nome;
            this.preco=preco;
            this.quantidade=quantidade;

        }
        @Override
        public String toString() {
            return "Equipamento [codigo=" + codigo + ", nome=" + nome + ", quantidade=" + quantidade + ", preco=" + preco
                    +  "]";
        }
        public String getCodigo() {
            return codigo;
        }
        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }
        public String getNome() {
            return nome;
        }
        public void setNome(String nome) {
            this.nome = nome;
        }
        public int getQuantidade() {
            return quantidade;
        }
        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }
        public double getPreco() {
            return preco;
        }
        public void setPreco(double preco) {
            this.preco = preco;
        }

    }







