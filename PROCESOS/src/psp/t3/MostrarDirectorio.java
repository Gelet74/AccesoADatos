package psp.t3;

import java.io.*;

public class MostrarDirectorio {
	public static void main(String[] args) {
		try {
			Process p = Runtime.getRuntime().exec("cmd /c dir");
			BufferedReader lector = new BufferedReader(new InputStreamReader(p.getInputStream()));
			String linea;
			while ((linea = lector.readLine()) != null) {
				System.out.println(linea);
			}
			lector.close();
			p.waitFor();
			System.out.println("Código de salida: " + p.exitValue());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
