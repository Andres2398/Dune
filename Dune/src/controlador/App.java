package controlador;

public class App {

	public static void main(String[] args) { 
		int recursosTotales=0;
		for (int i = 0; i < 100; i++) {
			Control control = new Control();
			recursosTotales+=control.start();
		}
		
		System.out.println("Media: " + recursosTotales/100);

	}
	
}
