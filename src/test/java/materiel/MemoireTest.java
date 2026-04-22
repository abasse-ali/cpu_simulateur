package materiel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MemoireTest {
	private Memoire memoire;

	@BeforeEach
	void setUp() {
		memoire = new Memoire();
	}

	@Test
	void testInitialisationMemoire() {
		assertEquals(0, memoire.lire(0), "La première adresse doit être initialisée à 0");
		assertEquals(0, memoire.lire(65535), "La dernière adresse doit être initialisée à 0");
	}
	
	@Test
	void testEcrireEtLire() {
		byte valeurAttendue = 42;
		int adresseMemoire = 1024;
		
		memoire.ecrire(adresseMemoire, valeurAttendue);
		assertEquals(valeurAttendue, memoire.lire(adresseMemoire), "La valeur lue doit correspondre à la valeur précédemment écrite");
	}

	@Test
	void testLireAdresseNegative() {
		assertThrows(IllegalArgumentException.class, () -> {
			memoire.lire(-1);
		}, "La lecture à une adresse négative doit lever une IllegalArgumentException");
	}

	@Test
	void testLireAdresseHorsLimites() {
		assertThrows(IllegalArgumentException.class, () -> {
			memoire.lire(70000);
		}, "La lecture à une adresse >= 65536 doit lever une IllegalArgumentException");
	}

	@Test
	void testEcrireAdresseNegative() {
		assertThrows(IllegalArgumentException.class, () -> {
			memoire.ecrire(-1, (byte) 10);
		}, "L'écriture à une adresse négative doit lever une IllegalArgumentException");
	}

	@Test
	void testEcrireAdresseHorsLimites() {
		assertThrows(IllegalArgumentException.class, () -> {
			memoire.ecrire(70000, (byte) 10);
		}, "L'écriture à une adresse >= 65536 doit lever une IllegalArgumentException");
	}
}