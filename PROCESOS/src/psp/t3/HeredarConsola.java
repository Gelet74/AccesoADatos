package psp.t3;

public class HeredarConsola {
	public static void main(String[] args) throws Exception {
		ProcessBuilder pb = new ProcessBuilder("cmd", "/c", "echo Hola && dir");
		pb.inheritIO();
		Process p = pb.start();
		p.waitFor();
		System.out.println("Exit=" + p.exitValue());
	}
}