package Ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ejercicio9 {

private static final String FILE_PATH = "Ficheros\\JSON_productos.json";
    
    // Variables ya declaradas
    static JSONParser parse = new JSONParser();
    static JSONArray jArray = null;
    static JSONObject jObject, jObject2 = null;

    public static void main(String[] args) {
        
        // DECLARAMOS EL SCANNER AQUÍ para cerrarlo de forma segura al final
        Scanner scanner = new Scanner(System.in);
        
        try {
            // --- 1. BLOQUE DE LECTURA (READ) ---
            try (FileReader reader = new FileReader(FILE_PATH)) {
                Object docobj = parse.parse(reader);
                jArray = (JSONArray) docobj;
                System.out.println("Archivo JSON leído. Contiene " + jArray.size() + " productos.");
            }
            
            // --- 2. CONSTRUCCIÓN DEL NUEVO PRODUCTO ---
            // Si hay un error en la lectura, esta parte no se ejecuta.
            if (jArray != null) {
                // Creamos y llenamos los objetos JSON con el Scanner
                jObject = new JSONObject(); 
                jObject2 = new JSONObject(); 
                
                System.out.println("\n--- INGRESO DE NUEVO PRODUCTO ---");
                
                System.out.print("Nombre del Producto: ");
                jObject.put("nombre_producto", scanner.nextLine());

                System.out.print("Precio (ej. 99.99): ");
                jObject.put("precio", Double.parseDouble(scanner.nextLine())); 

                System.out.print("Stock: ");
                jObject.put("stock", Integer.parseInt(scanner.nextLine()));

                System.out.print("Tipo de Producto (ej. Hogar): ");
                jObject.put("tipo_producto", scanner.nextLine());
                
                JSONArray categoriasArray = new JSONArray();
                System.out.print("Categorías (separadas por coma): ");
                String categoriasStr = scanner.nextLine();
                for (String cat : categoriasStr.split(",")) {
                    categoriasArray.add(cat.trim());
                }
                jObject.put("categorias", categoriasArray);
                
                System.out.println("\n--- UBICACIÓN ---");
                System.out.print("Almacén: ");
                jObject2.put("almacen", scanner.nextLine());
                System.out.print("Estantería: ");
                jObject2.put("estanteria", scanner.nextLine().toUpperCase());
                System.out.print("Pasillo: ");
                jObject2.put("pasillo", scanner.nextLine());
                
                jObject.put("ubicacion", jObject2);

                // 3. AÑADIR el nuevo objeto al JSONArray
                jArray.add(jObject);
                System.out.println("Producto construido y añadido a la lista en memoria.");
            }

            // --- 4. BLOQUE DE ESCRITURA (WRITE) ---
            if (jArray != null) {
                try (FileWriter fileWriter = new FileWriter(FILE_PATH)) {
                    fileWriter.write(jArray.toJSONString()); 
                    System.out.println("Archivo JSON sobrescrito correctamente.");
                }
            }
            
        } catch (IOException e) {
            System.err.println("Error de I/O (Ruta o Permisos incorrectos): " + e.getMessage());
        } catch (ParseException e) {
            System.err.println("Error al parsear el JSON: El archivo está mal formado.");
        } catch (NumberFormatException e) {
            System.err.println("Error de formato: Asegúrate de introducir números para Precio y Stock.");
        } finally {
            // CERRAR EL SCANNER SOLO UNA VEZ AL FINAL DEL PROGRAMA
            if (scanner != null) {
                scanner.close();
            }
        }
    }
}
