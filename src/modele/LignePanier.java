package modele;

import exception.QuantiteInvalideException;

// Représente un produit avec sa quantité dans un panier.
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

    // pas de public : la quantite se modifie via le panier, qui verifie le stock
    final void setQuantite(int quantite) {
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

    // prix final (remise comprise), pas le prix de base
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
