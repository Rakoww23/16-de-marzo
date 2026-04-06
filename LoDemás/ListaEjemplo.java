package LoDemás;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class ListaEjemplo {
    
   public static void main(String[] args) {
        List <String> list = new ArrayList<>();
        LinkedList<String> linked = new LinkedList<>();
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
        //list.addAll(list2);
        //System.out.println(list.size());
        //System.out.println(list.contains("Sandia"));
        /* 
        System.out.println(list.equals(list3));
        System.out.println(list.remove("fresa"));
        System.out.println(list.removeAll(list2));
        System.out.println(list.containsAll(list2));
         */
        //System.out.println(list.get(0));
        //list.set(0, "kiwi");
        //System.out.println(list.get(0));

        //System.out.println(list.indexOf("Sandia"));

        //System.out.println(list.remove(0));

        linked.add("abrigo");
        linked.add("mediar");
        linked.add("botas");
        linked.addFirst("bufanda");
        linked.addLast("bufanda");

        System.out.println(linked.getLast());
        System.out.println(linked.getFirst());

    

   }
}