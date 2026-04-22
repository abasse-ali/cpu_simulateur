package essai;

class Essai {
	public static void main(String[] args) {
		String instructionUtilisateur = "string \"Hello chef\"";
		String[] codes = instructionUtilisateur.split("[, ]+");
		String codeInstruction = codes[0];
		
		if (codeInstruction.equals("string")) {
			String chaines = instructionUtilisateur.substring(7);
			System.out.println(chaines);
			String chaine = chaines.replace("\"", "");
			byte[] valeur = chaine.getBytes();
			for (int i = 0; i < valeur.length; i++) {
				System.out.println(valeur[i]);
			}
				
			
			
		}
	}
}