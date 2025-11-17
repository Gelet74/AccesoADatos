package Ejercicios;

import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

public class ejercicio8 {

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
		
		/*Buscar la persona «surname» propietaria, nombre y ciudad del coche 107.*/
		int idBuscado = 107;

	    while (cursor_personas.hasNext()) {
	        Document docPersona = cursor_personas.next();
	        List<Integer> coches = (List<Integer>) docPersona.get("coches");
	        if (coches != null && coches.contains(idBuscado)) {
	            System.out.println("Surname: " + docPersona.get("surname")
	                    + " | id_persona: " + docPersona.get("id_persona")
	                    + " | City: " + docPersona.get("City"));
	        }
	    }


	}

}
