import java.util.ArrayList;

/**
 * Classe che rappresenta la blockchain.
 * Contiene la lista dei blocchi e i metodi per gestirli.
 */
public class Blockchain {
    /**
     * Lista che contiene tutti i blocchi della blockchain.
     */
    public static ArrayList<Block> blockchain = new ArrayList<>();
    /**
     * Difficoltà del mining.
     * Più è alta, più tempo serve per minare un blocco.
     */
    public static int difficulty = 4;
    /**
     * Aggiunge un nuovo blocco alla blockchain.
     * Prima viene minato, poi viene inserito nella lista.
     *
     * @param newBlock blocco da aggiungere
     */
    public static void addBlock(Block newBlock) {
        newBlock.mineBlock(difficulty);
        blockchain.add(newBlock);
    }

    /**
     * Controlla se la blockchain è valida.
     * Verifica che:
     * - l'hash di ogni blocco sia corretto
     * - ogni blocco punti correttamente al blocco precedente
     *
     * @return true se la blockchain è valida, false altrimenti
     */
    public static boolean isChainValid() {
        Block currentBlock;
        Block previousBlock;

        // Si parte dal secondo blocco perché il primo non ha un precedente
        for (int i = 1; i < blockchain.size(); i++) {
            currentBlock = blockchain.get(i);
            previousBlock = blockchain.get(i - 1);

            // Controlla se l'hash del blocco corrente è corretto
            if (!currentBlock.hash.equals(currentBlock.calculateHash())) {
                System.out.println("Current hash invalid");
                return false;
            }

            // Controlla se il previousHash è uguale all'hash del blocco precedente
            if (!currentBlock.previousHash.equals(previousBlock.hash)) {
                System.out.println("Previous hash mismatch");
                return false;
            }
        }
        return true;
    }
}