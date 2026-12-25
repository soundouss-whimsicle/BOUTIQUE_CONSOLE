//Levée quand on cherche dans le catalogue une référence qui n'existe pas

// Exception personnalisée vérifiée (extends Exception)
// Un produit inconnu est une situation prévisible et récupérable (redemander une référence)
public class ProduitIntrouvableException extends Exception {

    public ProduitIntrouvableException(String reference) {
        super("Produit introuvable : " + reference);
    }
}
