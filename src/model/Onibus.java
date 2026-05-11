package model;

public class Onibus {
    private String modelo;
    private String marca;
    private int qtd_assentos;

    public Onibus() {
    }

    public Onibus(String modelo, String marca, int qtd_assentos) {
        this.modelo = modelo;
        this.marca = marca;
        this.qtd_assentos = qtd_assentos;
    }

    public String getModelo() {
        return modelo;
    }

    public String getMarca() {
        return marca;
    }

    public int getQtd_assentos() {
        return qtd_assentos;
    }
}
