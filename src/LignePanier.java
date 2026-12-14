public class LignePanier {

    private Produit produit;
    private int quantite;

    // Constructeur
    public LignePanier(Produit produit, int quantite) {

        if (produit == null) {
            throw new IllegalArgumentException("Le produit ne peut pas être null.");
        }

        this.produit = produit;
        setQuantite(quantite);
    }

    // Modifie la quantité
    public void setQuantite(int quantite) {
        if (quantite < 1) {
            throw new QuantiteInvalideException(
                    "La quantité doit être supérieure ou égale à 1."
            );
        }

        this.quantite = quantite;
    }

    public Produit getProduit() {
        return produit;
    }

    public int getQuantite() {
        return quantite;
    }

    // Calcule le prix total de cette ligne
    public double getSousTotal() {
        return produit.getPrix() * quantite;
    }

    @Override
    public String toString() {
        return "LignePanier {" +
                "produit=" + produit.getNom() +
                ", quantite=" + quantite +
                ", sousTotal=" + getSousTotal() +
                '}';
    }
}