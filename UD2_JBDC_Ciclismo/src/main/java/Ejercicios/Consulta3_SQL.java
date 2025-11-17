package Ejercicios;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;

public class Consulta3_SQL {

	public static void main(String[] args) {
		Connection con=null;		
		PreparedStatement pstmt = null;
		String sql=null;
		//enstrada
		String vequipo=null;
		//salida
		String vciudad=null;
		
		
		Scanner tec=new Scanner(System.in);
		System.out.println("EQUIPO: ");
		vequipo =tec.nextLine();
						
		try {
			Properties propiedades = new Properties();
			propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
			DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
			con=ds.getConnection();
			
			sql="Select salida from etapa e join ciclista c on c.dorsal =e.dorsal"+
			" where c.nomeq =?";
			
			pstmt=con.prepareStatement(sql);
			pstmt.setString(1, vequipo);
			
			ResultSet rs= pstmt.executeQuery();
			while (rs.next()) 
			{vciudad=rs.getString("salida");		
			
			System.out.println(vciudad);			
			}
			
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
