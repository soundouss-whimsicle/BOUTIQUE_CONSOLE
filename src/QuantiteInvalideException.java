// Quantité impossible (zéro, négative ou trop grande à retirer).
// Non vérifiée : l'erreur vient du code qui appelle.
public class QuantiteInvalideException extends RuntimeException {

    public QuantiteInvalideException(String message) {
        super(message);
    }
}
