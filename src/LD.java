public class LD extends libro{
    private double tamaño;
    private int disponibilidad;


    public LD(String autor, int cantidad, int codigo, int precio, String titulo, int disponibilidad, double tamaño) {
        super(autor, cantidad, codigo, precio, titulo);
        this.disponibilidad = disponibilidad;
        this.tamaño = tamaño;
    }

    public int getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(int disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    @Override
    public String toString() {
        return "LD{" +
                "disponibilidad='" + disponibilidad + '\'' +
                ", tamaño=" + tamaño +
                ", autor='" + autor + '\'' +
                ", cantidad=" + cantidad +
                ", precio=" + precio +
                ", titulo='" + titulo + '\'' +
                '}';
    }
    public int prestar(int cantPrestar){
        if(disponibilidad>cantPrestar){
            return disponibilidad-=cantPrestar;


        }

        return cantPrestar;
    }
    public void devolver(){
        System.out.println("Ingrese el nombre del libro: ");
    }
    @Override
    public String mostrarlibro(){
        return  "Libro Digital: "+ getTitulo() + "Autor: "+ getAutor() + "Precio: " + getPrecio() + "Tamaño: " +  tamaño + "Disponibilidad: " + disponibilidad;
    }


}
