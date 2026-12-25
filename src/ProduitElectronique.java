/**
 * Produit électronique : le prix final est majoré selon la durée de garantie.
 */
// CONSIGNE (ch. 4, jour 6) : classe fille de Produit (extends, super(...), @Override).
public class ProduitElectronique extends Produit {

    // CONSIGNE (ch. 3) : constante partagée par tous les produits électroniques -> static final.
    private static final double TAUX_GARANTIE_ANNUEL = 0.05; // 5 % par an de garantie

    // final sans static : la garantie est propre à chaque produit et fixée à la vente.
    private final int garantieMois;

    public ProduitElectronique(String reference, String nom, String categorie, int stock,
                               double prix, int garantieMois) {
        super(reference, nom, categorie, stock, prix);
        // Pas de setter : la validation se fait ici. Une garantie négative lance une
        // exception et l'objet n'est jamais créé (invariant : garantieMois >= 0).
        if (garantieMois < 0) {
            throw new IllegalArgumentException("Garantie invalide : " + garantieMois + " (doit être >= 0)");
        }
        this.garantieMois = garantieMois;
    }

    public int getGarantieMois() {
        return garantieMois;
    }

    // Règle propre à l'électronique : majoration de 5 % par année de garantie.
    // 12.0 : la division se fait en double (avec 12, la division entière donnerait un résultat faux).
    @Override
    public double calculerPrixFinal() {
        return getPrix() * (1 + TAUX_GARANTIE_ANNUEL * garantieMois / 12.0);
    }

    @Override
    public String toString() {
        return super.toString() + " | garantie : " + garantieMois
                + " mois | prix final : " + calculerPrixFinal();
    }
}
