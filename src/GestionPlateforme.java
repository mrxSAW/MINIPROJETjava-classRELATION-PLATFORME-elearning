import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Optional;
// Nécessite d'avoir les classes Etudiant, Instructeur, Cours définies.

public class GestionPlateforme {

    // Listes dynamiques pour stocker les objets
    private List<Etudiant> listeEtudiants = new ArrayList<>();
    private List<Instructeur> listeInstructeurs = new ArrayList<>();
    private List<Cours> listeCours = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GestionPlateforme app = new GestionPlateforme();
        app.executerMenu();
    }

    private void executerMenu() {
        int choix = 0;
        do {
            afficherMenu();
            if (scanner.hasNextInt()) {
                choix = scanner.nextInt();
                scanner.nextLine(); // Consomme le saut de ligne
                traiterChoix(choix);
            } else {
                System.out.println("Choix invalide. Veuillez entrer un nombre.");
                scanner.nextLine(); // Consomme l'entrée invalide
            }
        } while (choix != 7);
    }

    private void afficherMenu() {
        System.out.println("\n=== Menu Gestion des Cours ===");
        System.out.println("1. Ajouter un étudiant");
        System.out.println("2. Ajouter un instructeur");
        System.out.println("3. Ajouter un cours");
        System.out.println("4. Inscrire un étudiant à un cours");
        System.out.println("5. Assigner un instructeur à un cours");
        System.out.println("6. Afficher les détails d’un cours");
        System.out.println("7. Quitter");
        System.out.println("8. Afficher les cours d'un étudiant"); // NOUVEAU
        System.out.println("9. Afficher les cours d'un instructeur"); // NOUVEAU
        System.out.print("Choix : ");
    }

    private void traiterChoix(int choix) {
        switch (choix) {
            case 1: ajouterEtudiant(); break;
            case 2: ajouterInstructeur(); break;
            case 3: ajouterCours(); break;
            case 4: inscrireEtudiantACours(); break;
            case 5: assignerInstructeurACours(); break;
            case 6: afficherDetailsCours(); break;
            case 7: System.out.println("Fermeture de la plateforme. Au revoir !"); break;
            case 8: afficherCoursEtudiant(); break; // Nouvelle action
            case 9: afficherCoursInstructeur(); break; // Nouvelle action
            default: System.out.println("Option non reconnue.");
        }
    }

    // Méthodes d'ajout
    private void ajouterEtudiant() {
        System.out.print("Entrez l'ID de l'étudiant (int) : "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Entrez le nom de l'étudiant : "); String nom = scanner.nextLine();
        System.out.print("Entrez l'email : "); String email = scanner.nextLine();
        listeEtudiants.add(new Etudiant(id, nom, email)); System.out.println("Étudiant ajouté : " + nom + ".");
    }

    private void ajouterInstructeur() {
        System.out.print("Entrez l'ID de l'instructeur (int) : "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Entrez le nom de l'instructeur : "); String nom = scanner.nextLine();
        System.out.print("Entrez la spécialisation : "); String spec = scanner.nextLine();
        listeInstructeurs.add(new Instructeur(id, nom, spec)); System.out.println("Instructeur ajouté : " + nom + ".");
    }

    private void ajouterCours() {
        System.out.print("Entrez l'ID du cours (int) : "); int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Entrez le titre du cours : "); String titre = scanner.nextLine();
        System.out.print("Entrez la description : "); String desc = scanner.nextLine();
        listeCours.add(new Cours(id, titre, desc)); System.out.println("Cours ajouté : " + titre + ".");
    }

    // Méthodes de recherche (utilisent Optional pour la robustesse)
    private Optional<Etudiant> trouverEtudiant(int id) {
        return listeEtudiants.stream().filter(e -> e.getStudentId() == id).findFirst();
    }
    private Optional<Cours> trouverCours(int id) {
        return listeCours.stream().filter(c -> c.getCourseId() == id).findFirst();
    }
    private Optional<Instructeur> trouverInstructeur(int id) {
        return listeInstructeurs.stream().filter(i -> i.getInstructorId() == id).findFirst();
    }

    // Méthodes de liaison
    private void inscrireEtudiantACours() {
        System.out.print("Entrez l'ID de l'étudiant : "); int etudiantId = scanner.nextInt();
        System.out.print("Entrez l'ID du cours : "); int coursId = scanner.nextInt(); scanner.nextLine();
        Optional<Etudiant> optEtudiant = trouverEtudiant(etudiantId);
        Optional<Cours> optCours = trouverCours(coursId);
        if (optEtudiant.isPresent() && optCours.isPresent()) {
            optEtudiant.get().inscrire(optCours.get());
            System.out.println("Étudiant inscrit avec succès !");
        } else {
            System.out.println("Erreur : ID étudiant ou ID cours introuvable.");
        }
    }

    private void assignerInstructeurACours() {
        System.out.print("Entrez l'ID de l'instructeur : "); int instructeurId = scanner.nextInt();
        System.out.print("Entrez l'ID du cours : "); int coursId = scanner.nextInt(); scanner.nextLine();
        Optional<Instructeur> optInstructeur = trouverInstructeur(instructeurId);
        Optional<Cours> optCours = trouverCours(coursId);
        if (optInstructeur.isPresent() && optCours.isPresent()) {
            optInstructeur.get().assignerCours(optCours.get());
            System.out.println("Instructeur assigné avec succès !");
        } else {
            System.out.println("Erreur : ID instructeur ou ID cours introuvable.");
        }
    }

    private void afficherDetailsCours() {
        System.out.print("Entrez l'ID du cours à afficher : "); int coursId = scanner.nextInt(); scanner.nextLine();
        Optional<Cours> optCours = trouverCours(coursId);
        if (optCours.isPresent()) {
            optCours.get().afficherDetails();
        } else {
            System.out.println("Erreur : Cours introuvable.");
        }
    }

    // Affichage des cours par étudiant (Option 8)
    private void afficherCoursEtudiant() {
        System.out.print("Entrez l'ID de l'étudiant dont vous voulez voir les cours : "); int etudiantId = scanner.nextInt(); scanner.nextLine();
        Optional<Etudiant> optEtudiant = trouverEtudiant(etudiantId);
        if (optEtudiant.isPresent()) {
            optEtudiant.get().afficherCours();
        } else {
            System.out.println("Erreur : Étudiant introuvable.");
        }
    }

    // Affichage des cours par instructeur option 9
    private void afficherCoursInstructeur() {
        System.out.print("Entrez l'ID de l'instructeur dont vous voulez voir les cours : "); int instructeurId = scanner.nextInt(); scanner.nextLine();
        Optional<Instructeur> optInstructeur = trouverInstructeur(instructeurId);
        if (optInstructeur.isPresent()) {
            optInstructeur.get().afficherCours();
        } else {
            System.out.println("Erreur : Instructeur introuvable.");
        }
    }
}