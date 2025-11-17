package psp.t3;

import java.io.*;

public class WhoAmIConTimestamp {
	public static void main(String[] args) throws Exception {
		ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "whoami");
		pb.redirectOutput(new File("usuario_" + System.currentTimeMillis() + ".txt"));
		Process p = pb.start();
		int code = p.waitFor();
		System.out.println("Exit code: " + code);
	}
}