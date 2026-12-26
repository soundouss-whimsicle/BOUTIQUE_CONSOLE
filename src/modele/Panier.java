package modele;

import exception.QuantiteInvalideException;
import exception.StockInsuffisantException;
import java.util.ArrayList;

// Regroupe les lignes choisies par un client.
public class Panier {
    private ArrayList<LignePanier> lignes;

    public Panier() {
        lignes = new ArrayList<>();
    }

    // copie profonde des lignes, les produits restent partages
    public Panier(Panier autre) {
        this();
        for (LignePanier l : autre.lignes) {
            lignes.add(new LignePanier(l.getProduit(), l.getQuantite()));
        }
    }

    public void ajouter(LignePanier nouvelleLigne) throws StockInsuffisantException {
        if (nouvelleLigne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }

        if (nouvelleLigne.getQuantite() < 1) {
            throw new QuantiteInvalideException(
                    "La quantité doit être supérieure ou égale à 1."
            );
        }

        // si le produit est deja dans le panier on cumule les quantites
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

        if (nouvelleLigne.getQuantite()
                <= nouvelleLigne.getProduit().getStock()) {
            lignes.add(nouvelleLigne);
        } else {
            throw new StockInsuffisantException(nouvelleLigne.getProduit().getNom(),
                    nouvelleLigne.getQuantite(), nouvelleLigne.getProduit().getStock());
        }
    }

    public void retirer(LignePanier ligne) {
        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }

        lignes.remove(ligne);
    }

    public void ajouterQuantite(LignePanier ligne, int quantite) throws StockInsuffisantException {
        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }
        if (!lignes.contains(ligne)) {
            throw new IllegalArgumentException("La ligne ne fait pas partie de ce panier.");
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

    public void retirerQuantite(LignePanier ligne, int quantite) {
        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }
        if (!lignes.contains(ligne)) {
            throw new IllegalArgumentException("La ligne ne fait pas partie de ce panier.");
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

    public double calculerTotal() {
        double total = 0;

        for (int i = 0; i < lignes.size(); i++) {
            total += lignes.get(i).getSousTotal();
        }

        return total;
    }

    public boolean estVide() {
        return lignes.isEmpty();
    }

    public int getNbLignes() {
        return lignes.size();
    }

    public LignePanier getLigne(int i) {
        return lignes.get(i);
    }

    @Override
    public String toString() {
        return "Panier {" +
                "lignes=" + lignes +
                ", total=" + calculerTotal() +
                '}';
    }
}
