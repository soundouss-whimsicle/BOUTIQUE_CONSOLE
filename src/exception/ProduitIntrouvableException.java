package exception;

public class ProduitIntrouvableException extends Exception {
    private static final long serialVersionUID = 1L;

    public ProduitIntrouvableException(String reference) {
        super("Produit introuvable : " + reference);
    }
}
