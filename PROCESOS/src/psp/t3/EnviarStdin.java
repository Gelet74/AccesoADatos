package psp.t3;

import java.io.*;

public class EnviarStdin {
	public static void main(String[] args) throws Exception {
		Process p = new ProcessBuilder("cmd", "/c", "findstr", "/R", "IPv4").start();
		try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(p.getOutputStream()))) {
			bw.write("Linea1\nIPv4: 192.168.1.10\nOtra cosa"); // Simula entrada
		}
		try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
			String s;
			while ((s = br.readLine()) != null)
				System.out.println("MATCH: " + s);
		}
		p.waitFor();
	}
}