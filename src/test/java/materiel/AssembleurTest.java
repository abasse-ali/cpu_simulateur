package materiel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class AssembleurTest {
	private Memoire memoire;
	private Assembleur assembleur;

	@BeforeEach
	void setUp() {
		memoire = mock(Memoire.class);
		assembleur = new Assembleur(memoire);
	}

	@Test
	void testTraduireBreak() {
		assembleur.traduire("break");

		verify(memoire).ecrire(0, (byte) 0);
	}

	@Test
	void testTraduireLoadConst() {
		assembleur.traduire("load r3, 42");

		verify(memoire).ecrire(0, (byte) 1); // Opcode LoadConst
		verify(memoire).ecrire(1, (byte) 3); // Numéro du registre (3)
		verify(memoire).ecrire(2, (byte) 42); // Valeur (42)
	}

	@Test
	void testTraduireLoadAddr() {
		assembleur.traduire("load r7, @522");

		verify(memoire).ecrire(0, (byte) 2); // Opcode LoadAddr
		verify(memoire).ecrire(1, (byte) 7); // Numéro du registre (7)
		verify(memoire).ecrire(2, (byte) 2); // Poids fort de l'adresse (2)
		verify(memoire).ecrire(3, (byte) 10); // Poids faible de l'adresse (10)
	}
	
	@Test
	void testTraduirePlusieursInstructions() {
		assembleur.traduire("load r1, 100"); // Prend 3 octets (adresses 0, 1, 2)
		assembleur.traduire("break");		// Prend 1 octet (adresse 3)
		
		verify(memoire).ecrire(0, (byte) 1); // Opcode LoadConst
		verify(memoire).ecrire(1, (byte) 1); // R1
		verify(memoire).ecrire(2, (byte) 100); // Valeur 100
		
		// L'instruction suivante doit s'écrire à l'adresse 3
		verify(memoire).ecrire(3, (byte) 0); // Opcode Break
	}

	@Test
	void testTraduireAdd() {
		assembleur.traduire("add r1, r2, r3");

		verify(memoire).ecrire(0, (byte) 4); // Opcode Add
		verify(memoire).ecrire(1, (byte) 1); // Registre 1 
		verify(memoire).ecrire(2, (byte) 2); // Registre 2 
		verify(memoire).ecrire(3, (byte) 3); // Registre 3 (Résultat)
	}

	@Test
	void testTraduireSub() {
		assembleur.traduire("sub r4, r5, r6");

		verify(memoire).ecrire(0, (byte) 5); // Opcode Sub
		verify(memoire).ecrire(1, (byte) 4); // Registre 4
		verify(memoire).ecrire(2, (byte) 5); // Registre 5
		verify(memoire).ecrire(3, (byte) 6); // Registre 6
	}

	@Test
	void testTraduireMul() {
		assembleur.traduire("mul r0, r1, r2, r3");

		verify(memoire).ecrire(0, (byte) 6); // Opcode Mul
		verify(memoire).ecrire(1, (byte) 0); // Registre 0
		verify(memoire).ecrire(2, (byte) 1); // Registre 1
		verify(memoire).ecrire(3, (byte) 2); // Registre 2 (Résultat Poids Fort)
		verify(memoire).ecrire(4, (byte) 3); // Registre 3 (Résultat Poids Faible)
	}

	@Test
	void testTraduireDiv() {
		assembleur.traduire("div r8, r9, r10, r11");

		verify(memoire).ecrire(0, (byte) 7); // Opcode Div
		verify(memoire).ecrire(1, (byte) 8); // Registre 8 (Dividende)
		verify(memoire).ecrire(2, (byte) 9); // Registre 9 (Diviseur)
		verify(memoire).ecrire(3, (byte) 10); // Registre 10 (Quotient)
		verify(memoire).ecrire(4, (byte) 11); // Registre 11 (Reste)
	}

	@Test
	void testTraduireOr() {
		assembleur.traduire("or r12, r13, r14");

		verify(memoire).ecrire(0, (byte) 8); // Opcode Or
		verify(memoire).ecrire(1, (byte) 12); // Registre 12
		verify(memoire).ecrire(2, (byte) 13); // Registre 13
		verify(memoire).ecrire(3, (byte) 14); // Registre 14
	}

	@Test
	void testTraduireAnd() {
		assembleur.traduire("and r2, r4, r6");

		verify(memoire).ecrire(0, (byte) 9); // Opcode And
		verify(memoire).ecrire(1, (byte) 2); // Registre 2
		verify(memoire).ecrire(2, (byte) 4); // Registre 4
		verify(memoire).ecrire(3, (byte) 6); // Registre 6
	}

	@Test
	void testTraduireXor() {
		assembleur.traduire("xor r1, r3, r5");

		verify(memoire).ecrire(0, (byte) 10); // Opcode Xor
		verify(memoire).ecrire(1, (byte) 1); // Registre 1
		verify(memoire).ecrire(2, (byte) 3); // Registre 3
		verify(memoire).ecrire(3, (byte) 5); // Registre 5
	}
	
	@Test
	void testTraduireJump() {
		assembleur.traduire("jump @522"); // 522 = 0x020A

		verify(memoire).ecrire(0, (byte) 11); // Opcode Jump
		verify(memoire).ecrire(1, (byte) 2); // Poids fort (2)
		verify(memoire).ecrire(2, (byte) 10); // Poids faible (10)
	}

	@Test
	void testTraduireBeq() {
		assembleur.traduire("beq r1, r2, @522");

		verify(memoire).ecrire(0, (byte) 12); // Opcode Beq
		verify(memoire).ecrire(1, (byte) 1); // Registre 1
		verify(memoire).ecrire(2, (byte) 2); // Registre 2
		verify(memoire).ecrire(3, (byte) 2); // Poids fort (2)
		verify(memoire).ecrire(4, (byte) 10); // Poids faible (10)
	}

	@Test
	void testTraduireBne() {
		assembleur.traduire("bne r3, r4, @1025"); // 1025 = 0x0401 

		verify(memoire).ecrire(0, (byte) 13);  // Opcode Bne
		verify(memoire).ecrire(1, (byte) 3);   // Registre 3
		verify(memoire).ecrire(2, (byte) 4);   // Registre 4
		verify(memoire).ecrire(3, (byte) 4);   // Poids fort (4)
		verify(memoire).ecrire(4, (byte) 1);   // Poids faible (1)
	}
}