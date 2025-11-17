package psp.t2;

import java.io.*;
import java.util.*;

public class ProcesosWindows {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Nombre del proceso a buscar (ej. javaw.exe): ");
		String objetivo = sc.nextLine().trim();
		sc.close();
		try {
		Process p = Runtime.getRuntime().exec("cmd /c tasklist");
		try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
		String linea;
		System.out.println("\nCoincidencias:");
		while ((linea = br.readLine()) != null) {
		if (linea.toLowerCase().contains(objetivo.toLowerCase())) {
		System.out.println(linea);
		}
		}
		}
		} catch (IOException e) {
			e.printStackTrace();
			}
			}
}
