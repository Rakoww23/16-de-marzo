package LoDemás;
public class Ejercicio2 {
    
    public static void main(String[] args) {
        Integer num1 = 54;
        Integer num2 = 20;
        String name1 = "Diego";
        String name2 = "Fausto";
        Double money1 = 9.3;
        Double money2 = 8.2;
        swap(num1, num2);
        swap(name1, name2);
        swap(money1, money2);
    }
    public static <T> void swap(T value1, T value2){
        System.out.println("The values are: " + value1 + " " + value2);
        T temp = value1;
        value1 = value2;
        value2 = temp;
        System.out.println("Swapped values are: " +  value1 + " " + value2 );
    } 

}
