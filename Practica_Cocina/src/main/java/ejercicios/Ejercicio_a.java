package ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio_a {

	public static void main(String[] args) {
		
		JSONParser parse = new JSONParser();
		JSONArray jArray= null;
		JSONObject jObject, jObject2 = null;
		
		try {	
			/*Obtener los ingredientes del gazpacho*/
			Object docobj = parse.parse(new FileReader("ficheros//cocina.json"));
		    jArray = (JSONArray) docobj;	    
		    
		    
		    System.out.println("--- Nombres de los Ingredientes del Gazpacho ---");
		    
		    for (Object obj : jArray) {
				jObject = (JSONObject) obj;
				
				String nombrePlato = (String) jObject.get("nombre");
				
				if ("Gazpacho".equalsIgnoreCase(nombrePlato)) {
					
					JSONArray ingredientesArray = (JSONArray) jObject.get("ingredientes");
					
					for (Object ingObj : ingredientesArray) {
						JSONObject ingrediente = (JSONObject) ingObj;
						
						String nombre = (String) ingrediente.get("nombre");
						
						System.out.println(" - " + nombre);
					}			
				}	
				}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
	  		
	}

}