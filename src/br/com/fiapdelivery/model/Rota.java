package br.com.fiapdelivery.model;

public class Rota {

    private Pacote pacote;
    private Veiculo veiculo;

    public Rota(Pacote pacote, Veiculo veiculo) {
        this.pacote = pacote;
        this.veiculo = veiculo;
    }

    public void iniciarEntrega() {
        System.out.println("Pacote: " + pacote.getCodigo());
        System.out.println("Status: " + pacote.getStatus());
        System.out.println("Veículo: " + veiculo.getPlaca());
        System.out.println("------------------------------");
        System.out.println("Entrega iniciada com sucesso!\n");
    }
}