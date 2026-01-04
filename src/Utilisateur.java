
public interface Utilisateur {
        int getId();
        void setId(int id);

        String getNomUtilisateur();
        void setNomUtilisateur(String nomUtilisateur);

        String getMotDePasse();
        void setMotDePasse(String motDePasse);

        String getRole();
        void setRole(String role);

        boolean seConnecter();
        void seDeconnecter();
}