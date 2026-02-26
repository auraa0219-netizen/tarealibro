public class libro{
protected int codigo;
protected String titulo;
protected String autor;
protected int precio;
protected int cantidad;

public libro() {
}

public libro(String autor, int cantidad, int codigo, int precio, String titulo) {
    this.autor = autor;
    this.cantidad = cantidad;
    this.codigo = codigo;
    this.precio = precio;
    this.titulo = titulo;
}

public String getAutor() {
    return autor;
}

public void setAutor(String autor) {
    this.autor = autor;
}

public int getCantidad() {
    return cantidad;
}

public void setCantidad(int cantidad) {
    this.cantidad = cantidad;
}

public int getPrecio() {
    return precio;
}

public void setPrecio(int precio) {
    this.precio = precio;
}

public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    this.titulo = titulo;
}

public int getCodigo() {
    return codigo;
}

public void setCodigo(int codigo) {
    this.codigo = codigo;
}

@Override
public String toString() {
    return "libro{" +
            "autor='" + autor + '\'' +
            ", codigo='" + codigo + '\'' +
            ", titulo='" + titulo + '\'' +
            ", precio=" + precio +
            ", cantidad=" + cantidad +
            '}';
}

public String mostrarlibro(){
    return "libro: "+ titulo +"codigo:"+ codigo + "Autor: "+ autor + "Precio: " + precio;
}


}
