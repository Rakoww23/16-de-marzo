package LoDemás;
public class Ejercicio3 {

    public static void main(String[] args) {
        System.out.println(compare(2, 3));
        System.out.println(compare('a', 'b'));
        System.out.println(compare("Rafa","Rafa" ));
        String a = new String("Hola");
        String b = new String("Hola");
    }

    public static <T> boolean compare(T value1, T value2){
        return value1.equals(value2);
    }
}