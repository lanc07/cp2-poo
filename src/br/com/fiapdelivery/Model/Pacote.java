package br.com.fiapdelivery.Model;


public class Pacote {
    ;
    private String codigo;
    private double peso;
    private String status;

    public Pacote(double peso, String codigo) {
        this.peso = peso;
        this.codigo = codigo;
        this.status = "Recebido";
    }
    public void debugStatus() {
        System.out.println("Status do pacote " + codigo + " ("+peso+"kg): " + status);
    }
    public String getCodigo() {
        return codigo;
    }
    public double getPeso() {
        return peso;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
