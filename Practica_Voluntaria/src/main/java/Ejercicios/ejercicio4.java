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

public class ejercicio4 {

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
		
		
		/*Buscar el coche Ford o Rolls y de la persona Juan, obtener la matrícula de los coches.*/		
		
		Bson filtroPersona = Filters.eq("surname", "Juan"); 
		Document persona = (Document) colPersonas.find(filtroPersona).first();

		bsonFilter = Filters.in("Model", "Ford", "Rolls");
		MongoCursor<Document> cursorCoches = colCoches.find(bsonFilter).iterator();
	  List<Integer> cochesPersona = (List<Integer>) persona.get("coches"); 
		
		if (persona.get("coches") != null) {
			 while (cursorCoches.hasNext()) {
			        Document docCoche = cursorCoches.next();
			        Integer id_car = (Integer) docCoche.get("id_car");

			        if (cochesPersona.contains(id_car)) {
			            System.out.println("id_car: " + id_car
			                + " | Matrícula: " + docCoche.get("Matrícula")
			                + " | surname: " + persona.get("surname"));
			        }
			    }
		} else {
			System.out.println("La persona " + persona.get("surname") + " no tiene coches.");
		}
		


		System.out.println("-------------------------------");
	}
            
		
	
	}

