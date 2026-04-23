package br.com.fiapdelivery.Model;

public class Caminhao extends Veiculo {

        private int eixos;

        public Caminhao(String placa, String modelo, double capacidade,
                        int eixos) {
            super(placa, modelo, capacidade);
            this.eixos = eixos;

        }
        public int getEixos() {
            return this.eixos;
        }
    }

