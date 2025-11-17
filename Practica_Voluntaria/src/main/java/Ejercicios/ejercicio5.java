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
import com.mongodb.client.model.Projections;
import com.mongodb.client.model.Sorts;

public class ejercicio5 {

    public static void main(String[] args) {

        MongoClient mongoCliente = MongoClients.create();
        MongoDatabase bdConcesionario = mongoCliente.getDatabase("Concesionario");

        MongoCollection<Document> colCoches = bdConcesionario.getCollection("Coches");
        MongoCollection<Document> colPersonas = bdConcesionario.getCollection("Personas");

        Bson filtroPersona = Filters.eq("City", "London");
        MongoCursor<Document> cursor_personas = colPersonas.find(filtroPersona).iterator();

     
        while (cursor_personas.hasNext()) {
            Document docPersona = cursor_personas.next();
            List<Integer> coches = (List<Integer>) docPersona.get("coches");

            if (coches == null || coches.isEmpty()) {
                continue;
            }

           Bson filtroCoches = Filters.and(
                    Filters.lt("Year", 1994),
                    Filters.in("id_car", coches)
            );
         
            Bson proyeccion = Projections.fields(
                    Projections.include("Model", "Matrícula", "Value"),
                    Projections.excludeId()
            );

            
            MongoCursor<Document> cursorCoches = colCoches.find(filtroCoches)
                                                         .projection(proyeccion)
                                                         .sort(Sorts.ascending("Year"))
                                                         .iterator();

            while (cursorCoches.hasNext()) {
                Document docCoche = cursorCoches.next();
                System.out.println("Modelo: " + docCoche.getString("Model")
                        + " | Matrícula: " + docCoche.getString("Matrícula")
                        + " | Value: " + docCoche.get("Value"));
            }
           
        }
     
    }
}
