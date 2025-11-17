package psp.t3;

public class VerPID {
	
	public static void main(String[] args) throws Exception {
		Process p = new ProcessBuilder("notepad.exe").start();
		System.out.println("PID: "+p.pid());
		Thread.sleep(2000);
		p.destroy();
		}
}