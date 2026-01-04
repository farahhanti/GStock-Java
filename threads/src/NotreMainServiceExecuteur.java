import java.util.concurrent.*;

public class NotreMainServiceExecuteur {
    public static void main(String[] args) {
        // 🔹 Un Callable : il renvoie une valeur
        Callable<String> c = () -> "Bonjour, je suis Callable!";

        // 🔹 Un Runnable : il ne renvoie rien
        Runnable r = () -> System.out.println("Bonjour, je suis Runnable!");

        // 🔹 Future : permet de récupérer le résultat d’un Callable
        // 🔹 ExecutorService : gère l’exécution de threads de manière contrôlée

        ExecutorService ex1 = Executors.newSingleThreadExecutor();    // un seul thread
        ExecutorService ex2 = Executors.newFixedThreadPool(4);        // pool fixe de 4 threads
        ExecutorService ex3 = Executors.newCachedThreadPool();        // pool dynamique

        // Exécution d’un Runnable (ne renvoie rien)
        ex1.execute(r);

        // Exécution d’un Callable (renvoie une valeur via Future)
        Future<String> future = ex2.submit(c);

        try {
            // future.get() bloque jusqu’à ce que la tâche Callable soit terminée
            System.out.println(future.get());
        } catch (ExecutionException | InterruptedException e) {
            System.err.println("❌ ERREUR : " + e.getMessage());
        }

        // Fermeture propre des services
        ex1.shutdown();
        ex2.shutdown();
        ex3.shutdown();
    }
}
