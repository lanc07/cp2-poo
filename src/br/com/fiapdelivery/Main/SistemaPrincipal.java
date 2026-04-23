package br.com.fiapdelivery.Main;

import br.com.fiapdelivery.Model.Caminhao;
import br.com.fiapdelivery.Model.Moto;
import br.com.fiapdelivery.Model.Pacote;
import br.com.fiapdelivery.Model.Rota;


public class SistemaPrincipal {
    public static void main(String[] args) {
        Caminhao caminhao1 = new Caminhao("ABC123","mercedez", 100000,4);

        Pacote geladeira = new Pacote(500.0, "BR458569" );
        geladeira.debugStatus();

        Rota entregaGeladeira = new Rota(caminhao1, geladeira);
        geladeira.debugStatus();

        entregaGeladeira.enviar();
        geladeira.debugStatus();

        entregaGeladeira.completar();
        geladeira.debugStatus();

        Moto moto1 = new Moto("1306BTS", "honda", 20, true);
        Pacote comida = new Pacote(0.500, "BR21435");
        comida.debugStatus();

        Rota entregaComida = new Rota(moto1, comida);
        comida.debugStatus();

        entregaComida.enviar();
        comida.debugStatus();

        entregaComida.completar();
        comida.debugStatus();

        Moto moto2 = new Moto("1306BTS", "honda", 20, false);
        Pacote comida2 = new Pacote(1, "BR21435");
        comida2.debugStatus();

        Rota entregaComida2 = new Rota(moto2, comida2);
        comida2.debugStatus();

        entregaComida2.enviar();
        comida2.debugStatus();

        entregaComida2.completar();
        comida2.debugStatus();
    }
}
