public class BankManager {
    public static void main(String[] args) {
        // --- ÉTAPE 1 : Créer une instance de chaque classe enfant ---
        CheckingAccount monCompteCourant = new CheckingAccount();
        SavingsAccount monEpargne = new SavingsAccount();
        COD monCertificat = new COD();

        // --- ÉTAPE 2 : Définir les valeurs (SET) ---
        monCompteCourant.account = "FR-CUR-123";
        monCompteCourant.balance = 1500.50;
        monCompteCourant.limit = 500.0; // Spécifique au compte courant

        monEpargne.account = "FR-SAV-456";
        monEpargne.balance = 3000.0;

        monCertificat.account = "FR-COD-789";
        monCertificat.balance = 10000.0;

        // --- ÉTAPE 3 : Lire les valeurs (GET) ---
        System.out.println("--- INFOS BANCAIRES ---");
        System.out.println("Compte Courant n°: " + monCompteCourant.account + " | Solde : " + monCompteCourant.balance + "€ | Limite : " + monCompteCourant.limit + "€");
        System.out.println("Compte Epargne n°: " + monEpargne.account + " | Solde : " + monEpargne.balance + "€");
        System.out.println("Compte COD n°     : " + monCertificat.account + " | Solde : " + monCertificat.balance + "€");
    }
}