
    public class Admin implements Utilisateur {
        private int id;
        private String nomUtilisateur;
        private String motDePasse;
        private String role = "ADMIN";

        // comportements spécifiques
        public void gererUtilisateurs() {
            System.out.println("Admin gère les utilisateurs...");
        }

        public void genererRapport() {
            System.out.println("Admin génère un rapport de stock...");
        }

        // implémentation interface
        @Override public int getId() { return id; }
        @Override public void setId(int id) { this.id = id; }

        @Override public String getNomUtilisateur() { return nomUtilisateur; }
        @Override public void setNomUtilisateur(String nomUtilisateur) { this.nomUtilisateur = nomUtilisateur; }

        @Override public String getMotDePasse() { return motDePasse; }
        @Override public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }

        @Override public String getRole() { return role; }
        @Override public void setRole(String role) { this.role = role; }

        @Override public boolean seConnecter() {
            System.out.println("Admin connecté : " + nomUtilisateur);
            return true;
        }

        @Override public void seDeconnecter() {
            System.out.println("Admin déconnecté");
        }
    }

