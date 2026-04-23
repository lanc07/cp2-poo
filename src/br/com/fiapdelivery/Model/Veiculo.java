package br.com.fiapdelivery.Model;

public class Veiculo {
    private String placa;
    private String modelo;
    private double capacidade;

    public Veiculo(String placa, String modelo, double capacidade) {
        this.placa = placa;
        this.modelo= modelo;
        this.capacidade=capacidade;
    }
        public String getPlaca() {
            return placa;
        }
        public String getModelo() {
            return modelo;
        }
        public boolean podeLevar(Pacote pacote){
            return pacote.getPeso() <= this.capacidade;
        }
        public double getCapacidade() {
            return this.capacidade;
        }
}

