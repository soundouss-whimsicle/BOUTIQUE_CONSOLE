package modele;

public class ProduitAlimentaire extends Produit implements Imprimable {
    // remise de 30 % quand il reste 3 jours ou moins
    private static final int SEUIL = 3;
    private static final double REMISE = 0.30;

    private int joursRestant;

    public ProduitAlimentaire(String reference, String nom, String categorie, int stock,
                              double prix, int joursRestant) {
        super(reference, nom, categorie, stock, prix);
        setJoursRestant(joursRestant);
    }

    public int getJoursRestant() {
        return joursRestant;
    }

    public final void setJoursRestant(int joursRestant) {
        if (joursRestant >= 0) {
            this.joursRestant = joursRestant;
        } else {
            throw new IllegalArgumentException("Jours restants invalides : " + joursRestant + " (doit être >= 0)");
        }
    }

    @Override
    public double calculerPrixFinal() {
        if (joursRestant <= SEUIL) {
            return getPrix() * (1 - REMISE);
        }
        return getPrix();
    }

    public boolean estPerime() {
        return joursRestant == 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + joursRestant + " jour(s) restant(s)"
                + " | prix final : " + String.format("%.2f", calculerPrixFinal());
    }

    @Override
    public String versTexte() {
        return "Produit alimentaire : " + toString();
    }
}
