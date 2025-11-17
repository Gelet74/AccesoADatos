package psp.t3;

import java.io.*;

public class RedirigirSalida {
	public static void main(String[] args) {
		try {
			ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "ping www.google.com");
			pb.redirectOutput(new File("ping.txt"));
			Process p = pb.start();
			p.waitFor();
			System.out.println("Resultado guardado en ping.txt");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
