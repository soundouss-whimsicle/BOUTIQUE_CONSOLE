/**
 * Une ligne du panier : un produit et la quantité demandée.
 */
public class LignePanier {

    private final Produit produit;
    private int quantite;

    public LignePanier(Produit produit, int quantite) {
        if (produit == null) {
            throw new IllegalArgumentException("Le produit ne peut pas être null.");
        }
        this.produit = produit;
        setQuantite(quantite);
    }

    // CONSIGNE (ch. 7) : exception non vérifiée (QuantiteInvalideException) pour une quantité < 1.
    public final void setQuantite(int quantite) {
        if (quantite < 1) {
            throw new QuantiteInvalideException("La quantité doit être supérieure ou égale à 1.");
        }
        this.quantite = quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public int getQuantite() {
        return quantite;
    }

    // Le sous-total utilise le prix FINAL (remise ou majoration comprises) et non le prix de base.
    // CONSIGNE (ch. 5) : appel polymorphe, la bonne version de calculerPrixFinal() est choisie à l'exécution.
    public double getSousTotal() {
        return produit.calculerPrixFinal() * quantite;
    }

    @Override
    public String toString() {
        return "LignePanier {produit=" + produit.getNom()
                + ", quantite=" + quantite
                + ", sousTotal=" + getSousTotal() + "}";
    }
}
