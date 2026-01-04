
import java.util.ArrayList;
import java.util.List;

public class Client implements Utilisateur {
    private int id;
    private String nomUtilisateur;
    private String motDePasse;
    private String role = "CLIENT";

    private String nom;
    private String prenom;
    private String email;
    private String adresse;

    //  Collection
    private List<Commande> commandes = new ArrayList<>();

    public void passerCommande(Commande commande) {
        commandes.add(commande);
        System.out.println("Client " + nom + " passe une commande : " + commande.getIdCommande());
    }

    public List<Commande> getCommandes() { return commandes; }

    @Override public int getId() { return id; }
    @Override public void setId(int id) { this.id = id; }
    @Override public String getNomUtilisateur() { return nomUtilisateur; }
    @Override public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }
    @Override public String getMotDePasse() { return motDePasse; }
    @Override public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    @Override public String getRole() { return role; }
    @Override public void setRole(String role) { this.role = role; }
    @Override public boolean seConnecter() {
        System.out.println("Client connecté : " + nomUtilisateur);
        return true;
    }
    @Override public void seDeconnecter() {
        System.out.println("Client déconnecté.");
    }
}