import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        Compte compte = new Compte();

        OperationTask op1 = new OperationTask(compte, 500, "debit");
        OperationTask op2 = new OperationTask(compte, 300, "versement");
        OperationTask op3 = new OperationTask(compte, 2000, "debit");

        // lancement des threads
        op1.start();
        op2.start();
        op3.start();

        // attendre la fin
        try {
            op1.join();
            op2.join();
            op3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        compte.afficherSolde();


        // C.Etudiant
        // ÉTAPE 0 : créer la liste des étudiants
        List<Etudiant> etudiants = Arrays.asList(
                new Etudiant("Amine", Arrays.asList(12.0, 14.0, 16.0)),
                new Etudiant("Sara", Arrays.asList(15.0, 10.0, 11.0)),
                new Etudiant("Youssef", Arrays.asList(9.0, 13.0, 12.0)),
                new Etudiant("Fatima", Arrays.asList(18.0, 16.0, 17.0)),
                new Etudiant("Lina", Arrays.asList(11.0, 13.0, 15.0)),
                new Etudiant("Adam", Arrays.asList(14.0, 15.0, 16.0)),
                new Etudiant("Hassan", Arrays.asList(8.0, 10.0, 9.0)),
                new Etudiant("Nour", Arrays.asList(19.0, 18.0, 17.0))
        );

        // ÉTAPE 1 : Créer un pool de 4 threads
        ExecutorService executor = Executors.newFixedThreadPool(4);

        try {
            // ÉTAPE 2 : Lancer les calculs en parallèle
            List<Future<Double>> futures = executor.invokeAll(etudiants);

            // ÉTAPE 3 : Attendre la fin et afficher les résultats
            System.out.println("\n--- Résultats finaux ---");
            int i = 0;
            for (Future<Double> f : futures) {
                double moyenne = f.get(); // bloquant
                System.out.println(etudiants.get(i++).toString() + " → Moyenne finale = " + moyenne);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            // ÉTAPE 4 : arrêter le service
            executor.shutdown();
        }

        // ÉTAPE 5 : attendre la terminaison
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                System.out.println("Certaines tâches ne se sont pas terminées à temps...");
            } else {
                System.out.println("Toutes les tâches terminées avec succès !");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
