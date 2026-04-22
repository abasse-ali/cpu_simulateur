package materiel;

public class Memoire {
	private byte[] donnees;

	public Memoire() {
		this.donnees = new byte[65536];
	}
	
	public byte lire(int adresseMemoire) {
		if (adresseMemoire < 0 || adresseMemoire >= 65536) throw new IllegalArgumentException("Erreur de Memoire : Adresse mémoire invalide -> " + adresseMemoire);
		return donnees[adresseMemoire];
	}
	
	public void ecrire(int adresseMemoire, byte valeur) {
		if (adresseMemoire < 0 || adresseMemoire >= 65536) throw new IllegalArgumentException("Erreur de Memoire : Adresse mémoire invalide -> " + adresseMemoire);
		donnees[adresseMemoire] = valeur;
	}
}
