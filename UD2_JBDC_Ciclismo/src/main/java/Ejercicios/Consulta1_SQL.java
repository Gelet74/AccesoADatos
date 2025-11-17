package Ejercicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;
import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Consulta1_SQL {

	public static void main(String[] args) throws Exception  {
		Connection con=null;		
		PreparedStatement pstmt = null;//Clase que inyecta sql a la BD	
		Scanner escritor = new Scanner(System.in);
		String sql = null;
		String vcod, vtipo, vcolor = null;
		Integer vprem=null;
		
		//Leer valores interfaz
		Scanner tec = new Scanner(System.in);
		System.out.println("Código: ");
		vcod=tec.nextLine();
		
		System.out.println("Tipo: ");
		vtipo=tec.nextLine();

		System.out.println("Color: ");
		vcolor=tec.nextLine();
		
		System.out.println("Premio: ");
		vprem=tec.nextInt();
		tec.nextLine();
		
		try {
			Properties propiedades = new Properties();
			propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
			
			DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
			
			con = ds.getConnection();
			
			sql="insert into maillot values (?,?,?,?)";
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1, vcod);
			pstmt.setString(2, vtipo);
			pstmt.setString(3, vcolor);
			pstmt.setInt(4, vprem);
			
			
			
			Integer num=pstmt.executeUpdate();
			System.out.println("Filas insertadas: "+num);
			
		}catch (SQLException e) {
			e.printStackTrace();			
		}catch (FileNotFoundException e) {
			e.printStackTrace();	
		}catch (IOException e) {	
			e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		}	
	}
}