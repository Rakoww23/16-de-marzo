import java.util.ArrayList;
import java.util.Collection;

public class ListaEjemplo {
    
   public static void main(String[] args) {
        Collection <String> list = new ArrayList<>();
        Collection <String> list2 = new ArrayList<>();
        Collection <String> list3 = new ArrayList<>();
        list2.add("Banano");
        list2.add("Sandia");

        list.add("fresa");
        list.add("uvas");
        list.add("naranja");

        list3.add("fresa");
        list3.add("uvas");
        list3.add("naranja");

        //System.out.println(list.isEmpty());
        list.addAll(list2);
        //System.out.println(list.size());
        //System.out.println(list.contains("Sandia"));
        System.out.println(list.equals(list3));
        System.out.println(list.remove("fresa"));
        System.out.println(list.removeAll(list2));
        System.out.println(list.containsAll(list2));
    
   }
}   