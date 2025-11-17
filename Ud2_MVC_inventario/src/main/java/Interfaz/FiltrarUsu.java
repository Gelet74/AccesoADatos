package Interfaz;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import dao.DaoUsuario;
import excepciones.BusinessException;
import jdbc.ConexionJdbc;

public class FiltrarUsu {

	public static void main(String[] args) {
	ConexionJdbc conJdbc = null;
	Scanner tec=new Scanner (System.in);
	String nombre, ape1, ape2 = "";
	List <Integer> result = new ArrayList <Integer>();

	DaoUsuario daoUsuario = new DaoUsuario();
	

	System.out.println("Nombre de usuario:");
	nombre=tec.nextLine();
	
	System.out.println("Apellido 1 Usuario");
	ape1=tec.nextLine();
	
	System.out.println("Apellido 2 Usuario");
	ape2=tec.nextLine();
	
	try {		
		conJdbc=new ConexionJdbc ("Configuracion/propiedadesInventario.txt");
		conJdbc.conectar();
		
		result=daoUsuario.filtrar_nombre_apellidos(nombre, ape1, ape2);
		for (Integer id:result) {
			System.out.println(id);
		
		}	
	}catch (Exception e){
		e.printStackTrace();
	} finally{
		conJdbc.desconectar();
	}
	
	}
	}
	
	
