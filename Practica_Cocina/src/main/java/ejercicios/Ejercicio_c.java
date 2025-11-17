package ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio_c {

	public static void main(String[] args) {
		
		JSONParser parse = new JSONParser();
		JSONArray jArray= null;
		JSONObject jObject, jObject2 = null;
		
		Object docobj;
		
		try {
			/*Obtener que platos se ofrecen como primero y que ingredientes tienen*/			
			docobj = parse.parse(new FileReader("ficheros//cocina.json"));
			jArray = (JSONArray) docobj;
			System.out.println("-- PLATOS OFRECIDOS COMO PRIMEROS --");
			
			for (Object obj : jArray) {
				jObject = (JSONObject) obj;
				String platos =(String)jObject.get("tipo");
				
				if (platos.equalsIgnoreCase("Primero")) {
			    	System.out.println("- "+jObject.get("nombre"));
			    	
			    	
			    	System.out.println("\n-- INGREDIENTES DE "+jObject.get("nombre"));
			    	JSONArray ingredientesPlato = (JSONArray) jObject.get("ingredientes");
			    	
			    	for (Object ingObj : ingredientesPlato) {
						JSONObject ingrediente = (JSONObject) ingObj;
					    String nombreIngrediente = (String)ingrediente.get("nombre");
					    
					      	System.out.println("   - " + nombreIngrediente);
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
