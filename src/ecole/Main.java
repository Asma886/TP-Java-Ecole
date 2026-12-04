package ecole;

public class Main {

    public static void main( String[] args) {

        Etudiant e1 = new Etudiant("asma", "ben messaoud","asma@gmail.com", "E001");

        Etudiant e2 = new Etudiant("loojayn", "aaaa", "loojayn@gmail.com", "E002");

        Enseignant ens1 = new Enseignant("asma", "aajjzj","asmaa@gmail.com", "Informatique", 20);

        Enseignant ens2 = new Enseignant("Nour", "eedefe","nour@gmail.com", "Mathematiques", 15);
        e1.ajouterNote(15);
        e1.ajouterNote(18);
        e1.ajouterNote(17);
        e2.ajouterNote(12);
        e2.ajouterNote(14);
        e2.ajouterNote(13);
        Personne[] personnes = {e1, e2, ens1, ens2};

        for (Personne p : personnes) {

            p.afficherInfos();
        }

        Cours cours = new Cours("Java", ens1);

        cours.ajouterEtudiant(e1);

        cours.ajouterEtudiant(e2);

        cours.afficherMeilleurEtudiant();

    }

}
