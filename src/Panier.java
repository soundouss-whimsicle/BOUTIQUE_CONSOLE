import java.util.ArrayList;

public class Panier {

    // CONSIGNE (ch. 8) : ArrayList des lignes du panier.
    private ArrayList<LignePanier> lignes;

    // Constructeur : crée un panier vide
    public Panier() {
        lignes = new ArrayList<>();
    }

    public Panier(Panier autre) {
        lignes = new ArrayList<>();
        for (int i = 0; i < autre.getNbLignes(); i++) {
            LignePanier ligne = autre.getLigne(i);
            lignes.add(new LignePanier(ligne.getProduit(), ligne.getQuantite()));
        }
    }

    // Ajouter un produit au panier.
    // CONSIGNE (ch. 7) : StockInsuffisantException est vérifiée, donc déclarée par throws.
    public void ajouter(LignePanier nouvelleLigne) throws StockInsuffisantException {

        if (nouvelleLigne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }

        if (nouvelleLigne.getQuantite() < 1) {
            throw new QuantiteInvalideException(
                    "La quantité doit être supérieure ou égale à 1."
            );
        }

        // Vérifier si le produit existe déjà dans le panier
        for (int i = 0; i < lignes.size(); i++) {

            LignePanier existante = lignes.get(i);

            if (existante.getProduit().equals(nouvelleLigne.getProduit())) {

                int nouvelleQuantite = existante.getQuantite()
                        + nouvelleLigne.getQuantite();

                if (nouvelleQuantite <= existante.getProduit().getStock()) {
                    existante.setQuantite(nouvelleQuantite);
                } else {
                    throw new StockInsuffisantException(existante.getProduit().getNom(),
                            nouvelleQuantite, existante.getProduit().getStock());
                }

                return;
            }
        }

        // Ajouter le produit s'il n'existe pas encore
        if (nouvelleLigne.getQuantite()
                <= nouvelleLigne.getProduit().getStock()) {

            lignes.add(nouvelleLigne);

        } else {
            throw new StockInsuffisantException(nouvelleLigne.getProduit().getNom(),
                    nouvelleLigne.getQuantite(), nouvelleLigne.getProduit().getStock());
        }
    }

    // Supprimer une ligne du panier
    public void retirer(LignePanier ligne) {

        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }

        lignes.remove(ligne);
    }

    // Augmenter la quantité d'un produit
    public void ajouterQuantite(LignePanier ligne, int quantite) throws StockInsuffisantException {

        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }

        if (quantite < 1) {
            throw new QuantiteInvalideException(
                    "La quantité doit être supérieure ou égale à 1."
            );
        }

        int nouvelleQuantite = ligne.getQuantite() + quantite;

        if (nouvelleQuantite <= ligne.getProduit().getStock()) {
            ligne.setQuantite(nouvelleQuantite);
        } else {
            throw new StockInsuffisantException(ligne.getProduit().getNom(),
                    nouvelleQuantite, ligne.getProduit().getStock());
        }
    }

    // Diminuer la quantité d'un produit
    public void retirerQuantite(LignePanier ligne, int quantite) {

        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }

        if (quantite < 1) {
            throw new QuantiteInvalideException(
                    "La quantité doit être supérieure ou égale à 1."
            );
        }

        int nouvelleQuantite = ligne.getQuantite() - quantite;

        if (nouvelleQuantite > 0) {
            ligne.setQuantite(nouvelleQuantite);
        } else if (nouvelleQuantite == 0) {
            lignes.remove(ligne);
        } else {
            throw new QuantiteInvalideException(
                    "La quantité à retirer est trop élevée."
            );
        }
    }

    // Calculer le total du panier
    public double calculerTotal() {

        double total = 0;

        for (int i = 0; i < lignes.size(); i++) {
            total += lignes.get(i).getSousTotal();
        }

        return total;
    }

    // Vérifier si le panier est vide
    public boolean estVide() {
        return lignes.isEmpty();
    }

    // Retourner le nombre de lignes
    public int getNbLignes() {
        return lignes.size();
    }

    // Récupérer une ligne selon sa position
    public LignePanier getLigne(int i) {
        return lignes.get(i);
    }

    // Afficher le contenu du panier
    @Override
    public String toString() {
        return "Panier {" +
                "lignes=" + lignes +
                ", total=" + calculerTotal() +
                '}';
    }
}