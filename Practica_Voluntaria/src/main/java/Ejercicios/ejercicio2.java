package Ejercicios;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;

public class ejercicio2 {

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
		
		/*2. Buscar los coches modelo Ford,obtener de la colección coche el surname de la persona propietaria.*/
		bsonFilter=Filters.eq("Model","Ford");
		cursor_coches = colCoches.find(bsonFilter).iterator();
		
		while (cursor_coches.hasNext()) {
            dCoche = cursor_coches.next();
            int idCoche = ((Integer)dCoche.get("id_car"));
            Bson filtroPersona = Filters.in("coches", idCoche);
            dPersona = (Document) colPersonas.find(filtroPersona).first();

            if (dPersona != null) {
                System.out.println("Coche Ford (id_car " + idCoche + ") → Propietario: " + dPersona.getString("surname"));
            } else {
                System.out.println("Coche Ford (id_car " + idCoche + ") → Propietario no encontrado");
            }                 
		
		}
	}

}