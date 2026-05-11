package application;

import interfaces.Autenticavel;
import model.Motorista;
import model.Passageiro;
import service.SistemaAcesso;

public class Auth {
    public static void main(String[] args) {
        SistemaAcesso<Autenticavel> sistema = new SistemaAcesso<>();
        Motorista m1 = new Motorista("Matheus","123-456-789-00","ABC-33-2");
        Motorista m2 = new Motorista("Rian","123-457-789-10","ABC-32-2");

        System.out.println("------Teste de validação para motoristas------");
        sistema.validarEntrada(m1);
        sistema.validarEntrada(m2);

        SistemaAcesso<Passageiro> sistemaPassageiro = new SistemaAcesso<>();
        System.out.println("\n------Teste de validação de Passageiros-----");
        Passageiro p1 = new Passageiro("Luan","100-343-387-90");

        sistemaPassageiro.validarEntrada(p1);

    }
}
