public class Capital extends Ville {

	// CONST
	public Capital(String nom, int nbHabitants, double superficie) {
		super(nom, nbHabitants, superficie);
	}

	public Capital(String nom, int nbHabitants) {
		super(nom, nbHabitants);
	}

	public Capital(String nom) {
		super(nom);
	}

	public Capital() {
		super();
	}

	public String toString() {
		String res = super.toString();
		res += "\nSuperficie: " + this.getSuperficie();
		return res;
	}
}