package br.com.infnet.model;

public class Pessoa {
    private double peso;
    private double altura;

    public Pessoa(double peso, double altura) {
        setPeso(peso);
        setAltura(altura);
    }

    public double getPeso() {
        return this.peso;
    }

    public void setPeso(double peso) {
        if (peso < 30 || peso > 350) throw new IllegalArgumentException("Peso inválido.");
        this.peso = peso;
    }

    public double getAltura() {
        return this.altura;
    }

    public void setAltura(double altura) {
        if (altura >= 3) altura = altura / 100;
        if (altura < 1 || altura > 2.5) throw new IllegalArgumentException("Altura inválida.");
        this.altura = altura;
    }

    public double getImc() {
        return getPeso() / Math.pow(getAltura(), 2);
    }
}
