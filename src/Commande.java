import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Commande {
    private int id;
    private Client client;
    private LocalDate dateCommande;
    private List<Produit> produits;
    private double total;
    private String statut; // e.g. "EN COURS", "LIVRÉE", "ANNULÉE"

    public Commande(int id, Client client) {
        this.id = id;
        this.client = client;
        this.dateCommande = LocalDate.now();
        this.produits = new ArrayList<>();
        this.total = 0.0;
        this.statut = "EN COURS";
    }

    // ➕ Ajouter un produit
    public void ajouterProduit(Produit produit) {
        produits.add(produit);
        total += produit.getPrixUnitaire() * produit.getQuantite();
    }

    // ➖ Retirer un produit
    public void retirerProduit(Produit produit) {
        if (produits.remove(produit)) {
            total -= produit.getPrixUnitaire() * produit.getQuantite();
        }
    }

    // 🧾 Afficher le résumé
    public void afficherCommande() {
        System.out.println("\n--- Commande #" + id + " ---");
        System.out.println("Client : " + client.getNomUtilisateur());
        System.out.println("Date : " + dateCommande);
        System.out.println("Statut : " + statut);
        System.out.println("Produits :");
        for (Produit p : produits) {
            System.out.println(" - " + p.getNom() + " (" + p.getQuantite() + " x " + p.getPrixUnitaire() + " DH)");
        }
        System.out.println("Total : " + total + " DH");
    }

    // 🧩 Getters / Setters
    public int getIdCommande() { return id; }
    public void setIdCommande(int id) { this.id = id; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public LocalDate getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDate dateCommande) { this.dateCommande = dateCommande; }

    public List<Produit> getProduits() { return produits; }
    public void setProduits(List<Produit> produits) { this.produits = produits; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}
