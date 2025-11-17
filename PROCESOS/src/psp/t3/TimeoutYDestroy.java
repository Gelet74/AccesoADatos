package psp.t3;

public class TimeoutYDestroy {
	public static void main(String[] args) throws Exception {
		Process p = new ProcessBuilder("cmd", "/c", "ping", "-t", "127.0.0.1").start(); // infinito
		long t0 = System.currentTimeMillis();
		long max = 3000; // 3 s
		while (p.isAlive() && System.currentTimeMillis() - t0 < max)
			Thread.sleep(100);
		if (p.isAlive()) {
			p.destroy();
			System.out.println("Proceso destruido por timeout.");
		}
		System.out.println("Finalizado. Exit? " + (p.isAlive() ? "N/A" : p.exitValue()));
	}
}