package ejercicios;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.mongodb.client.*;
import org.bson.Document;

import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

  public class ejercicio2 {

    public static void main(String[] args) {
        try {
            
            Gson gson = new Gson();
            Type tipoLista = new TypeToken<List<Plato>>() {}.getType();
            List<Plato> platos = gson.fromJson(new FileReader("fichero/cocina.json"), tipoLista);

           
            MongoClient mongoClient = MongoClients.create();
            MongoDatabase db = mongoClient.getDatabase("Cocina");
            MongoCollection<Document> coleccion = db.getCollection("platos");

            
            for (Plato p : platos) {
                List<Document> ingredientesDoc = new ArrayList<>();
                for (Ingrediente ing : p.getIngredientes()) {
                    ingredientesDoc.add(new Document("nombre", ing.getNombre())
                                        .append("cantidad", ing.getCantidad()));
                }

                Document doc = new Document("nombre", p.getNombre())
                        .append("tipo", p.getTipo())
                        .append("ingredientes", ingredientesDoc);

                coleccion.insertOne(doc);
                System.out.println("Insertado: " + p.getNombre());
            }

            mongoClient.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
