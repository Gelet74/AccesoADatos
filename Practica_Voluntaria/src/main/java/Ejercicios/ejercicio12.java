package Ejercicios;

import java.util.ArrayList;
import java.util.List;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

public class ejercicio12 {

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
		
		/*Modificarla persona con id_persona:4 y añade a su array de coches el nuevo coche con id_coche:200*/
		 bsonFilter = Filters.eq("id_persona", 4);
		 Document persona = (Document) colPersonas.find(bsonFilter).first();
		 
		 if (persona != null) {
		        
		        List<Integer> coches = (List<Integer>) persona.get("coches");
		        if (coches == null) {
		            coches = new ArrayList<Integer>();
		        }
		        System.out.println("Persona actualizada: " + persona.toJson());

		        colPersonas.replaceOne(Filters.eq("id_persona", 4), persona);
		    } else {
		        System.out.println("No se encontró la persona con id_persona 4.");
		    }

	}

}
