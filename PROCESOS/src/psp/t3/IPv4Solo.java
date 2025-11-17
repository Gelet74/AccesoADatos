package psp.t3;

import java.io.*;

public class IPv4Solo {
	public static void main(String[] args) throws Exception {
		Process p = Runtime.getRuntime().exec("cmd /c ipconfig /all");
		try (BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
			String s;
			while ((s = br.readLine()) != null)
				if (s.contains("IPv4"))
					System.out.println(s.trim());
		}
		p.waitFor();
		System.out.println("Exit: " + p.exitValue());
	}
}
