package psp.t2;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class VerProcesosTasklist {

	public static void main(String[] args) {
		try {
		Process p = Runtime.getRuntime().exec("cmd /c tasklist");
		try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
		String linea;
		while ((linea = br.readLine()) != null) {
		System.out.println(linea);
		}
		}
		int exit = p.waitFor();
		System.out.println("\nCódigo de salida: " + exit);
		} catch (Exception e) {
		e.printStackTrace();
		}
		}
		}
