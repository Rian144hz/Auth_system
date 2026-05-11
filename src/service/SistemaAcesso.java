package service;

import interfaces.Autenticavel;
import model.Motorista;

public class SistemaAcesso<T extends Autenticavel> {

    public void validarEntrada(T entidade){
        if (entidade instanceof Motorista){

            Motorista m  = (Motorista) entidade;

            if (m.getPlaca().endsWith("33-2")){
                System.out.println("Acesso liberado ao motorista: "+m.getNome());
            }
            else{
                System.out.println("Acesso negado, placa inválida!");
            }
        }
        else{
            System.out.println("Usuário autenticado: "+entidade.getCredencial());
        }
    }
}
