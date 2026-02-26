import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int opcion,cantidad,cantPrestar,disponibilidad,precio,peso;
        String titulo,autor,respuesta;
        double tamaño;
        int codigo= 0;
        int codigo1=0;
        Scanner teclado = new Scanner(System.in);
        List<libro> lista = new ArrayList<>();
        do{

            System.out.println("\n===== MENÚ DE LIBROS =====");
            System.out.println("1. Crear un libro impreso");
            System.out.println("2. Crear un libro digital");
            System.out.println("3. Mostrar un libro");
            System.out.println("4.Buscar libro por el titulo");
            System.out.println("Seleccione una opción: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("=======Bienvenido al creador de libros impresos=====");
                    System.out.println("Ingresa el titulo de su libro: ");
                    titulo = teclado.next();
                    System.out.println("Ingresa el nombre del autor: ");
                    autor = teclado.next();
                    System.out.println("Ingrese el precio del libro: ");
                    precio = teclado.nextInt();
                    System.out.println("Ingrese la cantidad de ejemplares: ");
                    cantidad=teclado.nextInt();
                    System.out.println("Ingrese el peso del libro: ");
                    peso= teclado.nextInt();
                    codigo++;
                    lista.add(new LI(autor, cantidad, codigo, precio, titulo, peso));
                    System.out.println("\nlibro registrado correctamente");
                    System.out.println(lista);
                    break;
                case 2:

                    System.out.println("=======Bienvenido al creador de libros digitales=====");
                    System.out.println("Ingresa el titulo de su libro: ");
                    titulo = teclado.next();
                    System.out.println("Ingresa el nombre del autor: ");
                    autor = teclado.next();
                    System.out.println("Ingrese el precio del libro: ");
                    precio = teclado.nextInt();
                    System.out.println("Ingrese la cantidad de ejemplares: ");
                    cantidad=teclado.nextInt();
                    System.out.println("Ingrese el tamaño ");
                    tamaño=teclado.nextDouble();
                    System.out.println("Ingrese la disponibilidad: ");
                    disponibilidad=teclado.nextInt();
                    codigo++;
                    lista.add(new LD(autor, cantidad, codigo, precio, titulo, disponibilidad, tamaño));
                    System.out.println("\nLibro registrado correctamente");
                    System.out.println(lista);
                    break;
                case 3:
                    System.out.println("\n===== LISTADO DE LIBROS =====");
                    for (libro li : lista) {
                        if(li instanceof LD){
                            System.out.println(li);
                        } else  if(li instanceof LI) {

                            System.out.println(li);
                        }

                    }

                case 4:
                    boolean encontrar=false;
                    System.out.println("=====BIENVENIDO A BUSCAR EL LIBRO POR SU TITULO===");
                    teclado.nextLine();
                    System.out.println("Ingrese el titulo del libro: ");
                    respuesta= teclado.nextLine();
                    for (libro li : lista) {
                        if(li.getTitulo().equalsIgnoreCase(respuesta)){
                            System.out.println("LIBRO ENCONTRADO");
                            System.out.println(li.mostrarlibro());
                            encontrar=true;
                            break;
                        }else{
                            System.out.println("No se ha encontrado el libro");
                        }
                    }











            }



        }while (opcion != 3);

    }
}