package Ejercicio2;

public class Billete implements Dinero{
    private final int valor;
    @Override
    public void valor(){
        System.out.println("Valor del billete: "+this.getValor()+"€");
    }
    public Billete(int valor){
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }
}
