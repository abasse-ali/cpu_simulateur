package materiel;

public class Registres {
	private byte[] registre;
	
	public Registres() {
		this.registre = new byte[16];
	}

	public byte lire(int numeroRegistre) {
		if (numeroRegistre < 0 || numeroRegistre >= 16) throw new IllegalArgumentException("Erreur CPU : Numéro de registre invalide -> R" + numeroRegistre);
		return registre[numeroRegistre];
	}
	
	public void ecrire(int numeroRegistre, byte valeur) {
		if (numeroRegistre < 0 || numeroRegistre >= 16) throw new IllegalArgumentException("Erreur CPU : Numéro de registre invalide -> R" + numeroRegistre);
		registre[numeroRegistre] = valeur;
	}
}
