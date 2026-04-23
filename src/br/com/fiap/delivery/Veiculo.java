package br.com.fiap.delivery;

// Classe base para os veículos do sistema de entrega
public abstract class Veiculo {

    private String placa;
    private double capacidadeKg;

    public Veiculo(String placa, double capacidadeKg) {
        this.setPlaca(placa);
        this.setCapacidadeKg(capacidadeKg);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isEmpty()) {
            throw new IllegalArgumentException("Placa invalida");
        }
        this.placa = placa;
    }

    public double getCapacidadeKg() {
        return capacidadeKg;
    }

    public void setCapacidadeKg(double capacidadeKg) {
        if (capacidadeKg <= 0) {
            throw new IllegalArgumentException("Capacidade tem que ser maior que zero");
        }
        this.capacidadeKg = capacidadeKg;
    }

    public abstract String getTipoVeiculo();

    @Override
    public String toString() {
        return getTipoVeiculo() + " [placa=" + placa + ", capacidade=" + capacidadeKg + "kg]";
    }
}