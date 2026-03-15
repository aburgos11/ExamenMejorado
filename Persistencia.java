import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Persistencia {
    private final static String ARCHIVO = "productos.csv";

    public static void guardarDatos(ArrayList<Producto> lista) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO))) {
            for (Producto p : lista) {
                String linea = String.format("%d;%s;%.2f;%d", 
                p.getId(), p.getNombre(), p.getPrecio(), p.getStock());
                bw.write(linea);
                bw.newLine();
            }
            System.out.println("Archivo guardado con éxito.");
        } catch (IOException e) {
            System.err.println("Error al escribir el archivo: " + e.getMessage());
        }
    }

    public static ArrayList<Producto> cargarDatos() {
        ArrayList<Producto> listaCargada = new ArrayList<>();
        File file = new File(ARCHIVO);

        if (!file.exists()) return listaCargada;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                String nombre = datos[1];
                double precio = Double.parseDouble(datos[2].replace(",", "."));
                int stock = Integer.parseInt(datos[3]);

                listaCargada.add(new Producto(nombre, precio, stock));
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        return listaCargada;
    }
}
