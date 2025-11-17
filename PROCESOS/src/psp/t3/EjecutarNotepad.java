package psp.t3;

public class EjecutarNotepad {

	public static void main(String[] args) {
		try {
			Process p = Runtime.getRuntime().exec("notepad.exe");
			System.out.println("Bloc de notas abierto.");
			Thread.sleep(3000);
			p.destroy();
			System.out.println("Bloc de notas cerrado.");
			} catch (Exception e) {
			e.printStackTrace();
			}
	}
}