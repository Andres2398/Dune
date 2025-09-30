package modelo;

import java.util.Random;

public class Logica {
	private Tupla mapa[][];
	private Random r = new Random();
	int[] coordenadasActuales;
	int direccionActual;
	int recursos;

	int coordenadasAnteriores[];

	public Logica() {

		this.mapa = new Tupla[10][10];
		coordenadasActuales = new int[2];

		coordenadasAnteriores = new int[2];
	}

	public Tupla[][] getMapa() {
		return mapa;
	}

	public void setMapa(Tupla[][] mapa) {
		this.mapa = mapa;
	}

	public void respawn() {
		int x, y;
		x = r.nextInt(10);
		y = r.nextInt(10);
		coordenadasActuales[0] = x;
		coordenadasActuales[1] = y;

	}

	public int elegirDireccion() {
		int maxCasillasDisponibles = 0;
		if (comprobarNorte() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarNorte();
			direccionActual = 1;
		}
		if (comprobarSur() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarSur();
			direccionActual = 2;
		}
		if (comprobarEste() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarEste();
			direccionActual = 3;
		}
		if (comprobarOeste() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarOeste();
			direccionActual = 4;
		}

		if (comprobarNoroeste() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarNoroeste();
			direccionActual = 5;
		}
		if (comprobarNoreste() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarNoreste();
			direccionActual = 6;
		}
		if (comprobarSureste() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarSureste();
			direccionActual = 7;
		}
		if (comprobarSuroeste() > maxCasillasDisponibles) {
			maxCasillasDisponibles = comprobarSuroeste();
			direccionActual = 8;
		}

		return maxCasillasDisponibles;

	}

	public void recolectar() {
		if (!(mapa[coordenadasActuales[0]][coordenadasActuales[1]].isDescubierto())
				&& mapa[coordenadasActuales[0]][coordenadasActuales[1]].getRecursos() > 0) {
			int posibilidad = r.nextInt(10);
			if (posibilidad < 4)
				recursos += mapa[coordenadasActuales[0]][coordenadasActuales[1]].getRecursos();
			mapa[coordenadasActuales[0]][coordenadasActuales[1]].setDescubierto(true);
		}
	}

	public void caminar() {

		switch (direccionActual) {
		case 1: {
			caminarNorte();
			break;
		}
		case 2: {
			caminarSur();
			break;

		}
		case 3: {
			caminarEste();
			break;

		}
		case 4: {
			caminarOeste();

			break;
		}
		case 5: {
			caminarNoroeste();
			break;
		}
		case 6: {
			caminarNoreste();
			break;
		}
		case 7: {
			caminarSureste();
			break;
		}
		case 8: {
			caminarSuroeste();
			break;
		}
		}
	}

	private void caminarSuroeste() {
		if (coordenadasActuales[1] + 1 <= mapa.length - 1 && coordenadasActuales[0] - 1 >= 0) {
			coordenadasActuales[1]++;
			coordenadasActuales[0]--;
		} else
			elegirDireccion();

	}

	private void caminarSureste() {
		if (coordenadasActuales[1] + 1 <= mapa.length - 1 && coordenadasActuales[0] + 1 <= mapa[0].length - 1) {
			coordenadasActuales[1]++;
			coordenadasActuales[0]++;
		} else
			elegirDireccion();
	}

	private void caminarNoreste() {
		if (coordenadasActuales[1] - 1 >= 0 && coordenadasActuales[0] + 1 <= mapa[0].length - 1) {
			coordenadasActuales[1]--;
			coordenadasActuales[0]++;
		} else
			elegirDireccion();
	}

	private void caminarNoroeste() {
		if (coordenadasActuales[1] - 1 >= 0 && coordenadasActuales[0] - 1 >= 0) {
			coordenadasActuales[1]--;
			coordenadasActuales[0]--;
		} else
			elegirDireccion();
	}

	private void caminarOeste() {
		if (coordenadasActuales[0] - 1 > 0)
			coordenadasActuales[0]--;
		else
			elegirDireccion();
	}

	private void caminarEste() {
		if (coordenadasActuales[0] + 1 <= mapa[0].length - 1)
			coordenadasActuales[0]++;
		else
			elegirDireccion();
	}

	private void caminarSur() {
		if (coordenadasActuales[1] + 1 <= mapa.length - 1)
			coordenadasActuales[1]++;
		else
			elegirDireccion();

	}

	private void caminarNorte() {
		if (coordenadasActuales[1] - 1 >= 0)
			coordenadasActuales[1]--;
		else
			elegirDireccion();

	}

	private int comprobarSuroeste() {
		int x = coordenadasActuales[0];
		int y = coordenadasActuales[1];
		int contador = 0;
		int contadorMaximo = 2;
		while (y < mapa.length - 1 && x > 0) {
			if (!(mapa[x][y].isDescubierto()) && contadorMaximo > 0)
				contador++;
			x--;
			y++;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarSureste() {

		int x = coordenadasActuales[0];
		int y = coordenadasActuales[1];
		int contador = 0;
		int contadorMaximo = 2;
		while (y < mapa.length - 1 && x < mapa[0].length - 1 && contadorMaximo > 0) {
			if (!(mapa[x][y].isDescubierto()))
				contador++;
			x++;
			y++;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarNoreste() {
		int x = coordenadasActuales[0];
		int y = coordenadasActuales[1];
		int contador = 0;
		int contadorMaximo = 2;
		while (y > 0 && x < mapa[0].length - 1 && contadorMaximo > 0) {
			if (!(mapa[x][y].isDescubierto()))
				contador++;
			x++;
			y--;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarNoroeste() {

		int x = coordenadasActuales[0];
		int y = coordenadasActuales[1];
		int contador = 0;
		int contadorMaximo = 2;
		while (y > 0 && x > 0 && contadorMaximo > 0) {
			if (!(mapa[x][y].isDescubierto()))
				contador++;
			x--;
			y--;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarOeste() {
		int x = coordenadasActuales[0];
		int contador = 0;
		int contadorMaximo = 2;
		while (x > 0 && contadorMaximo > 0) {
			if (!(mapa[x][coordenadasActuales[1]].isDescubierto()))
				contador++;
			x--;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarEste() {

		int x = coordenadasActuales[0];
		int contador = 0;
		int contadorMaximo = 2;
		while (x < mapa[0].length - 1 && contadorMaximo > 0) {
			if (!(mapa[x][coordenadasActuales[1]].isDescubierto()))
				contador++;
			x++;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarSur() {
		int y = coordenadasActuales[1];
		int contador = 0;
		int contadorMaximo = 2;
		while (y < mapa.length - 1 && contadorMaximo > 0) {
			if (!(mapa[coordenadasActuales[0]][y].isDescubierto()))
				contador++;
			y++;
			contadorMaximo--;
		}
		return contador;
	}

	private int comprobarNorte() {
		int y = coordenadasActuales[1];
		int contador = 0;
		int contadorMaximo = 2;
		while (y > 0 && contadorMaximo > 0) {
			if (!(mapa[coordenadasActuales[0]][y].isDescubierto()))
				contador++;
			y--;
			contadorMaximo--;
		}
		return contador;
	}

	public void preparacionMapa() {
		for (int i = 0; i < mapa.length; i++) {
			for (int j = 0; j < mapa[0].length; j++) {
				if (r.nextBoolean())
					mapa[i][j] = new Tupla(20);
				else
					mapa[i][j] = new Tupla(0);
			}

		}
	}

	public int[] getCoordenadasActuales() {
		return coordenadasActuales;
	}

	public void setCoordenadasActuales(int[] coordenadasActuales) {
		this.coordenadasActuales = coordenadasActuales;
	}

	public int getRecursos() {
		return recursos;
	}

	public void setRecursos(int recursos) {
		this.recursos = recursos;
	}
}
