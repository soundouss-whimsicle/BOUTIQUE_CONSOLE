/**
 * Vêtement : un produit qui a une taille et qui peut être mis en solde.
 */
// CONSIGNE (ch. 4, jour 6) : classe fille de Produit (extends, super(...), @Override).
public class Vetement extends Produit {

    // CONSIGNE (ch. 3) : constante partagée par tous les vêtements -> static final.
    private static final double TAUX_SOLDES = 0.20; // 20 %

    // final sans static : chaque vêtement a sa propre taille, fixée à la création (pas de setter).
    private final String taille;
    private boolean enSolde;

    public Vetement(String reference, String nom, String categorie, int stock, double prix,
                    String taille, boolean enSolde) {
        super(reference, nom, categorie, stock, prix);
        // La validation se fait ici (pas de setter) : si la taille est invalide,
        // l'exception interrompt la construction et l'objet n'est jamais créé.
        if (taille == null || taille.isEmpty()) {
            throw new IllegalArgumentException("Taille invalide : valeur vide ou nulle");
        }
        this.taille = taille;
        setEnSolde(enSolde);
    }

    // CONSIGNE (ch. 2) : constructeur de copie, il s'appuie sur celui de Produit.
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

    // final : appelé par le constructeur (ch. 4, section 4.4.3).
    public final void setEnSolde(boolean enSolde) {
        this.enSolde = enSolde;
    }

    // Règle propre aux vêtements : remise de soldes quand le vêtement est en solde.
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
