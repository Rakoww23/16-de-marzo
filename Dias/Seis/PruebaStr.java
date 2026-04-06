package Dias.Seis;

import java.util.List;
import java.util.stream.Collectors;

public class PruebaStr {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1,2,3,4,5,6);
        
        List <Integer> resultado = numeros.stream().filter(a -> a%2 == 0).map(number -> number * 10).collect(Collectors.toList());
        System.out.println(resultado);

    }
    

    
}
