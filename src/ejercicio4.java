import java.util.ArrayList;
import java.util.List;

public class ejercicio4 {
    public static void main(String[] args) {
        //1. Cree una lista de notas.
        List<Double> notas = new ArrayList<>();


        //2. Agregue varias notas al ArrayList.

        notas.add(7.0);
        notas.add(6.3);
        notas.add(5.5);
        notas.add(4.4);
        notas.add(3.8);
        notas.add(2.4);
        notas.add(1.3);
        notas.add(0.3);


        //3. Utilice Stream para mostrar únicamente las notas aprobadas.
        //Considere aprobadas las notas mayores o iguales a 4.0.
        notas.stream()
                .filter(nota -> nota >= 4.0)
                .forEach(System.out::println);


         //4. Contar cuántas notas aprobadas existen.
        long total = notas.stream() .filter(nota -> nota >= 4.0) .count();
        System.out.println(total);

    }
}
