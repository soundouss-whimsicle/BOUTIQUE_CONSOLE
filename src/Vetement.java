public class Vetement extends Produit {
    private static final double TAUX_SOLDES = 0.20; // 20 %

    // final : la taille est fixee a la creation, pas de setter
    private final String taille;
    private boolean enSolde;
    //private final VS private static final
    //private final: chaque objet vetement a une taille
    //private static final: tout les vetement peuvent avoir un taux de soldes, donc c'est partagé par tous

    public Vetement(String nom, String categorie, int stock, double prix,
                    String taille, boolean enSolde) {
        super(nom, categorie, stock, prix);
        // Validation dans le constructeur (pas de setter) : si la taille
        // est invalide, l'objet n'est jamais cree.
        if (taille == null || taille.isEmpty()) {
            throw new IllegalArgumentException(
                    "Taille invalide : valeur vide ou nulle");
        }
        this.taille = taille;
        setEnSolde(enSolde);
    }

    public String getTaille() {
        return taille;
    }

    public boolean isEnSolde() {
        return enSolde;
    }

    // final : appele par le constructeur (chapitre 4, section 4.4.3)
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
                + " | prix final : " + calculerPrixFinal();
    }
}