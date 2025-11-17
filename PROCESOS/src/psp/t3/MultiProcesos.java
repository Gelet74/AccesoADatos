package psp.t3;


public class MultiProcesos {
	public static void main(String[] args) {
		try {
			Process p1 = new ProcessBuilder("notepad.exe").start();
			Process p2 = new ProcessBuilder("calc.exe").start();
			Thread.sleep(2000);
			System.out.println("Cerrando ambos procesos...");
			p1.destroy();
			p2.destroy();
			System.out.println("Procesos finalizados.");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
