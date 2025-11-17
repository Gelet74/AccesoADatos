package procesosestados;

import java.util.LinkedList;
import java.util.Queue;

class Proceso {
	String nombre;
	int duracion; // en segundos

	public Proceso(String nombre, int duracion) {
		this.nombre = nombre;
		this.duracion = duracion;
	}
}

public class SimuladorPlanificacion {
	public static void main(String[] args) throws InterruptedException {
		Queue<Proceso> cola = new LinkedList<>();
		cola.add(new Proceso("P1", 2));
		cola.add(new Proceso("P2", 3));
		cola.add(new Proceso("P3", 1));
		System.out.println("Simulación Round Robin (quantum=1s)\n");
		while (!cola.isEmpty()) {
			Proceso p = cola.poll();
			System.out.println("Ejecutando " + p.nombre + " (" + p.duracion + "s restantes)");
			Thread.sleep(1000);
			p.duracion--;
			if (p.duracion > 0)
				cola.add(p);
		}
		System.out.println("Todos los procesos finalizados.");
	}
}
