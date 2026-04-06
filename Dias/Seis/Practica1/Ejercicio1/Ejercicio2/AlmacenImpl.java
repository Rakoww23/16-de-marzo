package Dias.Seis.Practica1.Ejercicio1.Ejercicio2;

import java.util.ArrayList;

public class AlmacenImpl <T> implements Almacen <T> {



    ArrayList<T> array = new ArrayList<>();

    @Override
    public void guardar(T elemento) {
        array.add(elemento);
    }

    @Override
    public T obtener(int indice) {
       return array.get(indice);
    }

    @Override
    public int cantidad(T elemento) {
        return array.size();
    }



}
