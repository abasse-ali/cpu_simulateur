package materiel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RegistresTest {
	private Registres registres;

	@BeforeEach
	void setUp() {
		registres = new Registres();
	}

	@Test
	void testInitialisationRegistres() {
		for (int i = 0; i <= 15; i++) {
			assertEquals(0, registres.lire(i), "Le registre R" + i + " doit être initialisé à 0");
		}
	}

	@Test
	void testEcrireEtLire() {
		byte valeurAttendue = 127;
		int numeroRegistre = 7;
		
		registres.ecrire(numeroRegistre, valeurAttendue);
		assertEquals(valeurAttendue, registres.lire(numeroRegistre), "La valeur lue dans R7 doit correspondre à la valeur précédemment écrite");
	}

	@Test
	void testLireRegistreNegatif() {
		assertThrows(IllegalArgumentException.class, () -> {
			registres.lire(-1);
		}, "La lecture à un index négatif doit lever une IllegalArgumentException");
	}

	@Test
	void testLireRegistreHorsLimites() {
		assertThrows(IllegalArgumentException.class, () -> {
			registres.lire(16);
		}, "La lecture du registre R16 doit lever une IllegalArgumentException");
	}

	@Test
	void testEcrireRegistreNegatif() {
		assertThrows(IllegalArgumentException.class, () -> {
			registres.ecrire(-1, (byte) 42);
		}, "L'écriture à un index négatif doit lever une IllegalArgumentException");
	}

	@Test
	void testEcrireRegistreHorsLimites() {
		assertThrows(IllegalArgumentException.class, () -> {
			registres.ecrire(16, (byte) 42);
		}, "L'écriture dans le registre R16 doit lever une IllegalArgumentException");
	}
}