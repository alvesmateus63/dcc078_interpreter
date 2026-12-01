package br.com.alvesmateus;

public class Pedido {
    private double peso;
    private double taxaEntrega;

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getTaxaEntrega() {
        return taxaEntrega;
    }

    public void setTaxaEntrega(double taxaEntrega) {
        this.taxaEntrega = taxaEntrega;
    }

    public double calcularPreco() {
        return Lavanderia.calcularPreco(this.peso, this.taxaEntrega);
    }
}
