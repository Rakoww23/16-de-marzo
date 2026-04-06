package PracticaGuiada1;

import java.util.Comparator;

public class ComparadorPorNombre implements Comparator <Producto>{

    @Override
    public int compare(Producto o1, Producto o2) {
        return o1.getName().compareTo(o2.getName()); 
    }
    
}
