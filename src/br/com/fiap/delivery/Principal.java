package br.com.fiap.delivery;

public class Principal {

    public static void main(String[] args) {

        // Testando construtores e heranca
        Caminhao caminhao = new Caminhao("ABC-1234", 5000.0, 4);
        Moto moto = new Moto("XYZ-9876", 30.0, true);

        Pacote pacotePesado = new Pacote("BR999", 10.5, "Pendente");
        Pacote pacoteLeve = new Pacote("BR100", 2.0, "Pendente");

        // Rota com Caminhao
        Rota rota1 = new Rota(pacotePesado, caminhao);
        rota1.iniciarEntrega();

        System.out.println();

        // Rota com Moto testando polimorfismo
        Rota rota2 = new Rota(pacoteLeve, moto);
        rota2.iniciarEntrega();

        System.out.println();

        // Teste de validacao
        System.out.println("=== Teste de erro ===");
        try {
            new Caminhao("ZZZ-0000", -500.0, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro pego: " + e.getMessage());
        }
    }
}