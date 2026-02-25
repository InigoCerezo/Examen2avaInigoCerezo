package Ejercicio3;

import java.lang.reflect.InaccessibleObjectException;

public class Accesorio extends Articulo{
    private String nombre;
    private boolean gratis;
    private int precio;
    public Accesorio(String nombre, boolean gratis){
        super(nombre,gratis);
        precio();
    }
    public void tipo(){

    }

    public void precio() {
        if(!this.gratis){
            this.precio = 7;
        }else{
            this.precio = 0;
        }
    }
}
