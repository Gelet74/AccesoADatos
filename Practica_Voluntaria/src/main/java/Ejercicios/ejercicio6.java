package Ejercicios;

import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

public class ejercicio6 {

	public static void main(String[] args) {
		Bson bsonFilter;
		Document dCoche= null;
		Document dPersona= null;
		
		MongoClient mongoCliente=MongoClients.create();
		
		MongoDatabase bdConcesionario=mongoCliente.getDatabase("Concesionario");
		
		MongoCollection colCoches=bdConcesionario.getCollection("Coches");
		MongoCollection colPersonas=bdConcesionario.getCollection("Personas");
		
		MongoCursor <Document> cursor_coches=colCoches.find().iterator(); 
		MongoCursor <Document> cursor_personas=colPersonas.find().iterator(); 
		/*Obtener la ciudad de las personas que tienen dos coches*/

		 while (cursor_personas.hasNext()) {
		        Document docPersona = (Document) cursor_personas.next();
		        List<Integer> coches = (List<Integer>) docPersona.get("coches");
		        if (coches != null && coches.size()==2) {
		        	System.out.println("surname: " + docPersona.get("surname") + " | Coches: " + coches.size() + " | Ciudad: " + docPersona.get("City"));					
				}
		        
		 }		
		System.out.println("-------------------------------");
	
	}

}
