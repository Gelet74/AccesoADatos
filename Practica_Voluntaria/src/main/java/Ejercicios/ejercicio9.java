package Ejercicios;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Projections;

public class ejercicio9 {

    public static void main(String[] args) {

        MongoClient mongoCliente = MongoClients.create();
        MongoDatabase bdConcesionario = mongoCliente.getDatabase("Concesionario");

        MongoCollection<Document> colPersonas = bdConcesionario.getCollection("Personas");

       
        Bson filtro = Filters.size("coches", 2);
       
        Bson proyeccion = Projections.include("surname");

        MongoCursor<Document> cursor_personas = colPersonas.find(filtro)
                                                           .projection(proyeccion)
                                                           .iterator();

        System.out.println("Personas con 2 coches:");

        while (cursor_personas.hasNext()) {
            Document docPersona = cursor_personas.next();
            System.out.println("Surname: " + docPersona.getString("surname"));
        }
    }
}
