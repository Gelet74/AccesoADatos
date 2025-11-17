package ejercicios;

import com.jayway.jsonpath.JsonPath;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class Ejercicio_e {

	public static void main(String[] args) throws IOException {
		
	      File file = new File("ficheros/cocina.json");

	        // a) Obtener los ingredientes del gazpacho
	        List<String> ingredientesGazpacho = JsonPath.read(file, "$[?(@.nombre == 'Gazpacho')].ingredientes[*].nombre");
	        System.out.println("Ingredientes del gazpacho: " + ingredientesGazpacho);

	        // b) Obtener los platos que tienen tomate
	        List<String> platosConTomate = JsonPath.read(file, "$[?(@.ingredientes[*].nombre anyof ['Tomate'])].nombre");
	        System.out.println("Platos con tomate: " + platosConTomate);
		
		
		
	}

}
