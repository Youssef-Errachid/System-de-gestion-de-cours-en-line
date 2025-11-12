import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Etudiant> etudiants = new ArrayList<>();
    private static List<Instructeur> instructeurs = new ArrayList<>();
    private static List<Cours> cours = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean continuer = true;
        while (continuer) {
            Menu();
            int choix = lireID("Choix : ");

            switch (choix) {
                case 1:
                    ajouterEtudiant();
                    break;
                case 2:
                    ajouterInstructeur();
                    break;
                case 3:
                    ajouterCours();
                    break;
                case 4:
                    inscrireEtudiant();
                    break;
                case 5:
                    assignerInstructeur();
                    break;
                case 6:
                    afficherDetailsCours();
                    break;
                case 7:
                    continuer = false;
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        }
        scanner.close();
    }

    private static void Menu() {
        System.out.println("\n=== Menu Gestion des Cours ===");
        System.out.println("1. Ajouter un étudiant");
        System.out.println("2. Ajouter un instructeur");
        System.out.println("3. Ajouter un cours");
        System.out.println("4. Inscrire un étudiant à un cours");
        System.out.println("5. Assigner un instructeur à un cours");
        System.out.println("6. Afficher les détails d'un cours");
        System.out.println("7. Quitter");
        System.out.println("================================");
    }

    private static void ajouterEtudiant() {
        System.out.println("\n--- Ajouter un étudiant ---");
        int id = lireID("ID de l'étudiant : ");

        if (trouverEtudiant(id) != null) {
            System.out.println("Un étudiant avec cet ID existe déjà !");
            return;
        }

        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Email : ");
        String email = scanner.nextLine();

        Etudiant etudiant = new Etudiant(id, nom, email);
        etudiants.add(etudiant);
        System.out.println("Étudiant ajouté avec succès !");
    }

    private static void ajouterInstructeur() {
        System.out.println("\n--- Ajouter un instructeur ---");
        int id = lireID("ID de l'instructeur : ");

        if (trouverInstructeur(id) != null) {
            System.out.println("Un instructeur avec cet ID existe déjà !");
            return;
        }

        System.out.print("Nom : ");
        String nom = scanner.nextLine();
        System.out.print("Spécialisation : ");
        String spec = scanner.nextLine();

        Instructeur instructeur = new Instructeur(id, nom, spec);
        instructeurs.add(instructeur);
        System.out.println("Instructeur ajouté avec succès !");
    }

    private static void ajouterCours() {
        System.out.println("\n--- Ajouter un cours ---");
        int id = lireID("ID du cours : ");

        if (trouverCours(id) != null) {
            System.out.println("Un cours avec cet ID existe déjà !");
            return;
        }

        System.out.print("Titre : ");
        String titre = scanner.nextLine();
        System.out.print("Description : ");
        String description = scanner.nextLine();

        Cours c = new Cours(id, titre, description);
        cours.add(c);
        System.out.println("Cours ajouté avec succès !");
    }

    private static void inscrireEtudiant() {
        System.out.println("\n--- Inscrire un étudiant à un cours ---");
        int studentId = lireID("Entrez l'ID de l'étudiant : ");
        int courseId = lireID("Entrez l'ID du cours : ");

        Etudiant etudiant = trouverEtudiant(studentId);
        Cours c = trouverCours(courseId);

        if (etudiant == null) {
            System.out.println("Étudiant introuvable !");
            return;
        }
        if (c == null) {
            System.out.println("Cours introuvable !");
            return;
        }

        etudiant.inscrire(c);
        System.out.println("Étudiant inscrit avec succès !");
    }

    private static void assignerInstructeur() {
        System.out.println("\n--- Assigner un instructeur à un cours ---");
        int instructorId = lireID("Entrez l'ID de l'instructeur : ");
        int courseId = lireID("Entrez l'ID du cours : ");

        Instructeur instructeur = trouverInstructeur(instructorId);
        Cours c = trouverCours(courseId);

        if (instructeur == null) {
            System.out.println("Instructeur introuvable !");
            return;
        }
        if (c == null) {
            System.out.println("Cours introuvable !");
            return;
        }

        instructeur.assignerCours(c);
        System.out.println("Instructeur assigné avec succès !");
    }

    private static void afficherDetailsCours() {
        System.out.println("\n--- Afficher les détails d'un cours ---");
        int courseId = lireID("Entrez l'ID du cours : ");

        Cours c = trouverCours(courseId);
        if (c == null) {
            System.out.println("Cours introuvable !");
            return;
        }

        c.afficherDetails();
    }

    private static Etudiant trouverEtudiant(int id) {
        for (Etudiant e : etudiants) {
            if (e.getStudentId() == id) {
                return e;
            }
        }
        return null;
    }

    private static Instructeur trouverInstructeur(int id) {
        for (Instructeur i : instructeurs) {
            if (i.getInstructorId() == id) {
                return i;
            }
        }
        return null;
    }

    private static Cours trouverCours(int id) {
        for (Cours c : cours) {
            if (c.getCourseId() == id) {
                return c;
            }
        }
        return null;
    }

    private static int lireID(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Veuillez entrer un nombre valide : ");
            scanner.next();
        }
        int valeur = scanner.nextInt();
        scanner.nextLine();
        return valeur;
    }


}