package br.com.fiapdelivery.Model;

public class Rota {
    private  Veiculo veiculo;
    private  Pacote pacote;

    public Rota(Veiculo veiculo, Pacote pacote) {
        this.veiculo = veiculo;
        this.pacote = pacote;
        this.pacote.setStatus("Postado");
    }
    public void enviar() {
        if (veiculo.podeLevar(pacote)) {
            pacote.setStatus("Em trânsito");
            System.out.println("\nEnviando pacote " + pacote.getCodigo() + " " +
                    "no " +
                    "veiculo de placa: " + veiculo.getPlaca() +" | modelo: "+ veiculo.getModelo());
        } else {
            pacote.setStatus("Erro");
            System.out.println("o pacote nao pode ser enviado");
        }
    }
    public void completar() {
        if ("Erro".equals(pacote.getStatus()) || !veiculo.podeLevar(pacote)){
            System.out.println("Pacote " + pacote.getCodigo() + " não pode ser " +
                    "entregue");
        } else {
            pacote.setStatus("Entregue");
            System.out.println("Pacote " + pacote.getCodigo() + " foi " +
                    "entregue" +
                    " :))");
        }
    }
    public Veiculo getVeiculo() {
        return veiculo;
    }
    public Pacote getPacote() {
        return pacote;
    }
}
