public class ProduitElectronique extends Produit {
    private static final double TAUX_GARANTIE_ANNUEL = 0.05; // 5 % par an

    // final : la garantie est fixee a la vente et ne change plus.
    // Elle ne peut etre affectee qu'une seule fois, dans le constructeur.
    private final int garantieMois;
    //pas de static car chaque produit a sa propre garantie

    public ProduitElectronique(String reference,String nom, String categorie, int stock, double prix, int garantieMois) {
        super(reference, nom, categorie, stock, prix);
        // Pas de setter : la validation se fait ici. Si la valeur est
        // invalide, l'exception interrompt la construction et l'objet
        // n'est jamais cree (invariant : garantieMois >= 0).
        if (garantieMois < 0) {
            throw new IllegalArgumentException("Garantie invalide : " + garantieMois + " (doit etre >= 0)");
        }
        this.garantieMois = garantieMois;
    }

    public int getGarantieMois() {
        return garantieMois;
    }

    @Override
    public double calculerPrixFinal() {
        // 12.0 : division en double, jamais en entier por avoir un res double
        return getPrix() * (1 + TAUX_GARANTIE_ANNUEL * garantieMois / 12.0);
    }

    @Override
    public String toString() {
        return super.toString() + " | garantie : " + garantieMois + " mois | prix final : " + calculerPrixFinal();
    }
}