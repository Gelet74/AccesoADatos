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
import com.mongodb.client.model.Updates;

public class ejercicio11 {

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
		
		/*Añadir un coche Modelo Mercedes año:2001 id_coche:200 valor:3500.*/
		Document nuevoCoche = new Document("Model", "Mercedes")
	            .append("Year", 2001)
	            .append("id_car", 200)
	            .append("Value", 3500)
	            .append("Matrícula", "00000M");

	   
	    colCoches.insertOne(nuevoCoche);

	    System.out.println("Coche insertado: " + nuevoCoche.toJson());

		
		
		

	}

}
