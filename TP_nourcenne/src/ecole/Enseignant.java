package ecole;

public class Enseignant extends Personne {
	private String specialite;
    private int nbHeures;

	public Enseignant(String nom, String prenom, String email , String specialite, int nbHeures) {
		super(nom, prenom, email);
		 this.specialite = specialite;
	        this.nbHeures = nbHeures;
		// TODO Auto-generated constructor stub
	}
	 public String getSpecialite() {
	        return specialite;
	    }

	 public int getNbHeures() {
	        return nbHeures;
	    }

	@Override
	public String getRole() {
		// TODO Auto-generated method stub
		return "Enseignant";
	}
	@Override
	public void afficherInfos() {
	        super.afficherInfos();
	        System.out.println("Spécialité : " + specialite);
	        System.out.println("Heures     : " + nbHeures + " h");
	    }

}
