public class Ville {

	private String nom;
	private int nbHabitants;
	private double superficie;
	
	//METHOD
	
	public Ville(String nom, int nbHabitants, double superficie) {
		super();
		this.nom = nom;
		this.nbHabitants = nbHabitants;
		this.superficie = superficie;
	}
	public Ville(String nom, int nbHabitants) {
		super();
		this.nom = nom;
		this.nbHabitants = nbHabitants;
	}
	public Ville(String nom) {
		super();
		this.nom = nom;
	}
	public Ville() {
		
	}
	
	//ACCES
	
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public int getNbHabitants() {
		return nbHabitants;
	}
	public void setNbHabitants(int nbHabitants) {
		this.nbHabitants = nbHabitants;
	}
	public double getSuperficie() {
		return superficie;
	}
	public void setSuperficie(double superficie) {
		this.superficie = superficie;
	}
	
	
	public String toString() {
	   String res = "";

	   res = res + "\nNom Ville: " + this.nom;
	   res = res + "\nNombre Habitant: " + this.nbHabitants;

	   return res;
	}
	
}