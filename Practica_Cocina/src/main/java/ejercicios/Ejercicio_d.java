package ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio_d {

public static void main(String[] args) {
		
		JSONParser parse = new JSONParser();
		JSONObject jObject = null; 
		Object docobj;
        
		String INGREDIENTE_BUSCADO = "Huevo";
        int LOTES_A_PREPARAR = 3;
        
        int huevosTortilla = 0;
        int huevosBizcocho = 0;
        
		try {
			docobj = parse.parse(new FileReader("ficheros//cocina.json"));
			JSONArray jArray = (JSONArray) docobj;
			
						
			for (Object obj : jArray) {
				jObject = (JSONObject) obj;
				String nombrePlato = (String)jObject.get("nombre");
				
				
				JSONArray ingredientesPlato = (JSONArray) jObject.get("ingredientes");			
				for (Object ingObj : ingredientesPlato) {
						JSONObject ingrediente = (JSONObject) ingObj;
						String nombreIngrediente = (String)ingrediente.get("nombre");
	
                        if (nombreIngrediente.equalsIgnoreCase(INGREDIENTE_BUSCADO)) {
                            
                            String strCantidad = (String)ingrediente.get("cantidad");
                            
                            int cantidadBase = 0;
                            
                                String numStr = strCantidad.split(" ")[0]; 
                                cantidadBase = Integer.parseInt(numStr);
                           
                            
                            if (nombrePlato.equalsIgnoreCase("Tortilla española")) {
                                huevosTortilla = cantidadBase;
                            } else if (nombrePlato.equalsIgnoreCase("Bizcocho")) {
                                huevosBizcocho = cantidadBase;
                            }
                        }
					}	
			}
            
            int totalTortilla = huevosTortilla * LOTES_A_PREPARAR;
            int totalBizcocho = huevosBizcocho * LOTES_A_PREPARAR;
            int totalGeneral = totalTortilla + totalBizcocho;

            System.out.println("--- Cálculos para " + LOTES_A_PREPARAR + " lotes de cada plato ---");
            System.out.println("Tortilla española (Base: " + huevosTortilla + " ud) x " + LOTES_A_PREPARAR + " = " + totalTortilla + " huevos");
            System.out.println("Bizcocho (Base: " + huevosBizcocho + " ud) x " + LOTES_A_PREPARAR + " = " + totalBizcocho + " huevos");
            System.out.println("-----------------------------------------------------------------");
            System.out.println("TOTAL de huevos necesarios (3 Tortillas + 3 Bizcochos): " + totalGeneral + " huevos");
            
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
	}
}
