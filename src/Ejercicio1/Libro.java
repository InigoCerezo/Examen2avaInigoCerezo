package Ejercicio1;

public class Libro {
    private String titulo;
    private String autor;
    private String genero;
    private String formato;
    private int numPaginas;
    private String ISBN;
    private int peso;

    public Libro(String titulo, String autor, String genero, String formato, int numPaginas, String ISBN) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        setFormato(formato);
        this.numPaginas = numPaginas;
        this.ISBN = ISBN;
        setPeso(formato, numPaginas);
    }
    public Libro() {
        this.titulo = "";
        this.autor = "";
        this.genero = "";
        setFormato("");
        this.numPaginas = 9;
        this.ISBN = "9";
        setPeso(formato,numPaginas);
    }

    public String toString(){
        return "Libro '"+ titulo + "' escrito por '"+autor+"' con un peso de "+peso+" gramos.";
    }

    public void setPeso(String formato, int numPaginas){
        int peso = 0;
        if (formato.equals("Tapa dura")){
            peso += 50;
        }else if (formato.equals("Tapa blanda")) {
            peso += 20;
        }else if (formato.equals("De bolsillo")){
            peso += 10;
        }
        for(int i = 0; i <= numPaginas; i++){
            if (formato.equals("De bolsillo")){
                peso += 1;
            } else{
                peso += 2;
            }
        }
    }
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public String getISBN() {
        return ISBN;
    }
    public int getNumPaginas() {
        return numPaginas;
    }
    public void setNumPaginas(int numPaginas) {
        this.numPaginas = numPaginas;
    }
    public String getFormato() {
        return formato;
    }
    public void setFormato(String formato) {
        formato = formato.toLowerCase();
        if (formato.equals("tapa dura")||formato.equals("tapa blanda")||formato.equals("de bolsillo")) {
            this.formato = formato;
        }else{
            this.formato = "tapa dura";
        }
    }
    public String getGenero() {
        return genero;
    }
    public void setGenero(String genero) {
        this.genero = genero;
    }
    public int getPeso(){
        return peso;
    }
}
