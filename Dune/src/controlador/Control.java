package controlador;

import java.util.Random;

import modelo.Logica;
import vista.Interfaz;

public class Control {
	Logica logica;
	Interfaz interfaz;
	int tiempo;
	Random r;

	public Control() {

		this.logica = new Logica();
		this.interfaz = new Interfaz();
		tiempo = 0;
		r = new Random();
	}

	public int start() {
		boolean vivo = true;
		logica.preparacionMapa();
		logica.respawn();

		while (tiempo < 40 && vivo) {
			tiempo++;
			System.out.println("Segundo " + tiempo + " en el planeta...");
			logica.recolectar();
			logica.caminar();
			if (tiempo % 2 == 0) {
				logica.elegirDireccion();
			}

			// Cada 10 segundos: chance de morir por gusano
			if (tiempo % 10 == 0) {
				if (r.nextInt(100) < 5) { // 5% probabilidad
					System.out.println("¡Un gusano te atrapó! Has muerto en el segundo " + tiempo);
					vivo = false;
					break;
				}
			}

			// Cada 15 segundos: chance de morir por tormenta
			if (tiempo % 15 == 0) {
				if (r.nextInt(100) < 5) { // 5% probabilidad
					System.out.println("💀 ¡Una tormenta de arena te destrozó! Has muerto en el segundo " + tiempo);
					vivo = false;
					break;
				}
			}
			System.out.println("Estas en las coordenadas" + logica.getCoordenadasActuales()[0] + "  "
					+ logica.getCoordenadasActuales()[1]);
			System.out.println("Tienes " + logica.getRecursos() + " recursos");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		if (vivo) 
			System.out.println(" ¡Has sobrevivido los 40 segundos y escapaste del planeta!");
		
		return logica.getRecursos();
	}
}
