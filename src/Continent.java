import java.util.ArrayList;
public class Continent {

	private String nom;
	private ArrayList<Pays> cesPays;
	
	//CONTR
	
	public Continent(String unNom) {
	this.nom = unNom;
	this.cesPays = new ArrayList<>();
	}
	
	public Continent() {
	this.cesPays = new ArrayList<>();
	}
	
	//ACCESS
	
	public String getNom() {
	return this.nom;
	}
	
	public void setNom(String unNom) {
	this.nom = unNom;
	}
	
	//METH
	
	public void ajouteUnPays(Pays unPays) {
	this.cesPays.add(unPays);
	}
	
	public Pays rechercherPays(String unNom) {
	Pays res = null;
	for (Pays unPays : this.cesPays) {
		if (unPays.getNom().equals(unNom)) {
			res = unPays;
		}
	}
	return res;
	}
	
	public void supprimerUnPays(Pays unPays) {
		this.cesPays.remove(unPays);
	}
	
	// STRING
	
	public String toString() {
	String res = "";
	
	res = res + "Continent: " + this.nom;
	
	for (Pays unPays : this.cesPays) {
		res += "\nLe Pays : " + unPays.toString();
	}
	
		return res;
	}
}