import java.util.*;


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

public class FiltrosBiblioteca {

	public static void main(String[] args) {
		
		Document dLibro= null;
		Document dSocio= null;
		Document dPrestamo= null;
		
		Bson bsonFilter;
		
		String isbn ="";
		int numero=0;
		String socio="";
		
		//Conectamos al servidor
				MongoClient mongoCliente=MongoClients.create();
				//Conectamos a la base de datos
				MongoDatabase bdBiblioteca=mongoCliente.getDatabase("Biblioteca");
				//Conectamos a la coleccion
				MongoCollection colLibros=bdBiblioteca.getCollection("Libros");
				MongoCollection colSocios=bdBiblioteca.getCollection("Socios");
				MongoCollection colPrestamos=bdBiblioteca.getCollection("Prestamos");
				
				//MÉTODO QUE BUSCA TODOS LOS REGISTROS find()
				MongoCursor <Document> cursor_libros=colLibros.find().iterator(); 
				MongoCursor <Document> cursor_socios=colSocios.find().iterator(); 
				MongoCursor <Document> cursor_prestamos=colPrestamos.find().iterator();
				
				//while (cursor_libros.hasNext()) {
					
					//System.out.println(cursor_libros.next().toJson());
					
				//}
				//obtener el  primer registro del cursor
				//dLibro = (Document) colLibros.find().first();
				//System.out.println(dLibro.toJson());
				//obtener la lista de socios
			
				
				//while (cursor_socios.hasNext()) {
					
					//System.out.println(cursor_socios.next().toJson());
					//System.out.println(cursor_socios.next());
				//}	
								
				//obtener el primer socio
				//dSocio = (Document) colSocios.find().first();
				//System.out.println(dSocio.toJson());
				
				//OBTENER EL NOMBRE DE LOS SOCIOS, MÉTODO GET
				//cursor_socios=colSocios.find().iterator();
				//while (cursor_socios.hasNext()) {		
				//System.out.println("Nombre: "+cursor_socios.next().get("Nombre"));
				//}	
				
				//FILTROS
				/*BUSCAR UN LIBRO QUE SE TITULE "El Quijote"
				bsonFilter=Filters.eq("Titulo","El Quijote");
				dLibro=(Document)colLibros.find(bsonFilter).first();
				System.out.println(dLibro.toJson());
				System.out.println("Autor : " +dLibro.get("Autor"));*/
				
				/*BUSCAR LOS PRESTAMOS CON DOS LIBROS
				bsonFilter=Filters.size("libro",2);
				cursor_prestamos=colPrestamos.find(bsonFilter).iterator();
				while (cursor_prestamos.hasNext()) {
				System.out.println("Pretamos de 2 libros" + cursor_prestamos.next().toJson());					
				}*/
				
				/*LIBROS CON ISBN MAYOR QUE 45.000
				bsonFilter=Filters.gt("ISBN",45000);
				cursor_libros=colLibros.find(bsonFilter).iterator();
				while (cursor_libros.hasNext()) {;
				System.out.println(cursor_libros.next().toJson());
				}*/
				
				/*BUSCAR LOS LIBROS DE FOLLET
				bsonFilter=Filters.eq("autor.apellido","Follet");
				cursor_libros=colLibros.find(bsonFilter).iterator();
				while (cursor_libros.hasNext()) {
				System.out.println("Título: "+cursor_libros.next().get("titulo"));
				}*/
				
				/*BUSCAR LOS SOCIOS QUE HAN TENIDO PRESTADO 446854
				bsonFilter=Filters.eq("libro.isbn","456779");
				cursor_prestamos=colPrestamos.find(bsonFilter).iterator();
				while (cursor_prestamos.hasNext()) {
					System.out.println("Número de socio: "+cursor_prestamos.next().get("socio"));
				}*/
				
				//OBTENER EL NUMERO DE SOCIO
				/*bsonFilter=Filters.eq("libro.isbn","456779");
				cursor_prestamos=colPrestamos.find(bsonFilter).iterator();
				while (cursor_prestamos.hasNext()) {
				dSocio=(Document) cursor_prestamos.next().get("socio");
				System.out.println("Número de socio: "+dSocio.get("num_socio"));
				}*/
				
				/*OBTENER EL NOMBRE DEL SOCIO QUE SE HA LLEVADO EL LIBRO
				int numero=(int) dSocio.get("num_socio");
				bsonFilter=Filters.eq("Num_socio",numero);
				Document doc2=(Document)colSocios.find(bsonFilter).first();
				System.out.println("Nombre: "+doc2.get("Nombre"));*/
				
				/*SACAR LOS LIBROS QUE TIENEN MÁS DE 500 PÁGINAS Y QUE SON DE LA EDITORIAL PLAZA&JANES
				bsonFilter=Filters.and (Filters.gt("páginas", 500),
						                Filters.eq("editorial", "Plaza&Janes"));				
				cursor_libros=colLibros.find(bsonFilter).iterator();
				while (cursor_libros.hasNext()) {
				dLibro=(Document)cursor_libros.next();
				System.out.println("Título: "+dLibro.get("titulo")+" --Páginas: "+dLibro.get("páginas"));
				}*/
				
				/*BUSCAR LIBROS CON AÑO MAYOR DE 200 Y DE MÁS DE 500 PÁGINAS
				bsonFilter=Filters.and (Filters.gt("año_publicacion", 2000),
                                        Filters.gt("páginas", 500));				
                 cursor_libros=colLibros.find(bsonFilter).iterator();
                 while (cursor_libros.hasNext()) {
                 dLibro=(Document)cursor_libros.next();
                 System.out.println("--Título: " +dLibro.get("titulo")+"--Año Publicación: " +dLibro.get("año_publicacion")+" --Páginas: "+dLibro.get("páginas"));
                 }*/
                 
                 /*BUSCAR LIBROS EDITADOS ENTRE 2010 Y 2020
                 bsonFilter=Filters.and (Filters.gte("año_publicacion", 2010),
                            Filters.lte("año_publicacion", 2020));				
                 cursor_libros=colLibros.find(bsonFilter).iterator();
                 while (cursor_libros.hasNext()) {
                 dLibro=(Document)cursor_libros.next();
                 System.out.println("--Título: " +dLibro.get("titulo")+" --Año Publicación: " +dLibro.get("año_publicacion"));
                 }*/
                 
				 /*BUSCAR LOS LIBROS DE LA EDITORIAL «Debolsillo»
                 bsonFilter=Filters.eq("editorial", "Debolsillo");
                 cursor_libros=colLibros.find(bsonFilter).iterator();
                 while (cursor_libros.hasNext()) {
                 dLibro=(Document)cursor_libros.next();
                 System.out.println("--Título: " +dLibro.get("titulo")+" --Editorial: " +dLibro.get("editorial"));
                 }*/
				
				//MOSTRAR EL NOMBRE DEL SOCIO 2
				/*bsonFilter=Filters.eq("Num_socio",2);
				dSocio=(Document)colSocios.find(bsonFilter).first();
				System.out.println("Nombre : " +dSocio.get("Nombre"));*/
				
				//POYECCIONES
				/*MOSTRAR LA FECHA DE PRESTAMO Y FECHA DEVOLUCIÓN DEL LIBRO DEL SOCIO 2
				bsonFilter=Filters.eq("socio.num_socio","2");
				cursor_prestamos=colPrestamos.find(bsonFilter)
						.projection(Projections.fields(Projections.include("fecha_pres", "fecha_dev"),
						Projections.excludeId())).iterator();
				while (cursor_prestamos.hasNext()) {
					
					System.out.println("Préstamos "+cursor_prestamos.next().toJson());
				}*/
					
				/*SACAR LOS LIBROS QUE TIENEN MÁS DE 500 PÁGINAS Y QUE SON DE LA EDITORIAL PLAZA&JANES
				  ORDENADO POR NÚMERO DE PÁGINAS ASCENDENTE
				bsonFilter=Filters.and (Filters.gt("páginas", 500),
						                Filters.eq("editorial", "Plaza&Janes"));				
				cursor_libros=colLibros.find(bsonFilter)
						      .sort(Sorts.ascending("páginas")).
						      projection(Projections.fields(Projections.include("autor.nombre","páginas"),
						      Projections.excludeId())).iterator();
				while (cursor_libros.hasNext()) {
				System.out.println("Libros Plaza&Janes ordenado: "+cursor_libros.next().toJson());
				}*/
				
				/*BUSCAR LOS LIBROS (TITULO, NOMBRE AUTOR) QUE SEAN DE AUTORES DE NACIONALIDAD AMERICANA 
				O DE LA EDITORIAL PLANETA
				bsonFilter=Filters.or (Filters.eq("autor.nacionalidad", "Americano"),
		                   Filters.eq("editorial", "Planeta"));
				cursor_libros=colLibros.find(bsonFilter).iterator();
				while (cursor_libros.hasNext()) {
				dLibro=(Document)cursor_libros.next();	
			    System.out.println("--Título: " +dLibro.get("titulo")+" --Editorial: " +dLibro.get("editorial"));
				}*/
				
				/*MOSTRAR LA FECHA DE PRÉSTAMO DEL LIBRO PRESTADO AL SOCIO NUM_SOCIO 1
				 bsonFilter=Filters.eq("socio.num_socio", "1");
              cursor_prestamos=colPrestamos.find(bsonFilter).iterator();
              while (cursor_prestamos.hasNext()) {
              dPrestamo=(Document)cursor_prestamos.next();
              System.out.println("--Fecha: " +dPrestamo.get("fecha_pres"));
              }*/
				
				/*BUSCAR LIBROS EDITADOS ENTRE 1990 Y 2000 
				 bsonFilter=Filters.and (Filters.gte("año_publicacion", 1990),
		                   Filters.lte("año_publicacion", 2000));
              cursor_libros=colLibros.find(bsonFilter).iterator();
              while (cursor_libros.hasNext()) {
              dLibro=(Document)cursor_libros.next();
              System.out.println("Título: " +dLibro.get("titulo")+" Año de publicación: "+dLibro.get("año_publicacion"));
              }*/
				
				 /*MOSTRAR EL TITULO DE LOS LIBROS ESCRITOS POR ISAAC ASIMOV
				bsonFilter=Filters.and (Filters.eq("autor.nombre", "Isaac"),
		                   Filters.eq("autor.apellido", "Asimov"));
				cursor_libros=colLibros.find(bsonFilter).iterator();
				while (cursor_libros.hasNext()) {
				dLibro=(Document)cursor_libros.next();	
			    System.out.println("--Título: " +dLibro.get("titulo"));
			    }*/
				
			    /*MOSTRAR EL NOMBRE DE LOS SOCIOS QUE SE HAN LLEVADO PRESTADO EL LIBRO DE TITULO "EL QUIJOTE"
				bsonFilter=Filters.eq("titulo", "El Quijote");
				cursor_libros=colLibros.find(bsonFilter).iterator();
                while (cursor_libros.hasNext()) {
                dLibro=(Document)cursor_libros.next();
                isbn = (String) dLibro.get("ISBN");
                System.out.println(dLibro.get("ISBN"));
                }
                bsonFilter=Filters.eq("libro.isbn", isbn);
                cursor_prestamos=colPrestamos.find(bsonFilter).iterator();
                while (cursor_prestamos.hasNext()) {
                dPrestamo=(Document)cursor_prestamos.next().get("socio");
                String numSocioStr = (String) dPrestamo.get("num_socio");
                numero = Integer.parseInt(numSocioStr);
                System.out.println(dPrestamo.get("num_socio"));
                }
                bsonFilter=Filters.eq("Num_socio", numero);
                cursor_socios=colSocios.find(bsonFilter).iterator();
                while (cursor_socios.hasNext()) {
                dSocio=(Document)cursor_socios.next();
                System.out.println("El nombre del socio es: "+dSocio.get("Nombre"));                	
                }*/
                
                
				/*MOSTRAR EL TITULO DE LOS LIBROS QUE TIENE PRESTADOS EL SOCIO CON NOMBRE "JAVIER GARCÍA"
				bsonFilter=Filters.eq("Nombre", "Javier Garcia");
                cursor_socios=colSocios.find(bsonFilter).iterator();
                while (cursor_socios.hasNext()) {
                dSocio=(Document)cursor_socios.next();
                numero=(int) dSocio.get("Num_socio");
                System.out.println(dSocio.get("Num_socio"));                	
                }
                socio=String.valueOf(numero);
                bsonFilter = Filters.eq("num_socio", socio);
                cursor_prestamos = colPrestamos.find(bsonFilter).iterator();

                while (cursor_prestamos.hasNext()) {
                dPrestamo =(Document) cursor_prestamos.next();
                isbn = (String) dPrestamo.get("isbn");
                System.out.println(dPrestamo.get(isbn));    
                }*/
				
				/*MOSTRAR EL TÍTULO Y EL AUTOR DE LOS LIBROS DE LA EDITORIAL PLANETA ORDENADOS POR AÑO DE EDICIÓN
				bsonFilter=Filters.eq("editorial", "Planeta");
				cursor_libros=colLibros.find(bsonFilter).sort(Sorts.descending("año_publicacion")).iterator();
				while (cursor_libros.hasNext()) {
				dLibro=(Document)cursor_libros.next();	
				Document autor = (Document) dLibro.get("autor");
				System.out.println("AUTOR: "+autor.get("nombre")+" "+autor.get("apellido")+" "+dLibro.get("titulo"));
				}*/
				
				/*MOSTRAR EL TITULO Y LA EDITORIAL (PROYECCION) DE LOS LIBROS ORDENADOS POR NÚMERO DE PÁGINAS
				bsonFilter=Filters.gt("páginas",1);
				cursor_libros=colLibros.find(bsonFilter)
						      .sort(Sorts.ascending("páginas")).
						      projection(Projections.fields(Projections.include("titulo", "editorial"),
						      Projections.excludeId())).iterator();
				while (cursor_libros.hasNext()) {
					System.out.println(cursor_libros.next().toJson());
					}
				/*MOSTRAR EL TITULO DE LOS LIBROS QUE TIENEN ALGÚN PRÉSTAMO*/
				
				/*ACTUALIZAR LA FECHA_DEV DEL SOCIO 1
				bsonFilter = Filters.eq("socio.num_socio", "1");
				colPrestamos.updateOne(bsonFilter, new Document("$set", new Document ("fecha_dev", new Date("2025/11/01"))));*/
			
				/*BORRAR LOS LIBROS DE MENOS DE 350 PÁGINAS
				bsonFilter = Filters.lt("páginas", 350);
				colLibros.deleteMany(bsonFilter);*/	
								
	}

}
