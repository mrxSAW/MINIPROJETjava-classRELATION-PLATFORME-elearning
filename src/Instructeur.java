import java.util.ArrayList;
import java.util.List;

public class Instructeur {
    private int instructorId;
    private String nom;
    private String specialisation;
    private List<Cours> coursAssignes; // Liste pour la méthode afficherCours()

    public Instructeur(int instructorId, String nom, String specialisation) {
        this.instructorId = instructorId;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursAssignes = new ArrayList<>(); // Initialisation de la liste
    }

    // Méthode pour assigner un cours (liaison bidirectionnelle)
    public void assignerCours(Cours c) {
        c.assignerInstructeur(this);
        this.coursAssignes.add(c); // Ajout du cours à la liste de l'instructeur
        System.out.println("Le cours '" + c.getTitre() + "' est assigné à l'instructeur " + this.nom);
    }

    // Affiche tous les cours de cet instructeur
    public void afficherCours() {
        System.out.println("\n--- Cours assignés à l'instructeur " + this.nom + " ---");
        if (coursAssignes.isEmpty()) {
            System.out.println("Aucun cours assigné.");
            return;
        }
        for (Cours c : coursAssignes) {
            System.out.println("- " + c.getTitre());
        }
    }

    // Getters
    public int getInstructorId() { return instructorId; }
    public String getNom() { return nom; }
    public String getSpecialisation() { return specialisation; }
}