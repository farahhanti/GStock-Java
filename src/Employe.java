
public class Employe implements Utilisateur {
    private int id;
    private String nomUtilisateur;
    private String motDePasse;
    private String role = "EMPLOYE";

    public void gererStock() {
        System.out.println("Employé gère le stock...");
    }

    public void preparerCommande() {
        System.out.println("Employé prépare une commande...");
    }

    @Override public int getId() { return id; }
    @Override public void setId(int id) { this.id = id; }
    @Override public String getNomUtilisateur() { return nomUtilisateur; }
    @Override public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }
    @Override public String getMotDePasse() { return motDePasse; }
    @Override public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    @Override public String getRole() { return role; }
    @Override public void setRole(String role) { this.role = role; }
    @Override public boolean seConnecter() {
        System.out.println("Employé connecté : " + nomUtilisateur);
        return true;
    }
    @Override public void seDeconnecter() {
        System.out.println("Employé déconnecté.");
    }
}