package Ejercicios;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.Scanner;

import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;

public class Consulta6_SQL {

	public static void main(String[] args) throws Exception {

		Scanner sc = new Scanner(System.in);

		String sentenciaSql = null;
		String sentenciaSql1 = null;
		String insertSql = null;
		PreparedStatement pstmt = null;

		Properties propiedades = new Properties();
		propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
		DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
		Connection con = ds.getConnection();
		
		System.out.println("--------------------------------------------------------------------");
		System.out.println("Inserta el nombre del equipo que quieres añadir un ciclista:");
		String nomeq = sc.nextLine();
		
		sentenciaSql = "SELECT COUNT(*) FROM equipo WHERE nomeq = ?";
		pstmt = con.prepareStatement(sentenciaSql);
		pstmt.setString(1, nomeq);
		
		ResultSet rs = pstmt.executeQuery();
		
		rs.next();
		Integer total = rs.getInt("COUNT(*)");
		
		if(total != 0) {
			System.out.println("Equipo encontrado en la base de datos");
			System.out.println("--------------------------------------------------------------------");
			sentenciaSql1 = "SELECT COUNT(*) FROM ciclista WHERE nomeq = ?";
			pstmt = con.prepareStatement(sentenciaSql1);
			pstmt.setString(1, nomeq);
			
			rs = pstmt.executeQuery();
			rs.next();
			Integer totalCiclista = rs.getInt("COUNT(*)");
			System.out.println("Ciclistas coincidentes en el equipo: "+totalCiclista);
			System.out.println("--------------------------------------------------------------------");
			
			if (totalCiclista < 5) {
			    System.out.println("Equipo con menos de 5 ciclistas (Es posible añadir más)");
			    insertSql = "INSERT INTO ciclista (nombre, nomeq, nacimiento) VALUES (?, ?, NULL)";
			    pstmt = con.prepareStatement(insertSql);
			    System.out.print("Introduce el nombre del nuevo ciclista: ");
			    String nombreCiclista = sc.nextLine();
			    pstmt.setString(1, nombreCiclista);
			    pstmt.setString(2, nomeq);
			    pstmt.executeUpdate();
			    System.out.println("Se ha introducido el nuevo ciclista correctamente.");
			    System.out.println("--------------------------------------------------------------------");
			}
			
			else {
				System.out.println("Lo sentimos, este equipo tiene 5 o más ciclistas (No se pueden añadir más).");
			}
			
		}
		
		else {
			System.out.println("Lo sentimos, este equipo no existe");
			System.out.println("--------------------------------------------------------------------");
		}
		
		sc.close();

	}

}
