public class Fournisseur {

        private int idFournisseur;

        private String nom;

        private String telephone;

        private String email;



        public void fournirProduit() { /* logiquement rattaché aux commandes d’achat */ }



        // getters/setters

        public int getIdFournisseur() { return idFournisseur; }

        public void setIdFournisseur(int idFournisseur) { this.idFournisseur = idFournisseur; }

        public String getNom() { return nom; }

        public void setNom(String nom) { this.nom = nom; }

        public String getTelephone() { return telephone; }

        public void setTelephone(String telephone) { this.telephone = telephone; }

        public String getEmail() { return email; }

        public void setEmail(String email) { this.email = email; }

}

