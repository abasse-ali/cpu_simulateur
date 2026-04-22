package materiel;

public class Assembleur {
	private Memoire memoireCible;
	private int adresseCourante;
	
	public Assembleur(Memoire memoireCible) {
		this.memoireCible = memoireCible;
		this.adresseCourante =  0;
	}
	
	public void traduire(String instructionUtilisateur) {
		String[] codes = instructionUtilisateur.split("[, ]+");
		String codeInstruction = codes[0].toLowerCase();
		
		if (codeInstruction.equals("break")) {
			byte opcode = 0;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("load")) {
			if (codes[2].contains("@")) {
				if (codes.length == 4) {
					byte opcode = 14;
					memoireCible.ecrire(adresseCourante, opcode);
					adresseCourante = adresseCourante + 1;
					
					byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
					memoireCible.ecrire(adresseCourante, numeroRegistre0);
					adresseCourante = adresseCourante + 1;
					
					int adresseMemoire = Integer.parseInt(codes[2].replace("@", ""));
					byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
					memoireCible.ecrire(adresseCourante, poidsFort);
					adresseCourante = adresseCourante + 1;
					
					byte poidsFaible = (byte) (adresseMemoire & 0xFF);
					memoireCible.ecrire(adresseCourante, poidsFaible);
					adresseCourante = adresseCourante + 1;
					
					byte numeroRegistre1 = Byte.parseByte(codes[3].replace("r", ""));
					memoireCible.ecrire(adresseCourante, numeroRegistre1);
					adresseCourante = adresseCourante + 1;
					
				} else {
					byte opcode = 2;
					memoireCible.ecrire(adresseCourante, opcode);
					adresseCourante = adresseCourante + 1;
					
					byte numeroRegistre = Byte.parseByte(codes[1].replace("r", ""));
					memoireCible.ecrire(adresseCourante, numeroRegistre);
					adresseCourante = adresseCourante + 1;
					
					int adresseMemoire = Integer.parseInt(codes[2].replace("@", ""));
					byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
					memoireCible.ecrire(adresseCourante, poidsFort);
					adresseCourante = adresseCourante + 1;
					
					byte poidsFaible = (byte) (adresseMemoire & 0xFF);
					memoireCible.ecrire(adresseCourante, poidsFaible);
					adresseCourante = adresseCourante + 1;
				}
				
			} else {
				byte opcode = 1;
				memoireCible.ecrire(adresseCourante, opcode);
				adresseCourante = adresseCourante + 1;
				
				byte numeroRegistre = Byte.parseByte(codes[1].replace("r", ""));
				memoireCible.ecrire(adresseCourante, numeroRegistre);
				adresseCourante = adresseCourante + 1;
				
				byte valeur = Byte.parseByte(codes[2]);
				memoireCible.ecrire(adresseCourante, valeur);
				adresseCourante = adresseCourante + 1;
			}
			
		} else if (codeInstruction.equals("store")) {
			if (codes.length == 4) {
				byte opcode = 15;
				memoireCible.ecrire(adresseCourante, opcode);
				adresseCourante = adresseCourante + 1;
				
				byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
				memoireCible.ecrire(adresseCourante, numeroRegistre0);
				adresseCourante = adresseCourante + 1;
				
				int adresseMemoire = Integer.parseInt(codes[2].replace("@", ""));
				byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
				memoireCible.ecrire(adresseCourante, poidsFort);
				adresseCourante = adresseCourante + 1;
				
				byte poidsFaible = (byte) (adresseMemoire & 0xFF);
				memoireCible.ecrire(adresseCourante, poidsFaible);
				adresseCourante = adresseCourante + 1;

				byte numeroRegistre1 = Byte.parseByte(codes[3].replace("r", ""));
				memoireCible.ecrire(adresseCourante, numeroRegistre1);
				adresseCourante = adresseCourante + 1;
				
			} else {
				byte opcode = 3;
				memoireCible.ecrire(adresseCourante, opcode);
				adresseCourante = adresseCourante + 1;
				
				byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
				memoireCible.ecrire(adresseCourante, numeroRegistre0);
				adresseCourante = adresseCourante + 1;
				
				int adresseMemoire = Integer.parseInt(codes[2].replace("@", ""));
				byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
				memoireCible.ecrire(adresseCourante, poidsFort);
				adresseCourante = adresseCourante + 1;
				
				byte poidsFaible = (byte) (adresseMemoire & 0xFF);
				memoireCible.ecrire(adresseCourante, poidsFaible);
				adresseCourante = adresseCourante + 1;
			}
				
		} else if (codeInstruction.equals("add")) {
			byte opcode = 4;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", "")); // resultat
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("sub")) {
			byte opcode = 5;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", "")); // resultat
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("mul")) {
			byte opcode = 6;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", "")); // resultat poidsFort
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre3 = Byte.parseByte(codes[4].replace("r", "")); // resultat poidsFaible
			memoireCible.ecrire(adresseCourante, numeroRegistre3);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("div")) {
			byte opcode = 7;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", "")); // dividende
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", "")); // diviseur
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", "")); // quotient
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre3 = Byte.parseByte(codes[4].replace("r", "")); // reste
			memoireCible.ecrire(adresseCourante, numeroRegistre3);
			adresseCourante = adresseCourante + 1;
		
		} else if (codeInstruction.equals("or")) {
			byte opcode = 8;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("and")) {
			byte opcode = 9;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("xor")) {
			byte opcode = 10;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre2 = Byte.parseByte(codes[3].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre2);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("jump")) {
			byte opcode = 11;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			int adresseMemoire = Integer.parseInt(codes[1].replace("@", ""));
			byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
			memoireCible.ecrire(adresseCourante, poidsFort);
			adresseCourante = adresseCourante + 1;
			
			byte poidsFaible = (byte) (adresseMemoire & 0xFF);
			memoireCible.ecrire(adresseCourante, poidsFaible);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("beq")) {
			byte opcode = 12;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			int adresseMemoire = Integer.parseInt(codes[3].replace("@", ""));
			byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
			memoireCible.ecrire(adresseCourante, poidsFort);
			adresseCourante = adresseCourante + 1;
			
			byte poidsFaible = (byte) (adresseMemoire & 0xFF);
			memoireCible.ecrire(adresseCourante, poidsFaible);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("bne")) {
			byte opcode = 13;
			memoireCible.ecrire(adresseCourante, opcode);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre0 = Byte.parseByte(codes[1].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre0);
			adresseCourante = adresseCourante + 1;
			
			byte numeroRegistre1 = Byte.parseByte(codes[2].replace("r", ""));
			memoireCible.ecrire(adresseCourante, numeroRegistre1);
			adresseCourante = adresseCourante + 1;
			
			int adresseMemoire = Integer.parseInt(codes[3].replace("@", ""));
			byte poidsFort = (byte) ((adresseMemoire >> 8) & 0xFF);
			memoireCible.ecrire(adresseCourante, poidsFort);
			adresseCourante = adresseCourante + 1;
			
			byte poidsFaible = (byte) (adresseMemoire & 0xFF);
			memoireCible.ecrire(adresseCourante, poidsFaible);
			adresseCourante = adresseCourante + 1;
			
		} else if (codeInstruction.equals("data")) {
			for (int i = 1; i < codes.length; i++) {
				byte valeur = Byte.parseByte(codes[i]);
				memoireCible.ecrire(adresseCourante, valeur);
				adresseCourante = adresseCourante + 1;
			}
			
		} else if (codeInstruction.equals("string")) {
			String chaines = instructionUtilisateur.substring(7);
			String chaine = chaines.replace("\"", "");
			byte[] valeur = chaine.getBytes();
			for (int i = 0; i < valeur.length; i++) {
				memoireCible.ecrire(adresseCourante, valeur[i]);
				adresseCourante = adresseCourante + 1;
			}
			
		}
		
	}
}
