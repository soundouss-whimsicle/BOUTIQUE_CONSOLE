import java.util.HashMap;

public class Boutique {
    private final String nom;
    private final HashMap<String, Produit> catalogue = new HashMap<>();

    public Boutique(String nom) {
        this.nom = nom;
    }

    public void ajouterProduit(String cle, Produit produit) {
        if (cle == null || cle.isEmpty() || produit == null) {
            throw new IllegalArgumentException("Produit ou cle invalide");
        }
        if (catalogue.containsKey(cle)) {
            throw new IllegalArgumentException("Cle deja presente : " + cle);
        }
        catalogue.put(cle, produit);
    }

    public Produit chercherProduit(String cle) throws ProduitIntrouvableException {
        Produit p = catalogue.get(cle);
        if (p == null) {
            throw new ProduitIntrouvableException(cle);
        }
        return p;
    }
}