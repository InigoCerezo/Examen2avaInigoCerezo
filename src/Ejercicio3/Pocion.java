package Ejercicio3;

import java.lang.reflect.InaccessibleObjectException;
import java.util.Locale;

public class Pocion extends Articulo{
    private int nivel, precio;
    private boolean gratis;
    private String[] efectos;
    public Pocion(String nombre, boolean gratis, int nivel, String[] efectos){
        super(nombre,gratis);
        setNivel(nivel);
        precio();
        this.efectos = efectos;
    }

    public void setNivel(int nivel) {
        if(nivel>=1 && nivel <= 3){
            this.nivel = nivel;
        }else{
            setNivel(2);
        }
    }
    public void tipo(){
        System.out.println("Poción de nivel "+nivel+". ");
    }
    public void precio(){
        if(!this.gratis){
            if(this.nivel == 1){
                this.precio = 5;
            }else if(nivel == 2){
                this.precio = 10;
            }else if(nivel == 3){
                this.precio = 15;
            }else{
                throw new InaccessibleObjectException();
            }
        }else{
            this.precio = 0;
        }
    }
}
