package Dias.Veintisiete;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class Ejemplo {
    public static void main(String[] args) {
        Set<String> set1 = new TreeSet();
        Queue<Integer> cola = new LinkedList<>();
        PriorityQueue<String> cola2 = new PriorityQueue<>();

        cola2.offer("Carlos");
        cola2.offer("Ana");
        cola2.offer("Luis");

        while (!cola2.isEmpty()) {
            System.out.println(cola2.poll());
        }
        /* 
        set1.add("Adam");
        set1.add("Mary");
        set1.add("Anissa");
        set1.add("Katy");
        set1.add("Nazareth");

        cola.offer(20);
        cola.offer(10);

        for (String s : set1) {
            System.out.println(s);
            
        }
        System.out.println(cola.poll());
        System.out.println(cola.peek());
        */
       
    }
    

}
