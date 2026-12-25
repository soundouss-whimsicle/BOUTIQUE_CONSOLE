/**
 * Levée quand on cherche dans le catalogue une référence qui n'existe pas.
 */
// CONSIGNE (ch. 7, jour 8) : exception personnalisée vérifiée (extends Exception).
// Un produit inconnu est une situation prévisible et récupérable (redemander une référence).
public class ProduitIntrouvableException extends Exception {

    private static final long serialVersionUID = 1L;

    public ProduitIntrouvableException(String reference) {
        super("Produit introuvable : " + reference);
    }
}
