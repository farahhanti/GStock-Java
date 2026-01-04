public class Produit {
    private int idProduit;
    private String nom;
    private double prixUnitaire;
    private int quantite;

    public Produit(int idProduit, String nom, double prixUnitaire, int quantite) {
        this.idProduit = idProduit;
        this.nom = nom;
        this.prixUnitaire = prixUnitaire;
        this.quantite = quantite;
    }

    public double calculerValeurStock() {
        return prixUnitaire * quantite;
    }

    // Getters/setters
    public int getIdProduit() { return idProduit; }
    public String getNom() { return nom; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public int getQuantite() { return quantite; }
}