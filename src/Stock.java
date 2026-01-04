public class Stock {
    private int idStock;
    private String emplacement;  // code rayon/emplacement
    private double quantite;
    private double seuilAlerte;
    private Produit produit;

    public void verifierQuantite() {
        if (quantite < seuilAlerte) {
            System.out.println("⚠️ Alerte : stock faible pour " + produit.getNom() +
                    " (" + quantite + " unités restantes)");
        } else {
            System.out.println("✅ Stock OK pour " + produit.getNom());
        }
    }

    // getters/setters
    public int getIdStock() { return idStock; }
    public void setIdStock(int idStock) { this.idStock = idStock; }

    public String getEmplacement() { return emplacement; }
    public void setEmplacement(String emplacement) { this.emplacement = emplacement; }
    public double getQuantite() { return quantite; }
    public void setQuantite(double quantite) { this.quantite = quantite; }
}
