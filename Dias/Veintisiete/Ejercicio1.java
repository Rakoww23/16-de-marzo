package Dias.Veintisiete;

import java.util.ArrayList;

public class Ejercicio1 {
     ArrayList<Integer> notas = new ArrayList<>();
   
    public static double promedios(ArrayList<Integer> notas){
       
        int total = 0;
       

        for (int i = 0; i < notas.size(); i++) {
           total = total + notas.get(i);
        }
        int promedio = total / notas.size();
        System.out.println("El promedio es: ");
        return 1.0 * promedio;
    }

    
}
