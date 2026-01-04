import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Collec
        List<Utilisateur> utilisateurs = new ArrayList<>();
        Admin admin = new Admin();
        Employe employe = new Employe();
        Client client = new Client();

        utilisateurs.add(admin);
        utilisateurs.add(employe);
        utilisateurs.add(client);

        //  Up
        Utilisateur u1 = admin;
        u1.seConnecter();

        //Down
        if (u1 instanceof Admin) {
            Admin admin2 = (Admin) u1;
            admin2.gererUtilisateurs();
        }

        // Streamm
        List<Produit> produits = Arrays.asList(
                new Produit(1, "Clavier", 150, 8),
                new Produit(2, "Souris", 80, 15),
                new Produit(3, "Écran", 1200, 3)
        );

        //STREAMSSS
        System.out.println("\n--- Produits avec stock faible (<10) ---");
        produits.stream()
                .filter(p -> p.getQuantite() < 10)
                .forEach(p -> System.out.println(p.getNom() + " (" + p.getQuantite() + ")"));


        System.out.println("\n--- Produits triés par prix ---");
        produits.stream()
                .sorted(Comparator.comparingDouble(Produit::getPrixUnitaire))
                .forEach(p -> System.out.println(p.getNom() + " - " + p.getPrixUnitaire() + " DH"));

        System.out.println("\n--- Top 2 produits les plus chers ---");
        produits.stream()
                .sorted(Comparator.comparingDouble(Produit::getPrixUnitaire).reversed())
                .limit(2)
                .forEach(p -> System.out.println(p.getNom() + " - " + p.getPrixUnitaire() + " DH"));

        System.out.println("\n--- Valeur totale du stock ---");
        double valeurTotale = produits.stream()
                .mapToDouble(p -> p.getPrixUnitaire() * p.getQuantite())
                .sum();

        System.out.println("Valeur totale : " + valeurTotale + " DH");

        System.out.println("\n--- Liste des noms de produits ---");
        produits.stream()
                .map(Produit::getNom)
                .forEach(System.out::println);

        System.out.println("\n--- Produits triés par quantité décroissante ---");
        produits.stream()
                .sorted((a, b) -> Integer.compare(b.getQuantite(), a.getQuantite()))
                .forEach(p -> System.out.println(p.getNom() + " : " + p.getQuantite()));

        System.out.println("\n--- Y a-t-il un produit coûtant plus de 1000 DH ? ---");
        boolean produitCherExiste = produits.stream()
                .anyMatch(p -> p.getPrixUnitaire() > 1000);

        System.out.println(produitCherExiste ? "Oui, il existe un produit très cher."
                : "Non, aucun produit n'est au-dessus de 1000 DH.");


        // 1) outputStream : ecrire dans un fichier

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("produits.txt"))) {
            for (Produit p : produits) {
                writer.write(p.getIdProduit() + ";" + p.getNom() + ";" + p.getPrixUnitaire() + ";" + p.getQuantite());
                writer.newLine();
            }
            System.out.println("\nFichier produits.txt créé avec succès !");
        } catch (IOException e) {
            e.printStackTrace();
        }


        // 2) inputStream: Lecture depuis le fichier
        try (BufferedReader reader = new BufferedReader(new FileReader("produits.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // avec paths
        Path path = Paths.get("produits.txt");

        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // thread
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Runnable verifierStock = () -> {
            System.out.println("\n--- Vérification du stock (Thread Executor) ---");

            for (Produit p : produits) {
                if (p.getQuantite() < 10) {
                    System.out.println("⚠️ Stock faible : " + p.getNom() + " (" + p.getQuantite() + ")");
                } else {
                    System.out.println("Stock OK : " + p.getNom() + " (" + p.getQuantite() + ")");
                }

                try {
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        executor.execute(verifierStock);

        System.out.println("\nMain continue pendant que le thread vérifie le stock...");

        executor.shutdown();
    }

}

