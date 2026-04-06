package LoDemás;
import java.util.ArrayList;
import java.util.LinkedList;

public class Performance {
    public static void main(String[] args) {
        int tamanoLista = 100000;
        ArrayList<Integer> arrayList = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList();


        long inicioArrayList = System.nanoTime();
            for (int i = 0; i < tamanoLista; i++) {
                arrayList.get(i);
            }
        long finalArrayList = System.nanoTime();
        System.out.println("ArrayList Tiempo de inseción al inicio " + (finalArrayList - inicioArrayList) + " ns");

        long inicioLinkedList = System.nanoTime();
        for (int i = 0; i < tamanoLista; i++) {
            linkedList.get(i);
        }

        long finalLinkedList = System.nanoTime();
        System.out.println("LinkedList - tiempo de insecion al inicio: " + (finalLinkedList - inicioLinkedList) + " ns");

    }
}
