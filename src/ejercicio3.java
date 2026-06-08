import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        //1.Crear un `HashMap<String,String>`
        Map<String, Integer> agenda = new HashMap<>();
        //2. Para cada contacto solicitar: Nombre y Teléfono.
        Scanner sc = new Scanner(System.in);
        int cantidad = 5;

        for (int i = 0; i < cantidad; i++) {
            System.out.println("Ingrese los datos para agregar un contacto a su agenda: ");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Teléfono: +569");
            Integer telefono = sc.nextInt();
            sc.nextLine();

            //3. Guardar la información en el Map.
            agenda.put(nombre, telefono);
        }

        //4. Mostrar todos los contactos registrados.
        for (Map.Entry<String, Integer> entry : agenda.entrySet()) {
            System.out.println(entry.getKey() + "=" + entry.getValue());
        }

        //5. Solicitar un nombre.
        System.out.println("Ingrese el nombre de contacto: ");
        String name = sc.nextLine();

        //6.Mostrar el teléfono asociado a ese nombre
        if (agenda.containsKey(name)) {
            System.out.println(name+"="+agenda.get(name));
        }

    }
}