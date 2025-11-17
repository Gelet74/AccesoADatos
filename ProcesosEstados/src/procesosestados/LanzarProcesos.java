package procesosestados;

public class LanzarProcesos {

	public static void main(String[] args) {
		
		try {
			System.out.println("Lanzando Bloc de notas...");
			Process p1 = Runtime.getRuntime().exec("notepad.exe");
			Thread.sleep(2000);
			System.out.println("Lanzando Calculadora...");
			Process p2 = Runtime.getRuntime().exec("calc.exe");
			Thread.sleep(2000);
			System.out.println("Finalizando Bloc de notas...");
			p1.destroyForcibly();
			System.out.println("Finalizando Calculadora...");
			p2.destroyForcibly();
			System.out.println("Procesos terminados.");
			} catch (Exception e) {
			e.printStackTrace();
			}
		
	}

}
