import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ejercicio2 {
    public static void main(String[] args) {

        //Crear un `HashSet<String>` para almacenar nombres de usuario
        Set<String> nombreUsuario = new HashSet<>();

        //Preguntar cuántos usuarios se desean registrar.
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese cuantos Usuarios desea agregar a la lista: ");
        int cantidad = sc.nextInt();
        sc.nextLine();

        //Solicitar cada nombre.
        for (int i=0 ; i<cantidad ; i++ ) {
            System.out.print("Ingrese el nombre del nuevo usuario: ");
            String nombre = sc.nextLine();
            //Intentar agregarlo al Set.

            if(!nombreUsuario.add(nombre)){
                //Si el usuario ya existe, mostrar:
                System.out.println("Usuario repetido");
            }

        }
        //Mostrar todos los usuarios únicos registrados.
        for (String usuario : nombreUsuario){
            System.out.println(usuario);
        }

        //Mostrar cuántos usuarios únicos existen.
        int total = nombreUsuario.size();
        System.out.println("Hay "+total+" usuarios en la lista.");

    }
}
