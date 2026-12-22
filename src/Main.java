import java.util.ArrayList;

// Lance la démonstration de la boutique.
public class Main {

    public static void main(String[] args) {
        Client amine = new Client("Amine", "Karim", "amine@gmail.com");
        Client sara = new Client("Sara", "Ali", "sara@gmail.com");

        Boutique boutique = new Boutique("Ma Boutique");
        boutique.ajouterClient(amine);
        boutique.ajouterClient(sara);
        // même e-mail : le HashSet le refuse
        boutique.ajouterClient(new Client("Sara", "Ali", "sara@gmail.com"));
        System.out.println("Clients inscrits : " + boutique.getNombreClients());
        boutique.ajouterProduit("A1", new ProduitAlimentaire("Lait", "Alimentaire", 20, 8, 2));
        boutique.ajouterProduit("E1", new ProduitElectronique("Casque", "Audio", 5, 250, 12));
        boutique.ajouterProduit("V1", new Vetement("Pull", "Vetement", 2, 200, "M", true));

        Panier panier = new Panier();
        ArrayList<Panier> paniers = new ArrayList<>();
        paniers.add(panier);

        try {
            panier.ajouter(new LignePanier(boutique.chercherProduit("A1"), 3));
            panier.ajouter(new LignePanier(boutique.chercherProduit("E1")));

            // imprimer() n'existe que pour l'alimentaire, d'où le downcast
            for (int i = 0; i < panier.getNbLignes(); i++) {
                Produit produit = panier.getLigne(i).getProduit();
                if (produit instanceof ProduitAlimentaire) {
                    ProduitAlimentaire alimentaire = (ProduitAlimentaire) produit;
                    alimentaire.imprimer();
                }
            }

            validerPanier(sara, panier);

            // erreur voulue : il reste seulement 2 pulls
            panier.ajouter(new LignePanier(boutique.chercherProduit("V1"), 10));
        } catch (ProduitIntrouvableException | StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }

        // erreur voulue : référence inconnue
        try {
            boutique.chercherProduit("Z9");
        } catch (ProduitIntrouvableException e) {
            System.out.println(e.getMessage());
        }

        // erreur voulue : le panier est vide
        validerPanier(amine, panier);
    }

    // crée la commande, met le stock à jour puis vide le panier
    public static void validerPanier(Client client, Panier panier) {
        try {
            // le stock a pu changer depuis l'ajout au panier
            for (int i = 0; i < panier.getNbLignes(); i++) {
                LignePanier ligne = panier.getLigne(i);
                if (ligne.getQuantite() > ligne.getProduit().getStock()) {
                    throw new StockInsuffisantException(ligne.getProduit().getNom(),
                            ligne.getQuantite(), ligne.getProduit().getStock());
                }
            }
            Commande commande = new Commande(client, panier);
            for (int i = 0; i < panier.getNbLignes(); i++) {
                LignePanier ligne = panier.getLigne(i);
                Produit produit = ligne.getProduit();
                produit.retirerStock(ligne.getQuantite());
            }
            System.out.println(commande);
            panier.vider();
        } catch (StockInsuffisantException | IllegalArgumentException e) {
            System.out.println("Commande refusée : " + e.getMessage());
        } finally {
            System.out.println("Fin de la validation");
        }
    }
}
