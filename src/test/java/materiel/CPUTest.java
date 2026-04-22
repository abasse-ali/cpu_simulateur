package materiel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CPUTest {
	private Memoire memoire;
	private Registres registres;
	private CPU cpu;

	@BeforeEach
	void setUp() {
		memoire = mock(Memoire.class);
		registres = mock(Registres.class);
		cpu = new CPU(memoire, registres);
	}

	// Test de la méthode rechercher()
	@Test
	void testRechercher() {
		when(memoire.lire(0)).thenReturn((byte) 42);
		when(memoire.lire(1)).thenReturn((byte) 84);

		assertEquals((byte) 42, cpu.rechercher(), "La première recherche doit lire à l'adresse 0");
		assertEquals((byte) 84, cpu.rechercher(), "La deuxième recherche doit lire à l'adresse 1 (PC incrémenté)");
	}

	// Tests de la méthode decoder()
	@Test
	void testDecoderOpcodeValide() {
		when(memoire.lire(0)).thenReturn((byte) 1);
		assertEquals("LoadConst", cpu.decoder());
	}

	@Test
	void testDecoderOpcodeInconnu() {
		when(memoire.lire(0)).thenReturn((byte) 99);
		assertEquals("Break", cpu.decoder(), "Un opcode inconnu doit déclencher un Break par défaut");
	}

	// Tests de la méthode executer()
	@Test
	void testExecuterLoadConst() {
		// PC=0: LoadConst(1) | PC=1: R5 | PC=2: 10 | PC=3: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 1);
		when(memoire.lire(1)).thenReturn((byte) 5);
		when(memoire.lire(2)).thenReturn((byte) 10);
		when(memoire.lire(3)).thenReturn((byte) 0);

		cpu.executer();
		verify(registres).ecrire(5, (byte) 10);
	}

	@Test
	void testExecuterLoadAddr() {
		//		 					 	|   adresseMemoire = 291  |
		// PC=0: LoadAddr(2) | PC=1: R4 | PC=2: 0x01 | PC=3: 0x23 | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 2);  
		when(memoire.lire(1)).thenReturn((byte) 4);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 35);
		when(memoire.lire(4)).thenReturn((byte) 0);
		
		when(memoire.lire(291)).thenReturn((byte) 99);

		cpu.executer();
		verify(registres).ecrire(4, (byte) 99);
	}

	@Test
	void testExecuterStore() {
		// 							 |   adresseMemoire = 522  |
		// PC=0: Store(3) | PC=1: R7 | PC=2: 0x02 | PC=3: 0x0A | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 3);
		when(memoire.lire(1)).thenReturn((byte) 7);
		when(memoire.lire(2)).thenReturn((byte) 2);
		when(memoire.lire(3)).thenReturn((byte) 10);
		when(memoire.lire(4)).thenReturn((byte) 0);

		when(registres.lire(7)).thenReturn((byte) 44);

		cpu.executer();
		verify(memoire).ecrire(522, (byte) 44);
	}
	
	@Test
	void testExecuterAdd() {
		// PC=0: Add(4) | PC=1: R0 | PC=2: R1 | PC=3: R2 | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 4);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 0);

		when(registres.lire(0)).thenReturn((byte) 15);
		when(registres.lire(1)).thenReturn((byte) 20);

		cpu.executer();
		verify(registres).ecrire(2, (byte) 35); // 15 + 20 = 35
	}

	@Test
	void testExecuterSub() {
		// PC=0: Sub(5) | PC=1: R3 | PC=2: R4 | PC=3: R5 | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 5);
		when(memoire.lire(1)).thenReturn((byte) 3);
		when(memoire.lire(2)).thenReturn((byte) 4);
		when(memoire.lire(3)).thenReturn((byte) 5);
		when(memoire.lire(4)).thenReturn((byte) 0);

		when(registres.lire(3)).thenReturn((byte) 30);
		when(registres.lire(4)).thenReturn((byte) 12);

		cpu.executer();
		verify(registres).ecrire(5, (byte) 18); // 30 - 12 = 18
	}

	@Test
	void testExecuterMul() {
		// PC=0: Mul(6) | PC=1: R0 | PC=2: R1 | PC=3: R2(Fort) | PC=4: R3(Faible) | PC=5: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 6);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 3);
		when(memoire.lire(5)).thenReturn((byte) 0);

		when(registres.lire(0)).thenReturn((byte) 50);
		when(registres.lire(1)).thenReturn((byte) 10);

		cpu.executer();
		// 50 * 10 = 500 = 0x01F4 -> Fort = 1, Faible = 244
		verify(registres).ecrire(2, (byte) 1);
		verify(registres).ecrire(3, (byte) 244); 
	}

	@Test
	void testExecuterDiv() {
		// PC=0: Div(7) | PC=1: R0 | PC=2: R1 | PC=3: R2(Quotient) | PC=4: R3(Reste) | PC=5: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 7);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 3);
		when(memoire.lire(5)).thenReturn((byte) 0);

		when(registres.lire(0)).thenReturn((byte) 25);
		when(registres.lire(1)).thenReturn((byte) 7);

		cpu.executer();
		verify(registres).ecrire(2, (byte) 3); // 25 / 7 = 3
		verify(registres).ecrire(3, (byte) 4); // 25 % 7 = 4
	}

	@Test
	void testExecuterDivParZero() {
		when(memoire.lire(0)).thenReturn((byte) 7);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);

		when(registres.lire(0)).thenReturn((byte) 25);
		when(registres.lire(1)).thenReturn((byte) 0); // Diviseur = 0

		assertThrows(IllegalArgumentException.class, () -> cpu.executer());
	}

	// Tests de la méthode executer() (Logique) 
	@Test
	void testExecuterOr() {
		// PC=0: Or(8) | PC=1: R0 | PC=2: R1 | PC=3: R2 | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 8);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 0);

		// 10 (0b1010) OR 12 (0b1100) = 14 (0b1110)
		when(registres.lire(0)).thenReturn((byte) 10);
		when(registres.lire(1)).thenReturn((byte) 12);

		cpu.executer();
		verify(registres).ecrire(2, (byte) 14);
	}

	@Test
	void testExecuterAnd() {
		// PC=0: And(9) | PC=1: R0 | PC=2: R1 | PC=3: R2 | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 9);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 0);

		// 10 (0b1010) AND 12 (0b1100) = 8 (0b1000)
		when(registres.lire(0)).thenReturn((byte) 10);
		when(registres.lire(1)).thenReturn((byte) 12);

		cpu.executer();
		verify(registres).ecrire(2, (byte) 8);
	}

	@Test
	void testExecuterXor() {
		// PC=0: Xor(10) | PC=1: R0 | PC=2: R1 | PC=3: R2 | PC=4: Break(0)
		when(memoire.lire(0)).thenReturn((byte) 10);
		when(memoire.lire(1)).thenReturn((byte) 0);
		when(memoire.lire(2)).thenReturn((byte) 1);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 0);

		// 10 (0b1010) XOR 12 (0b1100) = 6 (0b0110)
		when(registres.lire(0)).thenReturn((byte) 10);
		when(registres.lire(1)).thenReturn((byte) 12);

		cpu.executer();
		verify(registres).ecrire(2, (byte) 6);
	}
	
	@Test
	void testExecuterJump() {
		// PC=0: Jump(11) | PC=1: Fort(2) | PC=2: Faible(10) -> Cible = 522
		when(memoire.lire(0)).thenReturn((byte) 11);
		when(memoire.lire(1)).thenReturn((byte) 2);
		when(memoire.lire(2)).thenReturn((byte) 10);
		
		// A l'adresse 522, on met un Break(0) pour arrêter le CPU
		when(memoire.lire(522)).thenReturn((byte) 0);

		cpu.executer();
		verify(memoire).lire(522);
	}

	@Test
	void testExecuterBeqPris() {
		// PC=0: Beq(12) | PC=1: R1 | PC=2: R2 | PC=3: Fort(4) | PC=4: Faible(1) -> Cible = 1025
		when(memoire.lire(0)).thenReturn((byte) 12);
		when(memoire.lire(1)).thenReturn((byte) 1);
		when(memoire.lire(2)).thenReturn((byte) 2);
		when(memoire.lire(3)).thenReturn((byte) 4);
		when(memoire.lire(4)).thenReturn((byte) 1);
		
		// Condition VRAIE : R1 == R2
		when(registres.lire(1)).thenReturn((byte) 42);
		when(registres.lire(2)).thenReturn((byte) 42);
		
		when(memoire.lire(1025)).thenReturn((byte) 0);
		
		cpu.executer();
		verify(memoire).lire(1025);
	}

	@Test
	void testExecuterBeqNonPris() {
		// PC=0: Beq(12) | PC=1: R1 | PC=2: R2 | PC=3: Fort(4) | PC=4: Faible(1) -> Cible = 1025
		when(memoire.lire(0)).thenReturn((byte) 12);
		when(memoire.lire(1)).thenReturn((byte) 1);
		when(memoire.lire(2)).thenReturn((byte) 2);
		when(memoire.lire(3)).thenReturn((byte) 4);
		when(memoire.lire(4)).thenReturn((byte) 1);
		
		// Condition FAUSSE : R1 != R2
		when(registres.lire(1)).thenReturn((byte) 42);
		when(registres.lire(2)).thenReturn((byte) 99);
		
		when(memoire.lire(5)).thenReturn((byte) 0);

		cpu.executer();
		// On vérifie que le CPU a continué son exécution normale à l'adresse 5
		verify(memoire).lire(5);
		// On s'assure qu'il n'a PAS sauté à 1025
		verify(memoire, never()).lire(1025);
	}

	@Test
	void testExecuterBnePris() {
		// PC=0: Bne(13) | PC=1: R3 | PC=2: R4 | PC=3: Fort(2) | PC=4: Faible(10) -> Cible = 522
		when(memoire.lire(0)).thenReturn((byte) 13);
		when(memoire.lire(1)).thenReturn((byte) 3);
		when(memoire.lire(2)).thenReturn((byte) 4);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 10);
		
		// Condition VRAIE : R3 != R4
		when(registres.lire(3)).thenReturn((byte) 10);
		when(registres.lire(4)).thenReturn((byte) 20);
		
		when(memoire.lire(522)).thenReturn((byte) 0);

		cpu.executer();
		verify(memoire).lire(522);
	}

	@Test
	void testExecuterBneNonPris() {
		// PC=0: Bne(13) | PC=1: R3 | PC=2: R4 | PC=3: Fort(2) | PC=4: Faible(10) -> Cible = 522
		when(memoire.lire(0)).thenReturn((byte) 13);
		when(memoire.lire(1)).thenReturn((byte) 3);
		when(memoire.lire(2)).thenReturn((byte) 4);
		when(memoire.lire(3)).thenReturn((byte) 2);
		when(memoire.lire(4)).thenReturn((byte) 10);
		
		// Condition FAUSSE : R3 == R4
		when(registres.lire(3)).thenReturn((byte) 10);
		when(registres.lire(4)).thenReturn((byte) 10);
		
		when(memoire.lire(5)).thenReturn((byte) 0);

		cpu.executer();
		verify(memoire).lire(5);
		verify(memoire, never()).lire(522);
	}
}