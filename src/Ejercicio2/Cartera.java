package Ejercicio2;

public class Cartera {
    private Dinero[] dinero;
    private Tarjeta tarjeta;
    private Billete billete;

    public Cartera(Dinero[] dinero, Tarjeta tarjeta, Billete billete) {
        this.dinero = dinero;
        this.tarjeta = tarjeta;
        this.billete = billete;
    }

    public Cartera() {

    }

    public Billete getBillete() {
        return billete;
    }

    public void setBillete(Billete billete) {
        this.billete = billete;
    }

    public Tarjeta getTarjeta() {
        return tarjeta;
    }

    public void setTarjeta(Tarjeta tarjeta) {
        this.tarjeta = tarjeta;
    }

    public Dinero[] getDinero() {
        return dinero;
    }

    public void setDinero(Dinero[] dinero) {
        this.dinero = dinero;
    }
}
