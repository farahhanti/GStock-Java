import java.util.List;

public class Etudiant {
    String cne;
    String nom;
    List<Integer> notes;
    double moyenne;

    public Etudiant(String cne, String nom, List<Integer> notes) {
        this.cne = cne;
        this.nom = nom;
        this.notes = notes;
    }

    public void calculerMoyenne() {
        double somme = 0;
        for (int n : notes) somme += n;
        this.moyenne = somme / notes.size();

        // simulation de traitement long
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }

        System.out.println(Thread.currentThread().getName() + " → " + nom + " : " + moyenne);
    }
}
