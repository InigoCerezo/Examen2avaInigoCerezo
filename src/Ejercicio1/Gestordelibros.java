package Ejercicio1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Gestordelibros {
    static Scanner sc = new Scanner(System.in);
    static final int MAX_LIBROS = 10;
    public static void main(String[] args) {
        Libro[] libro = new Libro[MAX_LIBROS];
        boolean b = true;
        int libros = 0, numPag;
        char opcion;
        String titulo, autor, genero, isbn, formato;
        try{
            bookfill(libro);
            do{
                menu();
                opcion = sc.next().charAt(0);
                opcion = Character.toUpperCase(opcion);
                switch (opcion){
                    case 'A':
                        if(libros < MAX_LIBROS) {
                            System.out.println("Introduce título: ");
                            titulo = sc.next();
                            System.out.println("Introduce autor: ");
                            autor = sc.next();
                            System.out.println("Introduce genero: ");
                            genero = sc.next();
                            System.out.println("Introduce formato (Tapa dura, Tapa blanda, De bolsillo): ");
                            formato = sc.next();
                            sc.next();
                            System.out.println("Introduce Nº de páginas: ");
                            numPag = sc.nextInt();
                            System.out.println("Introduce ISBN: ");
                            isbn = sc.next();
                            libro[libros] = new Libro(titulo, autor, genero, formato, numPag, isbn);
                            libros++;
                        }else {
                            System.out.println("Ya tienes el máximo de libros disponibles.");
                        }
                        break;
                    case 'B':
                        System.out.println("Introduce ISBN: ");
                        isbn = sc.next();
                        for (Libro item : libro) {
                            if (item.getISBN().equals(isbn)) {
                                System.out.println(item);
                            }
                        }
                        break;
                    case 'C':
                        System.out.println("Introduce ISBN: ");
                        isbn = sc.next();
                        for (Libro value : libro) {
                            if (value.getISBN().equals(isbn)) {
                                System.out.println("Introduce genero: ");
                                genero = sc.next();
                                value.setGenero(genero);
                            }
                        }
                        break;
                    case 'D':
                        System.out.println("Introduce autor: ");
                        autor = sc.next();
                        for (Libro value : libro) {
                            if (value.getISBN().equals(autor)) {
                                System.out.println(value.getTitulo());
                            }
                        }
                        break;
                    case 'X':
                        System.out.println("Saliendo");
                        b=false;
                        break;
                    default:
                        System.out.println("opción inválida");
                }
                sc.next();
            }while(b);
        }catch(InputMismatchException e){
            System.err.println("Error: Carácter no permitido ha sido introducido. " +e.getMessage());
        }catch (NullPointerException e){
            System.err.println("Error: Valor null detectado. " +e.getMessage());
        }catch (Exception e){
            System.err.println("Error: Algo ha salido mal. " +e.getMessage());
        }
    }
    public static void menu(){
        System.out.println("Menu principal:");
        System.out.println("A. Introducir libro");
        System.out.println("B. Mostrar información de un libro por ISBN");
        System.out.println("C. Modificar el genero de un libro por ISBN");
        System.out.println("D. Buscar todos los libros de un autor");
        System.out.println("X. salir");
    }
    public static void bookfill(Libro[] libro){
        for(int i = 0; i < libro.length; i++){
            libro[i]=new Libro();
        }
    }
}
