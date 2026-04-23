package br.com.fiapdelivery.Model;

public class Moto extends Veiculo {

    private boolean bau;

    public Moto(String placa, String modelo, double capacidade, boolean bau){
        super(placa, modelo, capacidade);
        this.bau = bau;
    }
    public boolean bau() {
        return bau;
    }

    @Override
    public boolean podeLevar(Pacote pacote) {
        return super.podeLevar(pacote) && bau;
    }
}

