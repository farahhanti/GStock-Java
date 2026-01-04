import java.util.LinkedList;
import java.util.List;
import java.util.Collection;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

public class TestMain {
    public static void main(String[] args) throws InterruptedException, ExecutionException {

        // Étape 0 : instancier les étudiants
        Etudiant et1 = new Etudiant("cne1", "smaili", List.of(14, 12, 11, 9, 20, 12));
        Etudiant et2 = new Etudiant("cne2", "hassani", List.of(11, 9, 10, 8, 12, 9));
        Etudiant et3 = new Etudiant("cne3", "hamdani", List.of(9, 10, 14, 13, 17, 15));
        Etudiant et4 = new Etudiant("cne4", "talbi", List.of(10, 14, 15, 12, 20, 14));
        Etudiant et5 = new Etudiant("cne5", "saadani", List.of(14, 15, 17, 19, 11));
        Etudiant et6 = new Etudiant("cne6", "malhawi", List.of(15, 12, 20, 18));
        Etudiant et7 = new Etudiant("cne7", "nouri", List.of(14, 12, 17, 15, 18));
        Etudiant et8 = new Etudiant("cne8", "mounir", List.of(13, 14, 19, 12, 11, 14));

        // Étape 1 : création du ThreadPoolExecutor (4 threads en parallèle)
        ThreadPoolExecutor ourExecutor = (ThreadPoolExecutor) Executors.newFixedThreadPool(4);

        // Étape 2 : création d'une collection pour suivre les threads (futures)
        Collection<Future<?>> systemAttente = new LinkedList<>();

        // Étape 2 : lancer 8 tâches sur 4 threads
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et1)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et2)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et3)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et4)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et5)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et6)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et7)));
        systemAttente.add(ourExecutor.submit(new TaskCalculEtudiant(et8)));

        // Étape 5 : attendre la fin des threads avant d’exécuter l’affichage
        for (Future<?> f : systemAttente) {
            f.get(); // bloque jusqu’à ce que la tâche soit terminée
        }

        // Étape 3 : affichage des résultats
        System.out.println("\n--- Résultats des moyennes ---");
        System.out.println(et1.cne + " : " + et1.moyenne);
        System.out.println(et2.cne + " : " + et2.moyenne);
        System.out.println(et3.cne + " : " + et3.moyenne);
        System.out.println(et4.cne + " : " + et4.moyenne);
        System.out.println(et5.cne + " : " + et5.moyenne);
        System.out.println(et6.cne + " : " + et6.moyenne);
        System.out.println(et7.cne + " : " + et7.moyenne);
        System.out.println(et8.cne + " : " + et8.moyenne);

        // Étape 4 : fermer le thread pool proprement
        ourExecutor.shutdown();
    }
}
