import java.util.ArrayList;
import java.util.List;

public class Instructeur {
    private int instructorId;
    private String nom;
    private String specialisation;
    private List<Cours> coursAssignes;

    public Instructeur(int instructorId, String nom, String specialisation) {
        this.instructorId = instructorId;
        this.nom = nom;
        this.specialisation = specialisation;
        this.coursAssignes = new ArrayList<>();
    }

    public void assignerCours(Cours cours) {
        if (!coursAssignes.contains(cours)) {
            coursAssignes.add(cours);
            cours.assignerInstructeur(this);
            System.out.println("Instructeur " + nom + " assigné au cours " + cours.getTitre());
        } else {
            System.out.println("Instructeur déjà assigné à ce cours.");
        }
    }

    public void afficherCours() {
        System.out.println("\n=== Cours de l'instructeur " + nom + " ===");
        if (coursAssignes.isEmpty()) {
            System.out.println("Aucun cours assigné.");
        } else {
            for (Cours cours : coursAssignes) {
                System.out.println("- " + cours.getTitre() + " (" + cours.getEtudiants().size() + " étudiants)");
            }
        }
    }

    // Getters
    public int getInstructorId() {
        return instructorId;
    }

    public String getNom() {
        return nom;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    @Override
    public String toString() {
        return "Instructeur{ID=" + instructorId + ", Nom='" + nom + "', Spécialisation='" + specialisation + "'}";
    }
}

