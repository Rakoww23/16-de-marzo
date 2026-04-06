package Dias.Veintisiete;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> notas = new ArrayList<>();
        notas.add(70);
        notas.add(30);
        notas.add(90);
        notas.add(56);
        System.out.println(Ejercicio1.promedios(notas));
    }
}
