package exception;

// Signale une quantité de produit invalide.
public class QuantiteInvalideException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public QuantiteInvalideException(String message) {
        super(message);
    }
}
