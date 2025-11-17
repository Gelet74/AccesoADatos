package psp.t3;

import java.io.*;

public class PingTriple {
	static void pingA(String host, String file) throws Exception {
		ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "ping", host);
		pb.redirectOutput(new File(file));
		Process p = pb.start();
		p.waitFor();
		System.out.println(host + " -> " + file + " (exit=" + p.exitValue() + ")");
	}

	public static void main(String[] args) throws Exception {
		pingA("www.google.com", "ping_google.txt");
		pingA("www.bing.com", "ping_bing.txt");
		pingA("www.yahoo.com", "ping_yahoo.txt");
	}
}