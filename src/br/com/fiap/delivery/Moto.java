package br.com.fiap.delivery;

public class Moto extends Veiculo {

    private boolean possuiBau;

    public Moto(String placa, double capacidadeKg, boolean possuiBau) {
        super(placa, capacidadeKg);
        this.possuiBau = possuiBau;
    }

    public boolean isPossuiBau() {
        return possuiBau;
    }

    public void setPossuiBau(boolean possuiBau) {
        this.possuiBau = possuiBau;
    }

    @Override
    public String getTipoVeiculo() {
        return "Moto";
    }

    @Override
    public String toString() {
        return super.toString() + ", bau=" + possuiBau;
    }
}