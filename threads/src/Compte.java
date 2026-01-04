public class Compte {
    private int solde = 1500;

    // méthode de transaction
    public synchronized void transactionCmpt(int montant, String type) {
        if (type.equalsIgnoreCase("debit")) {
            if (this.solde - montant >= 0) {  // seuil minimum 0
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

    public synchronized void afficherSolde() {
        System.out.println("💰 Solde actuel du compte : " + solde + " DH");
    }
}
