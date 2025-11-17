package psp.t3;

import java.util.*;

public class MenuApps {
	static void ejecutar(String cmd) throws Exception {
		Runtime.getRuntime().exec(cmd);
	}

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		System.out.println("1) Abrir Notepad 2) Abrir Calc 3) Cerrar Notepad 4) Cerrar Calc");
		int op = sc.nextInt();
		switch (op) {
		case 1 -> ejecutar("notepad.exe");
		case 2 -> ejecutar("calc.exe");
		case 3 -> ejecutar("cmd /c taskkill /IM notepad.exe /F");
		case 4 -> ejecutar("cmd /c taskkill /IM calc.exe /F");
		default -> System.out.println("Opción no válida");
		}
		System.out.println("Hecho.");
	}
}
