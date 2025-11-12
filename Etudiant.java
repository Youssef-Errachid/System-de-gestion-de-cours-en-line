import java.util.ArrayList;
import java.util.List;

public class Etudiant {
    private int studentId;
    private String nom;
    private String email;
    private List<Cours> courses;

    public Etudiant(int studentId, String nom, String email) {
        this.studentId = studentId;
        this.nom = nom;
        this.email = email;
        this.courses = new ArrayList<>();
    }

    public void inscrire(Cours cours) {
        if (!courses.contains(cours)) {
            courses.add(cours);
            cours.ajouterEtudiant(this);
            System.out.println("Étudiant " + nom + " inscrit au cours " + cours.getTitre());
        } else {
            System.out.println("Étudiant déjà inscrit à ce cours.");
        }
    }

    public void afficherCours() {
        System.out.println("\n=== Cours de " + nom + " ===");
        if (courses.isEmpty()) {
            System.out.println("Aucun cours inscrit.");
        } else {
            for (Cours cours : courses) {
                System.out.println("- " + cours.getTitre());
            }
        }
    }
    public int getStudentId() {
        return studentId;
    }

    public String getNom() {
        return nom;
    }
    @Override
    public String toString() {
        return "Étudiant{ID=" + studentId + ", Nom='" + nom + "', Email='" + email + "'}";
    }
}
