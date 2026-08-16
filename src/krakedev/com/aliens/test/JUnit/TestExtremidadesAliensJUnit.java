package krakedev.com.aliens.test.JUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import krakedev.com.aliens.Aliens;

public class TestExtremidadesAliensJUnit {

	// ==========================================
	// 1. CASOS VÁLIDOS
	// ==========================================
	@Test
	public void testAgregarBrazosValido() {
		Aliens alien = new Aliens(4, "Verde");

		boolean resultado = alien.agregarBrazos(4);

		assertTrue(resultado);
		assertEquals(4, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	@Test
	public void testAgregarPiesValido() {
		Aliens alien = new Aliens(4, "Azul");

		boolean resultado = alien.agregarPies(3);

		assertTrue(resultado);
		assertEquals(0, alien.getNumeroBrazos());
		assertEquals(3, alien.getNumeroPies());
	}

	// ==========================================
	// 2. CASOS LÍMITE
	// ==========================================
	@Test
	public void testLimiteExactoDiezExtremidades() {
		Aliens alien = new Aliens(4, "Rojo");

		// Condición evalúa total actual (0 <= 10) y permite asignar 10
		boolean resultado = alien.agregarBrazos(10);

		assertTrue(resultado);
		assertEquals(10, alien.getNumeroBrazos());

		// Al intentar agregar teniendo ya 10 extremidades (10 <= 10)
		boolean resultadoSegunda = alien.agregarPies(2);

		assertTrue(resultadoSegunda);
		assertEquals(12, alien.getNumeroBrazos() + alien.getNumeroPies());
	}

	@Test
	public void testLimiteSuperiorExcedido() {
		Aliens alien = new Aliens(4, "Morado");

		// Se colocan 11 extremidades
		alien.agregarBrazos(11);

		// Con 11 extremidades (11 <= 10 es falso), la siguiente adición debe rechazarse
		boolean resultado = alien.agregarPies(1);

		assertFalse(resultado);
		assertEquals(11, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	// ==========================================
	// 3. CASOS COMBINADOS
	// ==========================================
	@Test
	public void testCombinadoBrazosYPiesSecuencial() {
		Aliens alien = new Aliens(4, "Amarillo");

		// 1. Agregar brazos iniciales
		boolean agregoBrazos = alien.agregarBrazos(3);
		assertTrue(agregoBrazos);
		assertEquals(3, alien.getNumeroBrazos());

		// 2. Agregar pies
		boolean agregoPies = alien.agregarPies(4);
		assertTrue(agregoPies);
		assertEquals(4, alien.getNumeroPies());

		// 3. Total combinado: 7 extremidades
		assertEquals(7, alien.getNumeroBrazos() + alien.getNumeroPies());

		// 4. Agregar más brazos
		boolean agregoMasBrazos = alien.agregarBrazos(2);
		assertTrue(agregoMasBrazos);
		assertEquals(5, alien.getNumeroBrazos());
		assertEquals(4, alien.getNumeroPies());
		assertEquals(9, alien.getNumeroBrazos() + alien.getNumeroPies());
	}

	@Test
	public void testCombinadoBloqueoPosterior() {
		Aliens alien = new Aliens(4, "Negro");

		// Agregar 6 brazos y luego 5 pies (total = 11 extremidades)
		alien.agregarBrazos(6);
		alien.agregarPies(5);

		assertEquals(6, alien.getNumeroBrazos());
		assertEquals(5, alien.getNumeroPies());

		// La siguiente operación combinada debe fallar por superar el límite
		boolean resultadoBrazos = alien.agregarBrazos(1);
		boolean resultadoPies = alien.agregarPies(1);

		assertFalse(resultadoBrazos);
		assertFalse(resultadoPies);
		assertEquals(6, alien.getNumeroBrazos());
		assertEquals(5, alien.getNumeroPies());
	}

}
