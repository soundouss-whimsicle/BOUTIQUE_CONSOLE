package app;

import exception.ProduitIntrouvableException;
import exception.QuantiteInvalideException;
import exception.StockInsuffisantException;
import java.util.ArrayList;
import modele.Client;
import modele.Commande;
import modele.LignePanier;
import modele.Panier;
import modele.Produit;
import modele.ProduitAlimentaire;
import modele.ProduitElectronique;
import modele.Vetement;
import service.Boutique;

// Lance une démonstration de la boutique en ligne.
public class Main {
    public static void main(String[] args) {
        Boutique boutique = new Boutique("Ma Boutique");
        boutique.ajouterProduit(new ProduitAlimentaire("A1", "Lait", "Alimentaire", 20, 8, 2));
        boutique.ajouterProduit(new ProduitAlimentaire("A2", "Yaourt", "Alimentaire", 10, 3, 0));
        boutique.ajouterProduit(new ProduitElectronique("E1", "Casque", "Audio", 5, 250, 12));
        boutique.ajouterProduit(new Vetement("V1", "Pull", "Vetement", 2, 200, "M", true));

        System.out.println("--- Catalogue (prix croissant) ---");
        for (Produit p : boutique.getProduitsTries()) {
            System.out.println(p);
            System.out.println("    TTC : " + String.format("%.2f", p.getPrixTTC()) + " MAD");
        }

        System.out.println("--- Catalogue (par nom) ---");
        for (Produit p : boutique.getProduitsTriesParNom()) {
            System.out.println(p.getNom());
        }

        System.out.println("--- Etiquettes alimentaires ---");
        for (Produit p : boutique.getProduitsTries()) {
            // seuls les produits alimentaires ont une etiquette a imprimer
            if (p instanceof ProduitAlimentaire) {
                ProduitAlimentaire alimentaire = (ProduitAlimentaire) p;
                alimentaire.imprimer();
            }
        }
        System.out.println("Perimes supprimes : " + boutique.supprimerPerimes());

        System.out.println("--- Clients ---");
        Client c1 = new Client("Amine", "Karim", "amine@gmail.com");
        Client c2 = new Client("Sara", "Ali", "sara@gmail.com");
        boutique.inscrireClient(c1);
        boutique.inscrireClient(c2);
        System.out.println("Deuxieme inscription de c1 : " + boutique.inscrireClient(c1));
        System.out.println("Clients inscrits : " + boutique.getNombreClients());

        System.out.println("--- Commandes ---");
        ArrayList<Panier> paniers = new ArrayList<>();
        Panier panierSara = new Panier();
        Panier panierAmine = new Panier();
        paniers.add(panierSara);
        paniers.add(panierAmine);

        try {
            panierSara.ajouter(new LignePanier(boutique.chercherProduit("A1"), 3));
            panierSara.ajouter(new LignePanier(boutique.chercherProduit("E1"), 1));
        } catch (ProduitIntrouvableException | StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }
        validerPanier(c2, paniers.get(0));
        // panier vide : la commande doit etre refusee
        validerPanier(c1, paniers.get(1));

        System.out.println("--- Cas d'erreur ---");
        try {
            boutique.chercherProduit("Z9");
        } catch (ProduitIntrouvableException e) {
            System.out.println(e.getMessage());
        }
        try {
            panierAmine.ajouter(new LignePanier(boutique.chercherProduit("V1"), 10));
        } catch (ProduitIntrouvableException | StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }
        try {
            panierAmine.ajouter(new LignePanier(boutique.chercherProduit("V1"), 0));
        } catch (ProduitIntrouvableException | StockInsuffisantException | QuantiteInvalideException e) {
            System.out.println(e.getMessage());
        }
    }

    // on verifie tout le stock avant de modifier quoi que ce soit
    public static void validerPanier(Client client, Panier panier) {
        try {
            if (panier == null) {
                throw new IllegalArgumentException("Le panier ne peut pas être null.");
            }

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
                ligne.getProduit().retirerStock(ligne.getQuantite());
            }

            System.out.println(commande);
            while (panier.getNbLignes() > 0) {
                panier.retirer(panier.getLigne(0));
            }
        } catch (StockInsuffisantException | IllegalArgumentException e) {
            System.out.println("Commande refusée : " + e.getMessage());
        } finally {
            System.out.println("Fin de la validation");
        }
    }
}
