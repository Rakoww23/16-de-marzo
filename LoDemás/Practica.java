package LoDemás;
public class Practica{

    public static void main(String[] args) {
        String name = "Jered";
        Double money = 6.7;
        Integer age = 19;
        System.out.println(show(name) + " " + show(money) + " " + show(age));
        
    }

    public static <T> T show (T value){
        return value;
    }

}