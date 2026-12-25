import java.util.ArrayList;

public class Panier {

    // CONSIGNE (ch. 8) : ArrayList des lignes du panier.
    private final ArrayList<LignePanier> lignes;

    // Constructeur : crée un panier vide
    public Panier() {
        lignes = new ArrayList<>();
    }

    public Panier(Panier autre) {
        if (autre == null) {
            throw new IllegalArgumentException("Le panier à copier ne peut pas être null.");
        }
        lignes = new ArrayList<>();
        for (int i = 0; i < autre.lignes.size(); i++) {
            LignePanier ligne = autre.lignes.get(i);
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

        LignePanier existante = chercherLigne(nouvelleLigne.getProduit());
        if (existante != null) {
            int stock = existante.getProduit().getStock();
            int disponible = stock - existante.getQuantite();
            if (disponible < 0) {
                disponible = 0;
            }
            if (nouvelleLigne.getQuantite() > disponible) {
                throw new StockInsuffisantException(existante.getProduit().getNom(),
                        nouvelleLigne.getQuantite(), disponible);
            }
            existante.setQuantite(existante.getQuantite() + nouvelleLigne.getQuantite());
            return;
        }

        // Ajouter le produit s'il n'existe pas encore
        if (nouvelleLigne.getQuantite()
                <= nouvelleLigne.getProduit().getStock()) {

            lignes.add(new LignePanier(
                    nouvelleLigne.getProduit(), nouvelleLigne.getQuantite()));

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

        LignePanier existante = chercherLigne(ligne.getProduit());
        if (existante != null) {
            lignes.remove(existante);
        }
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

        LignePanier existante = chercherLigne(ligne.getProduit());
        if (existante == null) {
            throw new IllegalArgumentException("La ligne n'appartient pas au panier.");
        }

        int stock = existante.getProduit().getStock();
        int disponible = stock - existante.getQuantite();
        if (disponible < 0) {
            disponible = 0;
        }
        if (quantite > disponible) {
            throw new StockInsuffisantException(existante.getProduit().getNom(),
                    quantite, disponible);
        }
        existante.setQuantite(existante.getQuantite() + quantite);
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

        LignePanier existante = chercherLigne(ligne.getProduit());
        if (existante == null) {
            throw new IllegalArgumentException("La ligne n'appartient pas au panier.");
        }

        int nouvelleQuantite = existante.getQuantite() - quantite;

        if (nouvelleQuantite > 0) {
            existante.setQuantite(nouvelleQuantite);
        } else if (nouvelleQuantite == 0) {
            lignes.remove(existante);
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
        LignePanier ligne = lignes.get(i);
        return new LignePanier(ligne.getProduit(), ligne.getQuantite());
    }

    private LignePanier chercherLigne(Produit produit) {
        for (int i = 0; i < lignes.size(); i++) {
            LignePanier ligne = lignes.get(i);
            if (ligne.getProduit().equals(produit)) {
                return ligne;
            }
        }
        return null;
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