package Interfaz;

import java.util.Scanner;

import dao.DaoDepartamento;
import jdbc.ConexionJdbc;
import pojo.Departamento;

public class InsertarDepartamento {

	public static void main(String[] args) {

		ConexionJdbc conJdbc = null;
		Departamento d = null;
		DaoDepartamento daoDepartamento = new DaoDepartamento();
		String nombre_d = null;

		//valores de entrada	
		Scanner teclado = new Scanner(System.in);
		System.out.println("Nombre del departamento");
		nombre_d = teclado.nextLine();

		try {
			//conectar a la base de datos
			conJdbc = new ConexionJdbc("Configuracion/propiedadesInventario.txt");
			conJdbc.conectar();
			//creamos el departamento
			d = new Departamento();
			d.setNombre(nombre_d);
			daoDepartamento.grabar(d);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conJdbc.desconectar();

		}
	}

}
