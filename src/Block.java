import java.security.MessageDigest;

/**
 * Classe che rappresenta un singolo blocco della blockchain.
 */
public class Block {
    /**
     * Hash del blocco corrente.
     */
    public String hash;
    /**
     * Hash del blocco precedente.
     */
    public String previousHash;
    /**
     * Dati contenuti nel blocco.
     */
    public String data;

    /**
     * Momento in cui il blocco viene creato.
     */
    public long timeStamp;

    /**
     * Numero usato per il mining.
     */
    public int nonce;

    /**
     * Costruttore del blocco.
     * Inizializza i dati principali e calcola l'hash iniziale.
     *
     * @param data dati da inserire nel blocco
     * @param previousHash hash del blocco precedente
     */
    public Block(String data, String previousHash) {
        this.data = data;
        this.previousHash = previousHash;
        this.timeStamp = System.currentTimeMillis();
        this.hash = calculateHash();
    }

    /**
     * Calcola l'hash del blocco usando i suoi dati principali.
     *
     * @return hash calcolato
     */
    public String calculateHash() {
        String input = previousHash + timeStamp + nonce + data;
        return applySha256(input);
    }

    /**
     * Metodo di mining del blocco.
     * Cerca un hash che inizi con un certo numero di zeri,
     * in base alla difficoltà.
     *
     * @param difficulty livello di difficoltà del mining
     */
    public void mineBlock(int difficulty) {
        String target = new String(new char[difficulty]).replace('\0', '0');

        // Continua finché l'hash non soddisfa la difficoltà
        while (!hash.substring(0, difficulty).equals(target)) {
            nonce++;
            hash = calculateHash();
        }

        System.out.println("Block mined: " + hash);
    }

    /**
     * Applica l'algoritmo SHA-256 a una stringa.
     *
     * @param input stringa da cifrare
     * @return hash SHA-256 in formato esadecimale
     */
    private static String applySha256(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();

            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}