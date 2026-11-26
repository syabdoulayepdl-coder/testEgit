import java.util.ArrayList;

public class Pays {

	private String nom;
	private String langue;
	private String monnaie;
	private static int nbPays = 0;
	private Capital saCapital;
	private ArrayList<Ville> cesVilles;

	// CONTR

	public Pays(String unNom, String unLangue, String unMonnaie) {
		this.nom = unNom;
		this.langue = unLangue;
		this.monnaie = unMonnaie;
		++nbPays;
		this.cesVilles = new ArrayList<Ville>();
	}

	public Pays(String unNom, String unLangue) {
		this.nom = unNom;
		this.langue = unLangue;
		++nbPays;
		this.cesVilles = new ArrayList<Ville>();
	}

	public Pays(String unNom) {
		this.nom = unNom;
		++nbPays;
		this.cesVilles = new ArrayList<Ville>();
	}

	public Pays() {
		++nbPays;
		this.cesVilles = new ArrayList<Ville>();
	}

	// ACCESS

	public static int getNbPays() {
		return nbPays;
	}

	public String getNom() {
		return this.nom;
	}

	public String getNomMaj() {
		return this.nom.toUpperCase();
	}

	private String nomPrive() {
		int longeur = this.nom.length();
		char nomM = this.nom.toUpperCase().charAt(0);
		String nomR = this.nom.substring(1, longeur);
		String maj = nomM + nomR;
		return maj;
	}

	public String getLangue() {
		return this.langue;
	}

	public String getMonnaie() {
		return this.monnaie;
	}

	public void setNom(String unNom) {
		this.nom = unNom;
	}

	public void setLangue(String unLangue) {
		this.langue = unLangue;
	}

	public void setMonnaie(String unMonnaie) {
		this.monnaie = unMonnaie;
	}

	public Capital getSaCapital() {
		return this.saCapital;
	}

	public void setSaCapital(Capital saCapital) {
		this.saCapital = saCapital;
	}

	// METH

	public void ajouteUnVille(Ville unVille) {
		this.cesVilles.add(unVille);
	}

	public void ajouteUnVille(String unNom, int unNbHabitants, double unSuperficie) {
		Ville uneVille = new Ville(unNom, unNbHabitants, unSuperficie);
		this.cesVilles.add(uneVille);
	}

	public Ville rechercherVille(String unNom) {
		Ville res = null;
		for (Ville uneVille : this.cesVilles) {
			if (uneVille.getNom().equals(unNom)) {
				res = uneVille;
			}
		}
		return res;
	}

	public void supprimerUneVille(Ville unVille) {
		this.cesVilles.remove(unVille);
	}

	public void supprimerUneVille(String unNom) {
		Ville uneVille = this.rechercherVille(unNom);
		if (uneVille != null) {
			this.cesVilles.remove(uneVille);
		}
	}

	public ArrayList<Ville> getLesVilles() {
		return this.cesVilles;
	}

	// STRING

	public String toString() {
		String res = "";

		res = res + "Nom Maj: " + this.getNomMaj();
		res = res + "\nNom Prive: " + this.nomPrive();
		res = res + "\nLangue: " + this.langue;
		res = res + "\nMonnaie: " + this.monnaie;

		if (this.saCapital != null) {
			res = res + "\nCapitale: " + this.saCapital.toString();
		}

		for (Ville uneVille : this.cesVilles) {
			res += "\nLa Ville : " + uneVille.toString();
		}

		return res;
	}
}