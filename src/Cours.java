import java.util.ArrayList;
import java.util.List;

public class Cours {
    private int courseId;
    private String titre;
    private String description;
    private Instructeur instructeur;
    private List<Etudiant> etudiants;

    public Cours(int courseId, String titre, String description) {
        this.courseId = courseId;
        this.titre = titre;
        this.description = description;
        this.etudiants = new ArrayList<>();
        this.instructeur = null;
    }

    public void ajouterEtudiant(Etudiant e) {
        if (!etudiants.contains(e)) {
            etudiants.add(e);
        }
    }

    public void assignerInstructeur(Instructeur i) {
        this.instructeur = i;
    }

    public void afficherDetails() {
        String nomInstructeur = (instructeur != null) ? instructeur.getNom() : "Non assigné";

        System.out.println("\n--- Détails du Cours : " + titre + " ---");
        System.out.println("ID : " + courseId);
        System.out.println("Instructeur : " + nomInstructeur);
        System.out.println("Étudiants inscrits (" + etudiants.size() + ") :");

        if (etudiants.isEmpty()) {
            System.out.println("    Aucun étudiant.");
        } else {
            for (Etudiant e : etudiants) {
                System.out.println("    - " + e.getNom() + " (ID: " + e.getStudentId() + ")");
            }
        }
    }

    // Getters
    public int getCourseId() { return courseId; }
    public String getTitre() { return titre; }
}