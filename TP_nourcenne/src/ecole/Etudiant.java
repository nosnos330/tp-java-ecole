package ecole;

public class Etudiant extends Personne {
	    private String matricule;
	    private double[] notes;
	    private int nbNotes;

	public Etudiant(String nom, String prenom, String email,String matricule) {
		super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[20]; 
        this.nbNotes = 0;
		// TODO Auto-generated constructor stub
	}
	public String getMatricule() {
        return matricule;
    }

    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;
        } else {
            System.out.println("Tableau de notes plein !");
        }
    }

    public double calculerMoyenne() {
        if (nbNotes == 0) {
            return 0;
        }
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }

	@Override
	public String getRole() {
		// TODO Auto-generated method stub
		return "Etudiant";
	}
	@Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Matricule : " + matricule);
        System.out.printf("Moyenne   : %.2f%n", calculerMoyenne());
    }

}
