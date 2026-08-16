package krakedev.com.aliens.test;

import krakedev.com.aliens.Aliens;

public class TestCosntructores {

	public static void main(String[] args) {
		
		Aliens alien1= new Aliens(15, "Azul");
		Aliens alien2= new Aliens(36, "Verde");
		
		alien1.imprimir();
		alien2.imprimir();
	}

}
