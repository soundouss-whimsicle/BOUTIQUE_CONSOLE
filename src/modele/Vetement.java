package modele;

public class Vetement extends Produit {
    private static final double TAUX_SOLDES = 0.20;

    // la taille ne change pas apres la creation
    private final String taille;
    private boolean enSolde;

    public Vetement(String reference, String nom, String categorie, int stock, double prix,
                    String taille, boolean enSolde) {
        super(reference, nom, categorie, stock, prix);

        if (taille == null || taille.isEmpty()) {
            throw new IllegalArgumentException("Taille invalide : valeur vide ou nulle");
        }
        this.taille = taille;
        setEnSolde(enSolde);
    }

    public Vetement(Vetement autre) {
        super(autre);
        this.taille = autre.taille;
        setEnSolde(autre.enSolde);
    }

    public String getTaille() {
        return taille;
    }

    public boolean isEnSolde() {
        return enSolde;
    }

    public final void setEnSolde(boolean enSolde) {
        this.enSolde = enSolde;
    }

    @Override
    public double calculerPrixFinal() {
        if (enSolde) {
            return getPrix() * (1 - TAUX_SOLDES);
        }
        return getPrix();
    }

    @Override
    public String toString() {
        return super.toString() + " | taille : " + taille
                + " | " + (enSolde ? "en solde" : "prix normal")
                + " | prix final : " + String.format("%.2f", calculerPrixFinal());
    }
}
