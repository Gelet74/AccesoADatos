package Interfaz;

import java.util.Scanner;

import dao.DaoDepartamento;
import jdbc.ConexionJdbc;
import pojo.Departamento;

public class BorrarDepartamento {

	public static void main(String[] args) {
		
		ConexionJdbc conJdbc = null;		
		DaoDepartamento daoDepartamento = new DaoDepartamento();
		Integer id = null;
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Id del departamento");
		id = teclado.nextInt();
		teclado.nextLine();
		

		
		try {
			//conectar a la base de datos
			conJdbc = new ConexionJdbc("Configuracion/propiedadesInventario.txt");
			conJdbc.conectar();
			//creamos el departamento
			//d = new Departamento();
			//d.setNombre(id);
			daoDepartamento.borrar(id);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conJdbc.desconectar();

		}
		

	}

}
