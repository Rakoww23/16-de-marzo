package Dias.Veintisiete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Ejercicio3 {
    public static void main(String[] args) {
        List<Task> task = new ArrayList<>();
        task.add(new Task("Limpiar", 1));
        task.add(new Task("Jugar", 2));
        task.add(new Task("Dormir", 3));

        List<Integer> lista = new LinkedList<>(List.of(4,6,3,8,9,2));
        //Collections.sort(lista);
        //Collections.reverse(lista);
        //System.out.println(lista);
        System.out.println(task);        
    }
}
