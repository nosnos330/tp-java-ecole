package ecole;
import java.util.ArrayList;

public class Cours {
	private String intitule;
    private Enseignant responsable;
    private ArrayList<Etudiant> etudiants = new ArrayList<>();

	public Cours(String intitule, Enseignant responsable) {
		this.intitule = intitule;
        this.responsable = responsable;
    }

    public void inscrire(Etudiant e) {
        etudiants.add(e);
    }
    public Enseignant getResponsable() {
        return responsable;
    }

    public void afficherMeilleurEtudiant() {
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant inscrit.");
            return;
        }
        Etudiant meilleur = etudiants.get(0);
        for (Etudiant e : etudiants) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }
        System.out.println("Cours : " + intitule + " (responsable : "
                + responsable.getPrenom() + " " + responsable.getNom() + ")");
        System.out.println("Meilleur étudiant : "
                + meilleur.getPrenom() + " " + meilleur.getNom()
                + " (moyenne " + String.format("%.2f", meilleur.calculerMoyenne()) + ")");
    
    }
		
	}


