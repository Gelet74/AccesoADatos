package psp.t2;

import java.util.*;

class Proceso {
String nombre;
int duracion;
Proceso(String n, int d){ nombre = n; duracion = d; }
}

public class SimuladorFifoSjf {
	public static void main(String[] args) throws InterruptedException {
		List<Proceso> lista = Arrays.asList(
		new Proceso("P1", 5),
		new Proceso("P2", 2),
		new Proceso("P3", 3)
		);
		System.out.println("== FIFO ==");
		simularFIFO(new ArrayList<>(lista));
		System.out.println("\n== SJF ==");
		simularSJF(new ArrayList<>(lista));
	}
	static void simularFIFO(List<Proceso> procesos) throws InterruptedException {
	for (Proceso p : procesos) {
	System.out.println("Ejecutando " + p.nombre + " (" + p.duracion + ")");
	Thread.sleep(p.duracion * 200); // 200ms por tick
	}
	System.out.println("FIFO terminado");
	}
	static void simularSJF(List<Proceso> procesos) throws InterruptedException {
	procesos.sort(Comparator.comparingInt(pr -> pr.duracion));
	for (Proceso p : procesos) {
	System.out.println("Ejecutando " + p.nombre + " (" + p.duracion + ")");
	Thread.sleep(p.duracion * 200);
	}
	System.out.println("SJF terminado");
	}
}
