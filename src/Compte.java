public class Compte {
    private int solde = 1600;

    // méthode de transaction
    public  void transactionCmpt(int montant, String type) {
        if (type.equalsIgnoreCase("debit")) {
            if (this.solde - montant >= 100) {  // seuil minimum 100
                this.solde -= montant;
                System.out.println(Thread.currentThread().getName() + " → Débit de " + montant + " DH | Nouveau solde : " + solde);
            } else {
                System.out.println(Thread.currentThread().getName() + " → Solde insuffisant pour débit !");
            }
        }
        else if (type.equalsIgnoreCase("versement")) {
            this.solde += montant;
            System.out.println(Thread.currentThread().getName() + " → Versement de " + montant + " DH | Nouveau solde : " + solde);
        }
        else {
            System.out.println("Type d'opération inconnu : " + type);
        }
    }

    public void afficherSolde() {
        System.out.println("💰 Solde actuel du compte : " + solde + " DH");
    }
}
