public class Entrepot {
    private int idEntrepot;
    private String adresse;
    private int capacite;

    public boolean verifierEspaceDisponible() {
        return capacite > 0;
    }

    // getters/setters
    public int getIdEntrepot() {
        return idEntrepot;
    }

    public void setIdEntrepot(int idEntrepot) {
        this.idEntrepot = idEntrepot;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }
}