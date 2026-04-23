package br.com.fiap.delivery;

// Classe que junta o pacote e o veiculo (polimorfismo)
public class Rota {

    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        this.setPacote(pacote);
        this.setVeiculo(veiculo);
    }

    public Pacote getPacote() {
        return pacote;
    }

    public void setPacote(Pacote pacote) {
        if (pacote == null) {
            throw new IllegalArgumentException("Pacote nulo");
        }
        this.pacote = pacote;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veiculo nulo");
        }
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        System.out.println("=== Iniciando entrega ===");
        System.out.println("Pacote   : " + pacote.getCodigoRastreio());
        System.out.println("Veículo  : " + veiculo.getTipoVeiculo() + " - " + veiculo.getPlaca());
        System.out.println("Status   : Em trânsito");
        pacote.setStatus("Em trânsito");
    }
}