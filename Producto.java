import java.io.Serializable;

public class Producto implements Serializable {
    private int id;
    private String nombre;
    private Double precio;
    private int stock;

    private static int contadorId = 0;

    public Producto (String nombre, Double precio, int stock) {
        setId();
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);

    }
    
    public void setId() {
        contadorDeId();
        this.id = contadorId;
    }
    public int getId() {
        return this.id;
    }

    
    public String getNombre() {
        return this.nombre;
    }


    public void setPrecio(Double precio) {
        if(precio <= 0) {
            throw new IllegalArgumentException("ERROR: El precio no puede ser de 0 euros o menos");
        }
        this.precio = precio;
    }
    public double getPrecio() {
        return this.precio;
    }


    public void setStock(int stock) {
        if(stock < 0) {
            throw new IllegalArgumentException("ERROR: No se puede almacenar un stock negativo");
        }
        
        this.stock = stock;
    }
    public int getStock() {
        return this.stock;
    }
    public void modificarStock(int nuevoStock) {
        if (nuevoStock < 0) {
            throw new IllegalArgumentException("ERROR: No se puede retirar más stock que el disponible");
        }
        this.stock = nuevoStock;
    }


    public void contadorDeId() {
        contadorId ++;
    }

    @Override

    public String toString() {
        return "[ID: " + id + "] " + nombre + " - " + precio + "€" + " (Stock: " + stock + ")";
    }
}
