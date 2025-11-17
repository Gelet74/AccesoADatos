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

public class Consulta5_SQL {

		public static void main(String[] args) throws Exception {

			Scanner sc = new Scanner(System.in);

			String sentenciaSql = null;
			PreparedStatement pstmt = null;

			Properties propiedades = new Properties();
			propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
			DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
			Connection con = ds.getConnection();
			
			System.out.println("Inserta el dorsal del ciclista:");
			Integer dorsal = sc.nextInt();
			
			sentenciaSql = "SELECT dorsal FROM etapa WHERE dorsal = ?";
			pstmt = con.prepareStatement(sentenciaSql);
			pstmt.setInt(1, dorsal);
			
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) {
				System.out.println("El ciclista SI ha ganado alguna etapa");
			}
			
			else {
				System.out.println("El ciclista NO ha ganado alguna etapa");
			}
			
			sc.close();

		}

}