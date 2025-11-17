package psp.t2;

import java.util.*;

class PCB {
String nombre;
int restante;
PCB(String n, int r){ nombre = n; restante = r; }
}

public class SimuladorRoundRobin {
	public static void main(String[] args) throws InterruptedException {
		Queue<PCB> cola = new LinkedList<>();
		cola.add(new PCB("P1", 5));
		cola.add(new PCB("P2", 3));
		cola.add(new PCB("P3", 4));
		int quantum = 1; // cambia a 2, 3...
		System.out.println("Round Robin (quantum = " + quantum + ")\n");
		while (!cola.isEmpty()) {
		PCB p = cola.poll();
		int ejec = Math.min(quantum, p.restante);
		System.out.println("Ejecutando " + p.nombre + " por " + ejec + " tick(s), restante=" + (p.restante - ejec));
		Thread.sleep(ejec * 200);
		p.restante -= ejec;
		if (p.restante > 0) cola.add(p);
		}
		System.out.println("Todos finalizados.");
		}
}
