package Ejercicio3;

public class Pokebola extends Articulo{
    private String tipo;
    private boolean gratis;
    private int precio;
    public Pokebola(String tipo, boolean gratis){
        super(tipo,gratis);
        precio(tipo,gratis);
    }


    public void tipo() {

    }

    public void precio(String tipo, boolean gratis) {
        if(!gratis){
            tipo = tipo.toLowerCase();
            if(tipo.equals("pokeball")){
                this.precio = 2;
            }else if(tipo.equals("great ball")){
                this.precio = 5;
            }else if(tipo.equals("ultra ball")){
                this.precio = 10;
            }
        }else{
            this.precio = 0;
        }
    }
}
