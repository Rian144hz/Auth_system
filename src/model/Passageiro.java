package model;

import interfaces.Autenticavel;

public class Passageiro implements Autenticavel {
    private String nome;
    private String cpf;

    public Passageiro() {
    }

    public Passageiro(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    @Override
    public String getCredencial() {
        return "NOME: " + this.nome +
                " CPF: " +this.cpf;
    }
}
