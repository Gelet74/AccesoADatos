package psp.t3;

import java.io.*;

public class ErrorAArchivo {
	public static void main(String[] args) throws Exception {
		ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "comando_inexistente");
		pb.redirectError(new File("errores.txt"));
		Process p = pb.start();
		p.waitFor();
		System.out.println("Errores en errores.txt (Exit=" + p.exitValue() + ")");
	}
}