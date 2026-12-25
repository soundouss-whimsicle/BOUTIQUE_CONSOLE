// Représente un produit avec sa quantité.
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

    // une seule unité par défaut
    public LignePanier(Produit produit) {
        this(produit, 1);
    }

    public LignePanier(LignePanier autre) {
        this(autre.produit, autre.quantite);
    }

    public final void setQuantite(int quantite) {
        if (quantite < 1) {
            throw new QuantiteInvalideException("La quantité doit être au moins 1.");
        }
        this.quantite = quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public int getQuantite() {
        return quantite;
    }

    // chaque type de produit calcule son propre prix
    public double getSousTotal() {
        return produit.calculerPrixFinal() * quantite;
    }

    @Override
    public String toString() {
        return quantite + " x " + produit.getNom() + " = "
                + String.format("%.2f", getSousTotal()) + " DH";
    }
}
