package materiel;

public class CPU {
	private Memoire memoire;
	private Registres registres;
	private int PC;
	
	public CPU(Memoire memoire, Registres registres) {
		this.memoire = memoire;
		this.registres = registres;
		this.PC = 0;
	}
	
	public byte rechercher() {
		byte opcode = memoire.lire(PC);
		PC = PC + 1;
		return opcode;
	}
	
	public String decoder() {
		byte opcode = rechercher();
		String instruction = null;
		switch (opcode) {
		case 0:
			instruction = "Break";
			break;
		case 1:
			instruction = "LoadConst";
			break;
		case 2:
			instruction = "LoadAddr";
			break;
		case 3:
			instruction = "Store";
			break;
		case 4:
			instruction = "Add";
			break;
		case 5:
			instruction = "Sub";
			break;
		case 6:
			instruction = "Mul";
			break;
		case 7:
			instruction = "Div";
			break;
		case 8:
			instruction = "Or";
			break;
		case 9:
			instruction = "And";
			break;
		case 10:
			instruction = "Xor";
			break;
		case 11:
			instruction = "Jump";
			break;
		case 12:
			instruction = "Beq";
			break;
		case 13:
			instruction = "Bne";
			break;
		case 14:
			instruction = "LoadIndex";
			break;
		case 15:
			instruction = "StoreIndex";
			break;
		default:
			System.out.println("Opcode inconnu : " + opcode);
			instruction = "Break";
			break;
		}
		return instruction;
	}
	
	public void executer() {
		while (true) {
			String instruction = decoder();
			
			if (instruction.equals("Break")) {
				System.out.println("Arrêt du CPU");
				break;
				
			} else if (instruction.equals("LoadConst")) { // load r0, 4
				int numeroRegistre = rechercher();
				byte valeur = rechercher();
				registres.ecrire(numeroRegistre, valeur);
				
			} else if (instruction.equals("LoadAddr")) { // load r0, @100
				int numeroRegistre = rechercher();
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				byte valeur = memoire.lire(adresseMemoire);
				registres.ecrire(numeroRegistre, valeur);
				
			} else if (instruction.equals("Store")) { // store r0, @100
				int numeroRegistre = rechercher();
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				byte valeur = registres.lire(numeroRegistre);
				memoire.ecrire(adresseMemoire, valeur);
				
			} else if (instruction.equals("Add")) { // add r0, r1, r2
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				byte resultat = (byte) (valeur0 + valeur1);
				registres.ecrire(numeroRegistre2, resultat);
				
			} else if (instruction.equals("Sub")) { // sub r0, r1, r2
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				byte resultat = (byte) (valeur0 - valeur1);
				registres.ecrire(numeroRegistre2, resultat);
				
			} else if (instruction.equals("Mul")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				int numeroRegistre3 = rechercher();
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				int resultat = valeur0 * valeur1;
				byte resultatPoidsFort = (byte) ((resultat >> 8) & 0xff);
				byte resultatPoidsFaible = (byte) (resultat & 0xff);
				registres.ecrire(numeroRegistre2, resultatPoidsFort);
				registres.ecrire(numeroRegistre3, resultatPoidsFaible);
				
			} else if (instruction.equals("Div")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				int numeroRegistre3 = rechercher();
				byte dividende = registres.lire(numeroRegistre0);
				byte diviseur = registres.lire(numeroRegistre1);
				if (diviseur == 0) throw new IllegalArgumentException("Division par 0");
				byte quotient = (byte) (dividende / diviseur);
				byte reste = (byte) (dividende % diviseur);
				registres.ecrire(numeroRegistre2, quotient);
				registres.ecrire(numeroRegistre3, reste);
			
			} else if (instruction.equals("Or")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				byte resultat = (byte) (valeur0 | valeur1);
				registres.ecrire(numeroRegistre2, resultat);
				
			} else if (instruction.equals("And")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				byte resultat = (byte) (valeur0 & valeur1);
				registres.ecrire(numeroRegistre2, resultat);
				
			} else if (instruction.equals("Xor")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				int numeroRegistre2 = rechercher();
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				byte resultat = (byte) (valeur0 ^ valeur1);
				registres.ecrire(numeroRegistre2, resultat);
				
			} else if (instruction.equals("Jump")) {
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				PC = adresseMemoire;
				
			} else if (instruction.equals("Beq")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				if (valeur0 == valeur1) {
					PC = adresseMemoire;
				}
				
			} else if (instruction.equals("Bne")) {
				int numeroRegistre0 = rechercher();
				int numeroRegistre1 = rechercher();
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				byte valeur0 = registres.lire(numeroRegistre0);
				byte valeur1 = registres.lire(numeroRegistre1);
				if (valeur0 != valeur1) {
					PC = adresseMemoire;
				}
			} else if (instruction.equals("LoadIndex")) {
				int numeroRegistre0 = rechercher();
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int numeroRegistre1 = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				byte valeurIndex = registres.lire(numeroRegistre1);
				int adresseCible = adresseMemoire + valeurIndex;
				byte valeur = memoire.lire(adresseCible);
				registres.ecrire(numeroRegistre0, valeur);
				
			} else if (instruction.equals("StoreIndex")) {
				int numeroRegistre0 = rechercher();
				byte poidsFort = rechercher();
				byte poidsFaible = rechercher();
				int numeroRegistre1 = rechercher();
				int adresseMemoire = ((poidsFort & 0xff) << 8) + (poidsFaible & 0xff);
				byte valeurIndex = registres.lire(numeroRegistre1);
				int adresseCible = adresseMemoire + valeurIndex;
				byte valeur = registres.lire(numeroRegistre0);
				memoire.ecrire(adresseCible, valeur);
				
			} else {
				System.out.println("Instruction Invalide");
			}
			
		}
	}
}
