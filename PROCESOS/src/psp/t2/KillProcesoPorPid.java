package psp.t2;

import java.io.*;
import java.util.regex.*;

public class KillProcesoPorPid {
	public static void main(String[] args) {
		try {
			// 1) Lanzamos Notepad para tener un objetivo claro
			Process abierto = Runtime.getRuntime().exec("notepad.exe");
			Thread.sleep(1000);
			// 2) Encontrar el PID de notepad.exe con tasklist
			Process listar = Runtime.getRuntime().exec("cmd /c tasklist /FI \"IMAGENAME eq notepad.exe\"");
			BufferedReader br = new BufferedReader(new InputStreamReader(listar.getInputStream()));
			String linea, pid = null;
			Pattern patron = Pattern.compile("^notepad\\.exe\\s+(\\d+).*", Pattern.CASE_INSENSITIVE);
			while ((linea = br.readLine()) != null) {
				Matcher m = patron.matcher(linea);
				if (m.find()) {
					pid = m.group(1);
					break;
				}
			}
			br.close();
			if (pid == null) {
				System.out.println("No se encontró notepad.exe");
				return;
			}
			System.out.println("PID de notepad.exe = " + pid);
			// 3) Matar el proceso por PID
			Process matar = Runtime.getRuntime().exec(new String[] { "cmd", "/c", "taskkill /PID " + pid + " /F" });
			BufferedReader br2 = new BufferedReader(new InputStreamReader(matar.getInputStream()));
			System.out.println("\nSalida de taskkill:");
			while ((linea = br2.readLine()) != null)
				System.out.println(linea);
			br2.close();
			// 4) Verificación (debería no aparecer ya)
			Process verificar = Runtime.getRuntime().exec("cmd /c tasklist /FI \"IMAGENAME eq notepad.exe\"");
			BufferedReader br3 = new BufferedReader(new InputStreamReader(verificar.getInputStream()));
			System.out.println("\nVerificación:");
			while ((linea = br3.readLine()) != null)
				System.out.println(linea);
			br3.close();
			// Cerrar handle del que abrimos (por seguridad)
			try {
				abierto.destroy();
			} catch (Exception ignored) {
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
