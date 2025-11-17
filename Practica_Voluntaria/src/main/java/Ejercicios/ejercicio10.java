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

public class ejercicio10 {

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
		
		/*Modificar el modelo del coche_id 101 valor 2000.*/
		
		bsonFilter = Filters.eq("id_car", 101);
		   Document cocheAntes = (Document) colCoches.find(bsonFilter).first();
	        if (cocheAntes != null) {
	            System.out.println("Antes: " + cocheAntes.toJson());

	            // Actualizar el campo "Model" a "2000"
	            colCoches.updateOne(bsonFilter, Updates.set("Model", "2000"));

	            // Mostrar documento después de la modificación
	            Document cocheDespues = (Document) colCoches.find(bsonFilter).first();
	            System.out.println("Después: " + cocheDespues.toJson());
	        } else {
	            System.out.println("No se encontró ningún coche con id_car 101");
	        }


	}

}
