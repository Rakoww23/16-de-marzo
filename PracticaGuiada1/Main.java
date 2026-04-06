package PracticaGuiada1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List <Producto> products = new ArrayList<>(List.of(new Producto("Jabon", 500, 2), 
    new Producto("Galletas", 300, 3), new Producto("Picaritas", 800, 10))
    );

    printList(products);
    Collections.sort(products);
    System.out.println();

    Collections.sort(products, (p1,p2) -> p1.getName().compareTo(p2.getName()));

    Collections.sort(products, new ComparatorPorPrecio());
    printList(products);
    System.out.println();
        
    }
    public static void printList(List<Producto>lista){
        for (Producto producto : lista) {
            System.out.println(producto);
        }
    }
}
