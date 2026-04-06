package PracticaGuiada1;

import java.util.Comparator;

public class ComparatorPorPrecio implements Comparator <Producto>{

    @Override
    public int compare(Producto o1, Producto o2) {
        return Integer.compare(o1.getPrice(), o2.getPrice());
    }
    
}
