package Ejercicios;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

public class ejercicio1 {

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

		/*1. Buscar los coche de modelo Rolls, obtener el json con la información del coche.*/
		System.out.println(" ---Coches de modelo Rolls--- ");
			
		bsonFilter=Filters.eq("Model","Rolls");
		cursor_coches = colCoches.find(bsonFilter).iterator();
		while (cursor_coches.hasNext()) {
		
		System.out.println(cursor_coches.next().toJson());		
			}	
	}
	}