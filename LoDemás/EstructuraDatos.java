package LoDemás;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class EstructuraDatos {
    
    public static void main(String[] args) {
        Collection <String> vehiculos = new ArrayList<>();

        vehiculos.add("Bicicleta");
        vehiculos.add("carro");
        vehiculos.add("helicoptero");
        vehiculos.add("tren");
        vehiculos.add("avion");

        vehiculos.forEach(vehiculo -> System.out.println(vehiculo));
    }
}