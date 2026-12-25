/**
 * Produit alimentaire : le prix final est réduit quand la date de péremption approche.
 */
// CONSIGNE (ch. 4, jour 5) : classe fille de Produit (extends, super(...), @Override).
// CONSIGNE (ch. 6, jour 7) : implémente aussi l'interface Imprimable.
public class ProduitAlimentaire extends Produit implements Imprimable {

    // CONSIGNE (ch. 3) : constantes de classe de la règle de remise.
    private static final int SEUIL = 3; // jours restants à partir desquels la remise s'applique
    private static final double REMISE = 0.30; // 30 %

    private int joursRestant; // jours avant la péremption du produit

    public ProduitAlimentaire(String reference, String nom, String categorie, int stock,
                              double prix, int joursRestant) {
        super(reference, nom, categorie, stock, prix);
        setJoursRestant(joursRestant);
    }

    public int getJoursRestant() {
        return joursRestant;
    }

    // final : appelé par le constructeur (ch. 4, section 4.4.3).
    // Une valeur négative lance une exception, comme les autres setters : sinon le produit
    // resterait à 0 jour et serait traité comme périmé sans que l'appelant le sache.
    public final void setJoursRestant(int joursRestant) {
        if (joursRestant >= 0) {
            this.joursRestant = joursRestant;
        } else {
            throw new IllegalArgumentException("Jours restants invalides : " + joursRestant + " (doit être >= 0)");
        }
    }

    // Règle propre à l'alimentaire : la remise s'applique si le nombre de jours
    // restants est inférieur ou égal au seuil (3 jours inclus).
    @Override
    public double calculerPrixFinal() {
        if (joursRestant <= SEUIL) {
            return getPrix() * (1 - REMISE);
        }
        return getPrix();
    }

    // Un produit est périmé quand il ne lui reste plus aucun jour.
    public boolean estPerime() {
        return joursRestant == 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + joursRestant + " jour(s) restant(s)"
                + " | prix final : " + calculerPrixFinal();
    }

    // Imprimable : on réutilise toString().
    @Override
    public String versTexte() {
        return "Produit alimentaire : " + toString();
    }
}
