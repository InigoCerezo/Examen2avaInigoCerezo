package Ejercicio2;

public class Tarjeta implements Dinero{
    private String numero;
    private double saldo, credito;
    @Override
    public void valor(){
        System.out.println("Saldo disponible: "+saldo);
        System.out.println("Credito disponible: "+credito);
    }
    public Tarjeta(String numero, double saldo, double credito){
        this.numero = numero;
        this.saldo = saldo;
        this.credito = credito;
    }

    public double getCredito() {
        return credito;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumero() {
        return numero;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void setCredito(double credito) {
        this.credito = credito;
    }
}
