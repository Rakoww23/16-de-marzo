package Dias.Seis.Practica1.Ejercicio1.Ejercicio2;

public class Main {
    public static void main(String[] args) {
        AlmacenImpl<Electronica> almacen1 = new AlmacenImpl<>();
        almacen1.guardar(new Electronica("Ipad", "Apple", 500));
        almacen1.guardar(new Electronica("Tablet", "Sansun", 900));
        almacen1.obtener(1);
        
    }
}
