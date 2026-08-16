package krakedev.com.aliens.test.JUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import krakedev.com.aliens.Aliens;

public class TestAliensPrecioTotal {

	@Test
	public void testAgregarOjosTamanioPequenio() {
		// Alien tamaño 8 (Rango 5 - 10 -> Máximo 3 ojos)
		Aliens alien = new Aliens(8, "Verde");

		assertTrue(alien.agregarOjos(2));
		assertEquals(2, alien.getNumeroOjos());

		assertTrue(alien.agregarOjos(1));
		assertEquals(3, alien.getNumeroOjos());

		// Supera el límite de 3
		assertFalse(alien.agregarOjos(1));
		assertEquals(3, alien.getNumeroOjos());
	}

	@Test
	public void testAgregarOjosTamanioMediano() {
		// Alien tamaño 15 (Rango >10 - 20 -> Máximo 5 ojos)
		Aliens alien = new Aliens(15, "Azul");

		assertTrue(alien.agregarOjos(5));
		assertEquals(5, alien.getNumeroOjos());

		// Supera el límite de 5
		assertFalse(alien.agregarOjos(1));
		assertEquals(5, alien.getNumeroOjos());
	}

	@Test
	public void testAgregarOjosTamanioGrande() {
		// Alien tamaño 25 (Rango >20 - 30 -> Máximo 7 ojos)
		Aliens alien = new Aliens(25, "Rojo");

		assertTrue(alien.agregarOjos(7));
		assertEquals(7, alien.getNumeroOjos());

		// Supera el límite de 7
		assertFalse(alien.agregarOjos(1));
		assertEquals(7, alien.getNumeroOjos());
	}

	// ==========================================
	// PRUEBAS DE PRECIO TOTAL (PARTE 9)
	// ==========================================
	@Test
	public void testPrecioTotalRecalculoAutomatico() {
		// Alien tamaño 10:
		// precioCuerpo = 10 * 0.20 = 2.00
		// precioExtremidad = 10 * 0.10 = 1.00
		// precioOjo = 10 * 0.05 = 0.50
		Aliens alien = new Aliens(10, "Morado");

		// Precio inicial solo cuerpo
		assertEquals(2.00, alien.getPrecioTotal(), 0.0001);

		// Agregar 2 brazos (+ 2 * 1.00 = +2.00) -> Total = 4.00
		alien.agregarBrazos(2);
		assertEquals(4.00, alien.getPrecioTotal(), 0.0001);

		// Agregar 2 pies (+ 2 * 1.00 = +2.00) -> Total = 6.00
		alien.agregarPies(2);
		assertEquals(6.00, alien.getPrecioTotal(), 0.0001);

		// Agregar 2 ojos (+ 2 * 0.50 = +1.00) -> Total = 7.00
		alien.agregarOjos(2);
		assertEquals(7.00, alien.getPrecioTotal(), 0.0001);
	}

}
