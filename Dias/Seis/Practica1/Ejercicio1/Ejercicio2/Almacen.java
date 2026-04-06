package Dias.Seis.Practica1.Ejercicio1.Ejercicio2;

public interface Almacen<T> {
    public void guardar(T elemento);
    public T obtener (int indice);
    public int cantidad(T elemento);

}
