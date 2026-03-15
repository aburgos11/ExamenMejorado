import java.util.ArrayList;
import java.util.Scanner;

public class GestionTienda {
    private static ArrayList<Producto> productos = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[]args) {
        productos = Persistencia.cargarDatos();
        int opcion;
        do {
            System.out.println("---- GESTION DE TIENDA ----");
            System.out.println("¿Qué acciçon quieres realizar?");
            System.out.println("1. Listar productos");
            System.out.println("2. Añadir producto");
            System.out.println("3. Actualizar stock");
            System.out.println("4. Guardar y salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> listarProductos();
                case 2 -> agregarProducto();
                case 3 -> actualizarStock();
                case 4 -> guardar();
                
            }

        } while (opcion != 4);

        
    }


    public static void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos guardados para mostrar");
        } else {
            for(int i = 0; i < productos.size(); i++) {
                System.out.println(productos.get(i));
            }
        }
    }

    public static void agregarProducto() {

        System.out.println("Introduce el nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.println("Introduce el precio del producto: ");
        Double precio = sc.nextDouble();
        System.out.println("Introduce la cantidad de stock disponible");
        int stock = sc.nextInt();
        sc.nextLine();
        try {
            Producto producto = new Producto(nombre, precio, stock);
            productos.add(producto);
            System.out.println("Producto añadido correctamente.");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public static void actualizarStock() {
        System.out.println("Escribe el ID del producto cuyo stock quieres modificar");
        int id = sc.nextInt();
        sc.nextLine();
        Producto productoBuscado = buscarProducto(id);

        if (productoBuscado != null) {
            System.out.println("¿Cuánto ha variado el stock? (número entero positivo para añadir, negativo para quitar)");
            int cambioStock = sc.nextInt();
            sc.nextLine();
            int nuevoStock = productoBuscado.getStock() + cambioStock;
            try {
                productoBuscado.modificarStock(nuevoStock);
                System.out.println("Stock actualizado correctamente.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("No se ha encontrado ese producto");
        }
        
       
    }
    public static Producto buscarProducto (int id) {
        for (Producto producto : productos) {
            if (producto.getId() == id) {

                return producto;
            }
        }
        
        return null;
    }

    public static void guardar() {
        Persistencia.guardarDatos(productos);
    }
    
    public static void cargar(){
        Persistencia.cargarDatos();
    }


}












/*

System.out.println("");





*/
