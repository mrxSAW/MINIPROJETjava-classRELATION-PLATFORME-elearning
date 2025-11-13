import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    // Attributs
    private int studentId;
    private String nom;
    private String email;
    private List<Cours> coursInscrits; // Liste pour la méthode afficherCours()

    public Etudiant(int studentId, String nom, String email) {
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
        this.coursInscrits = new ArrayList<>(); // Initialisation de la liste
    }

    // Méthode d'inscription (liaison bidirectionnelle)
    public void inscrire(Cours c) {
        c.ajouterEtudiant(this);
        this.coursInscrits.add(c); // Ajout du cours à la liste de l'étudiant
        System.out.println(this.nom + " est maintenant inscrit au cours : " + c.getTitre());
    }

    // Affiche tous les cours de cet étudiant
    public void afficherCours() {
        System.out.println("\n--- Cours inscrits pour " + this.nom + " ---");
        if (coursInscrits.isEmpty()) {
            System.out.println("Aucun cours inscrit.");
            return;
        }
        for (Cours c : coursInscrits) {
            System.out.println("- " + c.getTitre());
        }
    }

    // Getters
    public int getStudentId() { return studentId; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
}