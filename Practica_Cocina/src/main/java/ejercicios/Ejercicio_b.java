package ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio_b {

	public static void main(String[] args) {
		
		JSONParser parse = new JSONParser();
		JSONArray jArray= null;
		JSONObject jObject, jObject2 = null;
		
		Object docobj;
		try {
			/*Obtener todos los platos (nombre) que tiene el ingrediente tomate*/
			docobj = parse.parse(new FileReader("ficheros//cocina.json"));
			jArray = (JSONArray) docobj;
			
			System.out.println("--- Platos Que Incluyen Tomates ---");
			
			for (Object obj : jArray) {
				jObject = (JSONObject) obj;
								
				JSONArray ingredientesPlato = (JSONArray) jObject.get("ingredientes");
				
				for (Object ingObj : ingredientesPlato) {
					JSONObject ingrediente = (JSONObject) ingObj;
				    String nombreIngrediente = (String)ingrediente.get("nombre");
				    
				    if (nombreIngrediente.equalsIgnoreCase("tomate")) {
				    	System.out.println("-"+jObject.get("nombre"));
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