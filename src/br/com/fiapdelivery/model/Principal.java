package br.com.fiapdelivery.model;

public class Principal {

    public static void main(String[] args) {

        Caminhao caminhao = new Caminhao("ABC1234", 1000.0, 4);
        Moto moto = new Moto("XYZ5678", 100.0, true);

        Pacote pacote = new Pacote("BR999", 10.5, "Pendente");

        System.out.println("Início das entregas\n");

        Rota rota1 = new Rota(pacote, caminhao);
        rota1.iniciarEntrega();

        Rota rota2 = new Rota(pacote, moto);
        rota2.iniciarEntrega();

        System.out.println("Fim das entregas");
    }
}