package Ejercicios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;
import javax.sql.DataSource;

import org.apache.commons.dbcp.BasicDataSourceFactory;

import java.io.FileInputStream;

public class Conectar {

	public static void main(String[] args) throws Exception {

		PreparedStatement pstmt = null;
		Scanner escritor = new Scanner(System.in);
		String SQL = "";
		Integer vprem = null;
		// Cargar parametros del fichero de propiedades
		Properties propiedades = new Properties();
		propiedades.load(new FileInputStream("configuracion\\propCiclismo.txt"));
		// Crear conexion de DataSource con el fichero propCiclismo
		DataSource ds = BasicDataSourceFactory.createDataSource(propiedades);
		// Me creo la conexion con+
		Connection con = ds.getConnection();

		System.out.println("conectado!");
		// Leer info. del SQL
		System.out.println("Incremento!");
		vprem = escritor.nextInt();
		// LanzaSQL
		SQL = "UPDATE premios SET cantidad=cantidad+?";
		pstmt = con.prepareStatement(SQL); // lanza sql, "?" es el parametro que es sustituido por "vprem"

		// metodo setxxx asigna al = en posición 1 el valor la variabke
		pstmt.setInt(1, vprem);
		pstmt.executeUpdate();
		
//insertwr nuevo premio
		SQL = "INSERT into premios values(?,?,?)";
		pstmt = con.prepareStatement(SQL);
		pstmt.setInt(1, 20);
		pstmt.setString(2, "ss");
		pstmt.setInt(3, 2);
		pstmt.executeUpdate();
	}

}
