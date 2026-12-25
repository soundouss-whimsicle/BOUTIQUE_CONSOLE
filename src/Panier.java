import java.util.ArrayList;

// Contient les lignes choisies avant l'achat.
public class Panier {

    private final ArrayList<LignePanier> lignes = new ArrayList<>();

    public Panier() {
    }

    // copie ligne par ligne pour avoir deux paniers indépendants
    public Panier(Panier autre) {
        for (LignePanier ligne : autre.lignes) {
            lignes.add(new LignePanier(ligne));
        }
    }

    public void ajouter(LignePanier nouvelle) throws StockInsuffisantException {
        if (nouvelle == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }
        // produit déjà présent : on augmente sa quantité
        for (LignePanier ligne : lignes) {
            if (ligne.getProduit().equals(nouvelle.getProduit())) {
                ajouterQuantite(ligne, nouvelle.getQuantite());
                return;
            }
        }
        verifierStock(nouvelle.getProduit(), nouvelle.getQuantite());
        lignes.add(new LignePanier(nouvelle));
    }

    // retire la ligne qui contient le même produit
    public void retirer(LignePanier aRetirer) {
        if (aRetirer == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }
        for (int i = 0; i < lignes.size(); i++) {
            if (lignes.get(i).getProduit().equals(aRetirer.getProduit())) {
                lignes.remove(i);
                return;
            }
        }
    }

    public void ajouterQuantite(LignePanier ligne, int quantite)
            throws StockInsuffisantException {
        verifierQuantite(ligne, quantite);
        LignePanier ligneDuPanier = trouverLigne(ligne);
        if (ligneDuPanier == null) {
            throw new IllegalArgumentException("La ligne ne fait pas partie du panier.");
        }
        long totalLong = (long) ligneDuPanier.getQuantite() + quantite;
        if (totalLong > Integer.MAX_VALUE) {
            throw new QuantiteInvalideException("La quantité est trop grande.");
        }
        int total = (int) totalLong;
        verifierStock(ligneDuPanier.getProduit(), total);
        ligneDuPanier.setQuantite(total);
    }

    public void retirerQuantite(LignePanier ligne, int quantite) {
        verifierQuantite(ligne, quantite);
        LignePanier ligneDuPanier = trouverLigne(ligne);
        if (ligneDuPanier == null) {
            throw new IllegalArgumentException("La ligne ne fait pas partie du panier.");
        }
        int reste = ligneDuPanier.getQuantite() - quantite;
        if (reste < 0) {
            throw new QuantiteInvalideException("La quantité à retirer est trop élevée.");
        }
        if (reste == 0) {
            retirer(ligneDuPanier);
        } else {
            ligneDuPanier.setQuantite(reste);
        }
    }

    private LignePanier trouverLigne(LignePanier ligne) {
        for (LignePanier ligneDuPanier : lignes) {
            if (ligneDuPanier.getProduit().equals(ligne.getProduit())) {
                return ligneDuPanier;
            }
        }
        return null;
    }

    // évite de répéter les mêmes tests
    private void verifierQuantite(LignePanier ligne, int quantite) {
        if (ligne == null) {
            throw new IllegalArgumentException("La ligne ne peut pas être null.");
        }
        if (quantite < 1) {
            throw new QuantiteInvalideException("La quantité doit être au moins 1.");
        }
    }

    private void verifierStock(Produit produit, int quantite)
            throws StockInsuffisantException {
        if (quantite > produit.getStock()) {
            throw new StockInsuffisantException(
                    produit.getNom(), quantite, produit.getStock());
        }
    }

    public double calculerTotal() {
        double total = 0;
        for (LignePanier ligne : lignes) {
            total += ligne.getSousTotal();
        }
        return total;
    }

    public boolean estVide() {
        return lignes.isEmpty();
    }

    public void vider() {
        lignes.clear();
    }

    public int getNbLignes() {
        return lignes.size();
    }

    public LignePanier getLigne(int i) {
        return lignes.get(i);
    }

    @Override
    public String toString() {
        String texte = "Panier :\n";
        for (LignePanier ligne : lignes) {
            texte += "  " + ligne + "\n";
        }
        return texte + "Total : " + String.format("%.2f", calculerTotal()) + " DH";
    }
}
