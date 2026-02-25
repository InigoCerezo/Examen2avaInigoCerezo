package Ejercicio3;

import java.util.Locale;
import java.util.Scanner;

public class TiendaPokemonTPV {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        Pocion[] pocion = new Pocion[50];
        Accesorio[] accesorio = new Accesorio[50];
        Pokebola[] pokeball = new  Pokebola[50];
        boolean b = true;
        String[] efecto = new String[50];
        String cf;
        int count, countpoc=0, countpb = 0, countacc=0;
        char opcion;
        do{
            boolean gratis = false;
            menu();
            opcion=sc.next().charAt(0);
            switch(Character.toUpperCase(opcion)){
                case 'A':
                    count = 0;
                    System.out.println("Introduce nivel: ");
                    int nivel = sc.nextInt();
                    System.out.println("¿Es gratis? (Si/No): ");
                    cf = sc.next();
                    cf = cf.toLowerCase();
                    if (cf.equals("si")){
                        gratis = true;
                    }
                    System.out.println("Que efectos tiene? (Salir para salir): ");
                    do{
                        efecto[count] = sc.nextLine();
                        efecto[count] = efecto[count].toLowerCase();
                        if (!efecto[count].equals("salir")){
                            System.out.println("Algun otro más? (Salir para salir): ");
                        }
                    }while(efecto[count].equals("salir"));
                    pocion[countpoc] = new Pocion("", gratis, nivel, efecto);
                    countpoc++;
                    break;
                case 'B':
                    System.out.println("Introduce nivel: ");
                    String tipo = sc.nextLine();
                    System.out.println("¿Es gratis? (Si/No): ");
                    cf = sc.next();
                    cf = cf.toLowerCase();
                    if (cf.equals("si")){
                        gratis = true;
                    }
                    pokeball[countpb] = new Pokebola(tipo, gratis);
                    countpb++;
                case 'C':
                    System.out.println("Introduce nivel: ");
                    String nombre = sc.nextLine();
                    System.out.println("¿Es gratis? (Si/No): ");
                    cf = sc.next();
                    cf = cf.toLowerCase();
                    if (cf.equals("si")){
                        gratis = true;
                    }
                    accesorio[countacc] = new Accesorio(nombre, gratis);
                    countacc++;
                case 'D':

                case 'E':

                case 'F':

                case 'X':
                    System.out.println("Saliendo");
                    b=false;
                    break;
                default:
                    System.out.println("opcion inválida");
            }
        }while(b);
    }
    public static void menu(){
        System.out.println("Menu principal:");
        System.out.println("A. Añadir poción al ticket");
        System.out.println("B. Añadir pokeball al ticket");
        System.out.println("C. Añadir accesorio al ticket");
        System.out.println("D. Borrar artículo del ticket por posición en linea");
        System.out.println("E. Mostrar todos los artículos del ticket");
        System.out.println("F. Mostrar total a pagar");
        System.out.println("X. salir");
    }
}
