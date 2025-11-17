package psp.t3;

import java.io.*;

public class DirEnCarpeta {
	public static void main(String[] args) throws Exception {
		File carpeta = new File("C:\\Windows");
		ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "dir");
		pb.directory(carpeta);
		Process p = pb.start();
		try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
			String s;
			while ((s = br.readLine()) != null)
				System.out.println(s);
		}
		p.waitFor();
	}
}