package ejercicios;

import java.util.ArrayList;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

public class ejercicio1 {

	public static void main(String[] args) {
		
		MongoClient mongoCliente=MongoClients.create();
		//Conectamos a la base de datos
		MongoDatabase bdBConcesionario=mongoCliente.getDatabase("Concesionario");
		//Conectamos a la coleccion
		MongoCollection colPersonas=bdBConcesionario.getCollection("Personas");
		MongoCollection colCoches=bdBConcesionario.getCollection("Coches");
		
			
		Document filtro = new Document("City", "London");
        MongoCursor<Document> cursor_personas = colPersonas.find(filtro).iterator();
		
		ArrayList<Persona> listaPersonas = new ArrayList<>();
		
		while (cursor_personas.hasNext()) {
            Document doc = cursor_personas.next();

            String surname = doc.getString("surname");
            int id_persona = doc.getInteger("id_persona");
            String city = doc.getString("City");

            Persona persona = new Persona(surname, id_persona, city);
            listaPersonas.add(persona);
        }

        // Mostrar resultados
        for (Persona p : listaPersonas) {
            System.out.println(p);
        }

	}

}
