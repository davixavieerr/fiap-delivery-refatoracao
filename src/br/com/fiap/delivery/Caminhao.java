package br.com.fiap.delivery;

// Herda de Veiculo e adiciona a regra de eixos
public class Caminhao extends Veiculo {

    private int numeroDeEixos;

    public Caminhao(String placa, double capacidadeKg, int numeroDeEixos) {
        super(placa, capacidadeKg);
        this.setNumeroDeEixos(numeroDeEixos);
    }

    public int getNumeroDeEixos() {
        return numeroDeEixos;
    }

    public void setNumeroDeEixos(int numeroDeEixos) {
        if (numeroDeEixos <= 0) {
            throw new IllegalArgumentException("Numero de eixos invalido");
        }
        this.numeroDeEixos = numeroDeEixos;
    }

    @Override
    public String getTipoVeiculo() {
        return "Caminhão";
    }

    @Override
    public String toString() {
        return super.toString() + ", eixos=" + numeroDeEixos;
    }
}