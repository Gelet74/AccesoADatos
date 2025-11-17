package Ejercicios;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;

public class Consulta4_SQL {

	public static void main(String[] args) {
		Connection con=null;		
		PreparedStatement pstmt = null;
		String sql=null;
	
		
		try {
			Properties propiedades = new Properties();
			propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
			DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
			con=ds.getConnection();
			
			sql = "SELECT COUNT(*) AS total FROM etapa";			
			pstmt=con.prepareStatement(sql);
			
			
			ResultSet rs= pstmt.executeQuery();
			 if (rs.next()) {
	                int total = rs.getInt("total");
	                System.out.println("Número total de etapas: " + total);
				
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