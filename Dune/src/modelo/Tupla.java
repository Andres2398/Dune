package modelo;

public class Tupla {
	int recursos;
	boolean descubierto;
	

	public Tupla(int recursos) {
		
		this.recursos = recursos;
		this.descubierto = false;
	}
	public int getRecursos() {
		return recursos;
	}
	public void setRecursos(int recursos) {
		this.recursos = recursos;
	}
	public boolean isDescubierto() {
		return descubierto;
	}
	public void setDescubierto(boolean descubierto) {
		this.descubierto = descubierto;
	}
	
}
