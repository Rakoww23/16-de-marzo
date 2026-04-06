package Dias.Veintisiete;

import java.util.ArrayList;

import java.util.Collections;
import java.util.List;

public class Contains {
    public static void main(String[] args) {
        List<String> listString = new ArrayList<>(List.of("Angelica", "Isaac", "Rafa", "Ana"));
        Collections.sort(listString);
        System.out.println(listString);
    }
}
