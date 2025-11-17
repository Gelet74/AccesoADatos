import java.util.*;

import org.bson.Document;

import com.mongodb.client.*;

public class Insertar {

	public static void main (String [] args) {
		
		//Conectamos al servidor
		MongoClient mongoCliente=MongoClients.create();
		//Conectamos a la base de datos
		MongoDatabase bdBiblioteca=mongoCliente.getDatabase("Biblioteca");
		//Conectamos a la coleccion
		MongoCollection colLibros=bdBiblioteca.getCollection("Libros");
		MongoCollection colSocios=bdBiblioteca.getCollection("Socios");
		MongoCollection colPrestamos=bdBiblioteca.getCollection("Prestamos");
		
		Document doc_libro= new Document("ISBN", 456779)
				.append("Titulo", "La sombra del viento")
				.append("Autor", new Document("Nombre", "Carlos")
				.append("Apellidos","Zafon")); 
		
		//colLibros.insertOne(doc_libro); 
		
				
		Document doc_libro2= new Document("ISBN", 46885)
				.append("Titulo", "Sira")
				.append("Autor", new Document("Nombre", "Maria")
				.append("Apellidos",new Document ("Apellido 1",  "Dueñas")
				.append("Apellido 2", "Vinuesa")));
		//colLibros.insertOne(doc_libro2); 
		
		Document doc_socio=new Document("Nombre", "Luis")
				.append("Apellidos", new Document ("Apellido 1", "Garcia")
				.append("Apellido 2", "Martin"))				
				.append("Num_socio", 12345);
		//colSocios.insertOne(doc_socio);
		
		//insertar prestamo
		
		ArrayList<Document>arrayLibros=new ArrayList<Document>();
		Document Libro1=new Document ("isbn","446854");
		Document Libro2=new Document ("isbn","456779");
		arrayLibros.add(Libro1);
		arrayLibros.add(Libro2);
		
		Document doc_prestamo=new Document ("fecha_dev", new Date (2025-9-29))
				.append("fecha_pres", new Date (2025-9-1))
				.append("socio", new Document ("num_socio", "2"))
				.append ("libro", arrayLibros);		
				
				
			colPrestamos.insertOne (doc_prestamo);
		
	}
}
