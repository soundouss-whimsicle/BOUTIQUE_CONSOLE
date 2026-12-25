/**
 * Levée quand on demande plus d'un produit que le stock n'en contient.
 */
// CONSIGNE (ch. 7, jour 8) : exception personnalisée vérifiée (extends Exception).
// L'appelant peut réagir (proposer une quantité moindre), le compilateur l'oblige donc à la traiter.
public class StockInsuffisantException extends Exception {

    private static final long serialVersionUID = 1L;

    // Une exception peut porter des données : ici, la quantité demandée et le stock disponible.
    private final int demandee;
    private final int disponible;

    public StockInsuffisantException(String produit, int demandee, int disponible) {
        super("Stock insuffisant pour '" + produit + "' : demandé " + demandee
                + ", disponible " + disponible);
        this.demandee = demandee;
        this.disponible = disponible;
    }

    public int getDemandee() {
        return demandee;
    }

    public int getDisponible() {
        return disponible;
    }
}
