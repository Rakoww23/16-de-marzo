package Dias.Veintisiete;

public class Producto implements Comparable<Producto> {

    private String name;
    private double price;
    private int quantity;

    public Producto(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public int compareTo(Producto otra) {
        return quantity - otra.quantity;
    }
    
}
