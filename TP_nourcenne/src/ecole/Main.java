package ecole;

public class Main {

	public Main() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Etudiant e1 = new Etudiant("Ben Ali", "Sami", "sami.benali@ecole.tn", "ETU001");
	        e1.ajouterNote(14);
	        e1.ajouterNote(16.5);
	        e1.ajouterNote(12);

	        Etudiant e2 = new Etudiant("Trabelsi", "Amira", "amira.trabelsi@ecole.tn", "ETU002");
	        e2.ajouterNote(18);
	        e2.ajouterNote(15);
	        e2.ajouterNote(17);

	        Enseignant p1 = new Enseignant("Gharbi", "Karim", "karim.gharbi@ecole.tn", "Java", 120);
	        Enseignant p2 = new Enseignant("Mansouri", "Leila", "leila.mansouri@ecole.tn", "Base de données", 90);

	        Personne[] personnes = { e1, e2, p1, p2 };

	        for (Personne p : personnes) {
	            p.afficherInfos();
	            System.out.println("-----------------------------");
	           
	        }
	        Cours c = new Cours("Programmation Java", p1);
	        c.inscrire(e1);
	        c.inscrire(e2);
	        c.afficherMeilleurEtudiant();
	    }
	

	}


