package Ejercicios;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class productos {
	


	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		JSONParser parse = new JSONParser();
		JSONArray jArray= null;
		JSONObject jObject, jObject2 = null;
		
		try {
			/*1.- OBTENER EL NOMBRE DE TODOS LOS PRODUCTOS
			Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
			jArray = (JSONArray) docobj;;
			for (Object obj : jArray) {
				jObject = (JSONObject) obj;
	            
	            System.out.println("- " + jObject.get("nombre_producto"));
	        }
        }*/
				
			
			
			/*2.- OBTENER EL NOMBRE Y EL PRECIO DE LOS PRODUCTOS DEL TIPO "ROPA*/
			/*Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
		    jArray = (JSONArray) docobj;*/
		    
		    /*for (Object obj : jArray) {
		        jObject = (JSONObject) obj;

		        String tipo = (String) jObject.get("tipo_producto");
		       
		        if ("Ropa".equals(tipo)) {
		            String nombre = (String) jObject.get("nombre_producto");
		            double precio = (double) jObject.get("precio"); 
		            System.out.println("NOMBRE: " + nombre + " | PRECIO: " + precio);
		        }
		     }*/	
		    
		  /*3.- MOSTRAR TODA LA INFORMACIÓN DE "PANTALONES LEVI's 501"
		    Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
		    jArray = (JSONArray) docobj;
		    for (Object obj : jArray) {
		        jObject = (JSONObject) obj;
		        String nombre = (String) jObject.get("nombre_producto");  
		        
		        if ("Pantalones Levi's 501".equals(nombre)) {
		        System.out.println("Nombre Del Producto: "+jObject.get("nombre_producto"));
		        System.out.println("Precio: "+jObject.get("precio")+" €");
		        System.out.println("Categorías: "+jObject.get("categorias"));
		        System.out.println("Stock: "+jObject.get("stock"));
		        
		        System.out.println("Ubicación: "+jObject.get("ubicacion"));
		        
		        System.out.println("Tipo de producto: "+jObject.get("tipo_producto"));
		        }
		    }*/
		  /*4.- MOSTRAR EL NOMBRE Y EL STOCK DE LOS PRODUCTOS QUE ESTÁN EN EL "ALMACÉN 1" Y QUE SU PRECIO ES INFERIOR A 15
		    Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
		    jArray = (JSONArray) docobj;
		    for (Object obj : jArray) {
		        jObject = (JSONObject) obj;
		        double precio = (double)jObject.get("precio");
		        JSONObject ubicacion = (JSONObject) jObject.get("ubicacion");
		        
                String almacen = (String) ubicacion.get("almacen");
                
                if (almacen.equals("Almacén 1") && precio > 15) {
                    System.out.println("Producto: " + jObject.get("nombre_producto") +
                                       ", Stock: " + jObject.get("stock"));
                }
		      }*/
		    
		   /*5.- MOSTRAR EL NOMBRE Y LA UBICACIÓN COMPLETA DE LOS PRODUCTOS CON UN STOCK MENOR DE 50
		        Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
		        jArray = (JSONArray) docobj;
		        for (Object obj : jArray) {
		        jObject = (JSONObject) obj;
		       
		        long stockLong = (Long) jObject.get("stock");
                int stock = (int) stockLong;
		        
		        if (stock<50) {
		        System.out.println("NOMBRE: "+jObject.get("nombre_producto"));
		        System.out.println("Ubicación: "+jObject.get("ubicacion"));
		        }
		        }*/ 
		    /*6.- MOSTRAR LOS PRODUCTOS NOMBRE Y TIPO DE LOS PRODUCTOS QYE ESTÁN EN EL PASILLO 3 DEL ALMACÉN 3 
		        Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
		        jArray = (JSONArray) docobj;
		        for (Object obj : jArray) {
		        jObject = (JSONObject) obj;
		       
		        JSONObject Jubicacion=(JSONObject) jObject.get("ubicacion");
		        String pasillo=(String) Jubicacion.get("pasillo");
		        String almacen=(String) Jubicacion.get("almacen");
		        
		        if ("Pasillo 3".equals(pasillo) && "Almacén 3".equals(almacen)) {
		        	
		        	System.out.println("NOMBRE: "+jObject.get("nombre_producto"));
		        	System.out.println("TIPO: "+jObject.get("tipo_producto"));
		        }    
		      	        
		     }*/  
		   /*8.- MOSTRAR CUANTOS PRODUCTOS HAY DE LA CATEGORÍA DEPORTES*/
		     	int contador = 0;	
		        Object docobj = parse.parse(new FileReader("Ficheros\\JSON_productos.json"));
		        jArray = (JSONArray) docobj;
		        for (Object obj : jArray) {
		        jObject = (JSONObject) obj;
		        String categoria=(String) jObject.get("tipo_producto");
		        if ("Deportes".equals(categoria)){		          
		          contador ++;
		        }			       
		    }    
		        System.out.println("EN TOTAL APARECE "+contador+" VECES");
		        
		  
			
		     
		        
		        
		        
		   
		}catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
	
	}
	

}


