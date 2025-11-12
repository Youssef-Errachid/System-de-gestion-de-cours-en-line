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
        }

        public void ajouterEtudiant(Etudiant etudiant) {
            if (!etudiants.contains(etudiant)) {
                etudiants.add(etudiant);
            }
        }

        public void assignerInstructeur(Instructeur instructeur) {
            this.instructeur = instructeur;
        }
        public void afficherDetails() {
            System.out.println("\n========================================");
            System.out.println("Détails du cours");
            System.out.println("========================================");
            System.out.println("ID: " + courseId);
            System.out.println("Titre: " + titre);
            System.out.println("Description: " + description);
            if (instructeur != null) {
                System.out.println("Instructeur: " + instructeur.getNom() +
                        " (" + instructeur.getSpecialisation() + ")");
            } else {
                System.out.println("Instructeur: Non assigné");
            }
            System.out.println("\nÉtudiants inscrits (" + etudiants.size() + "):");
            if (etudiants.isEmpty()) {
                System.out.println("  Aucun étudiant inscrit");
            } else {
                for (Etudiant e : etudiants) {
                    System.out.println("  - " + e.getNom() + " (ID: " + e.getStudentId() + ")");
                }
            }
            System.out.println("========================================");
        }
        public int getCourseId() {
            return courseId;
        }
        public String getTitre() {
            return titre;
        }
        public List<Etudiant> getEtudiants() {
            return etudiants;
        }

        @Override
        public String toString() {
            return "Cours{ID=" + courseId + ", Titre='" + titre + "'}";
        }

}
