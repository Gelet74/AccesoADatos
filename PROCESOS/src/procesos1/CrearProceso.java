package procesos1;

import java.io.File;

public class CrearProceso {
	public static void main(String[] args) {
		try {
		String comando = System.getProperty("os.name").toLowerCase().contains("win")
		? "calc.exe" // Windows
		: "gedit"; // Linux
		ProcessBuilder pb = new ProcessBuilder(comando);
		pb.start(); // Lanza el proceso
		System.out.println("Proceso lanzado: " + comando);
		} catch (Exception e) {
		e.printStackTrace();
		}
		}
}