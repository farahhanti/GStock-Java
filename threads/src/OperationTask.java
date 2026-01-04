public class OperationTask extends Thread {
    private Compte compte;
    private int montant;
    private String type;

    public OperationTask(Compte compte, int montant, String type) {
        this.compte = compte;
        this.montant = montant;
        this.type = type;
    }

    @Override
    public void run() {
        compte.transactionCmpt(montant, type);
    }
}
