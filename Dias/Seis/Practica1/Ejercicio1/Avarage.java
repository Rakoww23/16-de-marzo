package Dias.Seis.Practica1.Ejercicio1;

import java.util.ArrayList;

public class Avarage {
    public static void main(String[] args) {
        ArrayList<Integer> array = new ArrayList<>();
        array.add(70);
        array.add(80);
        array.add(54);
        array.add(100);
        System.out.println(getAverage(array));
    }
    public static int getAverage (ArrayList<Integer> array){
          int resultado = 0;
        for (Integer integer : array) {
          resultado = resultado + integer;
        }
        return resultado;
        

    }
    
}
