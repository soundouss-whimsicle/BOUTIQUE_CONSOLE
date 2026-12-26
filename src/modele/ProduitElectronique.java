package modele;

public class ProduitElectronique extends Produit {
    // +5 % par annee de garantie
    private static final double TAUX_GARANTIE_ANNUEL = 0.05;

    private final int garantieMois;

    public ProduitElectronique(String reference, String nom, String categorie, int stock,
                               double prix, int garantieMois) {
        super(reference, nom, categorie, stock, prix);

        if (garantieMois < 0) {
            throw new IllegalArgumentException("Garantie invalide : " + garantieMois + " (doit être >= 0)");
        }
        this.garantieMois = garantieMois;
    }

    public int getGarantieMois() {
        return garantieMois;
    }

    @Override
    public double calculerPrixFinal() {
        // 12.0 pour eviter la division entiere
        return getPrix() * (1 + TAUX_GARANTIE_ANNUEL * garantieMois / 12.0);
    }

    @Override
    public String toString() {
        return super.toString() + " | garantie : " + garantieMois
                + " mois | prix final : " + String.format("%.2f", calculerPrixFinal());
    }
}
