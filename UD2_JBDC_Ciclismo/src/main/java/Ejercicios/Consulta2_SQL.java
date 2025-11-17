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

public class Consulta2_SQL {

	public static void main(String[] args) {
		Connection con=null;		
		PreparedStatement pstmt = null;
		String sql=null;
		//enstrada
		Integer vdorsal=null;
		//salida
		Integer vnetapa=null;
		String vnombre=null;
		
		Scanner tec=new Scanner(System.in);
		System.out.println("Dorsal");
		vdorsal =tec.nextInt();
		tec.nextLine();

		try {
			Properties propiedades = new Properties();
			propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
			DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
			con=ds.getConnection();
			
			sql="Select nombre, netapa from ciclista c join etapa e on c.dorsal =e.dorsal where c.dorsal =?";
			
			pstmt=con.prepareStatement(sql);
			pstmt.setInt(1, vdorsal);
			
			ResultSet rs= pstmt.executeQuery();
			while (rs.next()) 
			{vnetapa=rs.getInt("netapa");
				vnombre=rs.getString("nombre");			
			
			System.out.println(vnombre+" - "+vnetapa);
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
