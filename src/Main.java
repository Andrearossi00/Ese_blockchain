/**
 * Classe principale del programma.
 * Serve per avviare l'applicazione e testare la blockchain.
 */
public class Main {

    /**
     * Metodo main: punto di partenza del programma.
     * Qui vengono creati e aggiunti i blocchi alla blockchain.
     */
    public static void main(String[] args) {

        // Messaggio iniziale per indicare che il mining è iniziato
        System.out.println("Mining blockchain...\n");

        // Creazione del primo blocco (genesis block)
        Blockchain.addBlock(new Block("Genesis Block", "0"));

        // Creazione del secondo blocco, collegato al primo
        Blockchain.addBlock(new Block("Second Block", Blockchain.blockchain.get(0).hash));

        // Creazione del terzo blocco, collegato al secondo
        Blockchain.addBlock(new Block("Third Block", Blockchain.blockchain.get(1).hash));

        // Controllo se la blockchain è valida
        System.out.println("\nBlockchain valid: " + Blockchain.isChainValid());
    }
}