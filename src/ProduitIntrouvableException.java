public class ProduitIntrouvableException extends Exception {

    public ProduitIntrouvableException(String cle) {
        super("Produit introuvable : " + cle);
    }
}