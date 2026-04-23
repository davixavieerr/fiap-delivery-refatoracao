package br.com.fiap.delivery;

// Representa o pacote da entrega
public class Pacote {

    private String codigoRastreio;
    private double pesoKg;
    private String status;

    public Pacote(String codigoRastreio, double pesoKg, String status) {
        this.setCodigoRastreio(codigoRastreio);
        this.setPesoKg(pesoKg);
        this.setStatus(status);
    }

    public String getCodigoRastreio() {
        return codigoRastreio;
    }

    public void setCodigoRastreio(String codigoRastreio) {
        if (codigoRastreio == null || codigoRastreio.isEmpty()) {
            throw new IllegalArgumentException("Codigo nao pode ser vazio");
        }
        this.codigoRastreio = codigoRastreio;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg <= 0) {
            throw new IllegalArgumentException("Peso invalido");
        }
        this.pesoKg = pesoKg;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status == null || status.isEmpty()) {
            throw new IllegalArgumentException("Status invalido");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return "Pacote [codigo=" + codigoRastreio + ", peso=" + pesoKg + "kg, status=" + status + "]";
    }
}