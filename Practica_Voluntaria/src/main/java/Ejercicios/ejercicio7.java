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

public class ejercicio7 {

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
		
		/*Buscar el coche, obtener json con toda la información, que contiene el modelo una «r» (investiga con que función puedes buscar en una
		  cadena), ordenados por marca.*/
		bsonFilter = Filters.regex("Model", "r", "i");
	    MongoCursor<Document> cursorCoches = colCoches.find(bsonFilter)
	            .sort(new Document("Model", 1)) // Orden ascendente por Model
	            .iterator();

	    while (cursorCoches.hasNext()) {
	        Document docCoche = cursorCoches.next();
	        System.out.println(docCoche.toJson());
	    }
	}

}
