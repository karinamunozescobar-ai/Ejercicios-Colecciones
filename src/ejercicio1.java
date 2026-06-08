import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ejercicio1 {
    public static void main(String[] args) {

        //Crear un para almacenar productos
        List <String> productos = new ArrayList<>();

        //Preguntar al usuario cuántos productos desea registrar.
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese cantidad de productos desea registrar: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        //Solicitar cada producto y agregarlo a la lista.
        for (int i=0 ; i<cantidad ; i++ ){
            System.out.print("Ingrese el nombre del producto: ");
            String nombre = sc.nextLine();
            productos.add(nombre);
        }
        //Mostrar todos los productos registrados.
        for (String producto : productos){
            System.out.println(producto);
        }

    }

}

