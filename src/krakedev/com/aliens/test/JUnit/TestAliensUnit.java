package krakedev.com.aliens.test.JUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import krakedev.com.aliens.Aliens;

public class TestAliensUnit {

	// ==========================================
	// 1 & 2. PRUEBAS MANUALES (Lógica y Negocio)
	// ==========================================
	@Nested
	class PruebasManuales {

		@Test
		public void testAsignacionAtributosYCalculoPrecios() {
			Aliens alien = new Aliens(3, "Rojo");

			// Validación de asignación correcta de atributos
			assertEquals(3, alien.getTamanio());
			assertEquals("Rojo", alien.getColor());

			// Validación del cálculo de precios
			assertEquals(0.60, alien.getPrecioCuerpo(), 0.0001);
			assertEquals(0.30, alien.getPrecioExtremidad(), 0.0001);
			assertEquals(0.15, alien.getPrecioOjo(), 0.0001);
		}

		@Test
		public void testRestriccionTamanioMayorACinco() {
			Aliens alien = new Aliens(10, "Azul");

			// Validación de la restricción del tamaño
			assertEquals(5, alien.getTamanio());
			assertEquals("Azul", alien.getColor());

			// Validación de precios recalculados con el tamaño restringido
			assertEquals(1.00, alien.getPrecioCuerpo(), 0.0001);
			assertEquals(0.50, alien.getPrecioExtremidad(), 0.0001);
			assertEquals(0.25, alien.getPrecioOjo(), 0.0001);
		}

		@Test
		public void testRestriccionTamanioLimiteSuperior() {
			Aliens alien = new Aliens(35, "Verde");

			// Según la condición if(tamanio>5) actual, asigna 5
			assertEquals(5, alien.getTamanio());
			assertEquals("Verde", alien.getColor());
			assertEquals(1.00, alien.getPrecioCuerpo(), 0.0001);
		}
	}

	// ==========================================
	// 3. PRUEBAS AUTOMÁTICAS (Estructura Básica)
	// ==========================================
	@Nested
	class PruebasGeneradasAutomaticas {

		@Test
		public void testConstructorNotNull() {
			Aliens alien = new Aliens(4, "Amarillo");
			assertNotNull(alien);
		}

		@Test
		public void testGettersGenerados() {
			Aliens alien = new Aliens(4, "Amarillo");
			assertNotNull(alien.getTamanio());
			assertNotNull(alien.getColor());
			assertNotNull(alien.getNumeroOjos());
			assertNotNull(alien.getNumeroBrazos());
			assertNotNull(alien.getNumeroPies());
			assertNotNull(alien.getPrecioCuerpo());
			assertNotNull(alien.getPrecioExtremidad());
			assertNotNull(alien.getPrecioOjo());
		}

		@Test
		public void testMetodoImprimirEjecucion() {
			Aliens alien = new Aliens(4, "Amarillo");
			alien.imprimir();
			assertNotNull(alien);
		}
	}

}
