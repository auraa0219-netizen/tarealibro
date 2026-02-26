public class LI extends libro{
private int peso;

public LI(int i, String titulo, int autor, String precio, int cantidad, String peso) {
}

public LI(String autor, int cantidad, int codigo, int precio, String titulo, int peso) {
    super(autor, cantidad, codigo, precio, titulo);
    this.peso = peso;
}

public int getPeso() {
    return peso;
}

public void setPeso(int peso) {
    this.peso = peso;
}

@Override
public String toString() {
    return "LI{" +
            "peso=" + peso +
            ", autor='" + autor + '\'' +
            ", cantidad=" + cantidad +
            ", codigo='" + codigo + '\'' +
            ", precio=" + precio +
            ", titulo='" + titulo + '\'' +
            '}';
}

public void prestar(){
    System.out.println("Ingrese el nombre del libro: ");


}
public void devolver(){
    System.out.println("Ingrese el nombre del libro: ");
}
@Override
public String mostrarlibro(){
    return "Libro Impreso: "+ getTitulo() + "Autor: "+ getAutor() + "Precio: " + getPrecio() + "Peso: " + peso ;
}


}
