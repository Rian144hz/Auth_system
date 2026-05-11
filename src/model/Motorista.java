package model;

import interfaces.Autenticavel;

public class Motorista implements Autenticavel {
    private String nome;
    private String cpf;
    private String placa;

    public Motorista() {
    }

    public Motorista(String nome, String cpf, String placa) {
        this.nome = nome;
        this.cpf = cpf;
        this.placa = placa;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getPlaca() {
        return placa;
    }

    @Override
    public String getCredencial() {
        return "NOME: "+ this.nome +
                "PLACA: "+this.placa+
                "CPF: "+this.cpf;
    }
}
