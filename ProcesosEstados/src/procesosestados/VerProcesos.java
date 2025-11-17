package procesosestados;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class VerProcesos {

	public static void main(String[] args) {
		try {
			// Ejecuta comando de Windows para ver procesos activos
			Process proceso = Runtime.getRuntime().exec("tasklist");
			BufferedReader lector = new BufferedReader(
			new InputStreamReader(proceso.getInputStream()));
			String linea;
			while ((linea = lector.readLine()) != null) {
			System.out.println(linea);
			}
			lector.close();
			
			proceso.waitFor();
			System.out.println("\nCódigo de salida: " + proceso.exitValue());
			} catch (Exception e) {
			e.printStackTrace();
			}

	}

}
