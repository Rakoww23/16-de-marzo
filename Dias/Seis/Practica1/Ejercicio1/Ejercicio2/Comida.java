package Dias.Seis.Practica1.Ejercicio1.Ejercicio2;

public class Comida {
   
    private String nombre;
    private String fechaDeVencimiento;
    private int cantidad;


    public Comida() {

    }

  
    public Comida(String nombre, String fechaDeVencimiento, int cantidad) {
        this.nombre = nombre;
        this.fechaDeVencimiento = fechaDeVencimiento;
        this.cantidad = cantidad;
    }

   
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

  
    public String getFechaDeVencimiento() {
        return fechaDeVencimiento;
    }

    public void setFechaDeVencimiento(String fechaDeVencimiento) {
        this.fechaDeVencimiento = fechaDeVencimiento;
    }


    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}