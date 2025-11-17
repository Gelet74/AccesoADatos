package Ejercicios;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;

public class ejercicio3 {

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
		
		/*3. Busca de los coches Ford del Year anterior al 2000 y posterior al 1995, su Value y ordenarlos por este campo.*/
		bsonFilter=Filters.and(Filters.eq("Model","Ford"),Filters.gte("Year", 1995), Filters.lte("Year", 2000));
		cursor_coches=colCoches.find(bsonFilter).sort(Sorts.ascending("Value")).iterator();
		
		while (cursor_coches.hasNext()) {
			dCoche=(Document)cursor_coches.next();
			System.out.println("Marca: "+dCoche.get("Model")+"--"+dCoche.get("Year")+"--"+dCoche.get("Value"));
			
		}
		
	
	}

}
