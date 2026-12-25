import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Client c1 = new Client("Amine", "Karim", "amine@gmail.com");
        Client c2 = new Client("Sara", "Ali", "sara@gmail.com");

        Boutique boutique = new Boutique("Ma Boutique");
        int clientsUniques = 0;
        if (boutique.ajouterClient(c1)) {
            clientsUniques++;
        }
        if (boutique.ajouterClient(c2)) {
            clientsUniques++;
        }

        System.out.println(c1);
        System.out.println(c2);
        System.out.println("Nombre de clients : " + Client.getCompteurClients());
        System.out.println("Clients uniques : " + clientsUniques);

        boutique.ajouterProduit(
                new ProduitAlimentaire("A1", "Lait", "Alimentaire", 20, 8, 2));
        boutique.ajouterProduit(
                new ProduitElectronique("E1", "Casque", "Audio", 5, 250, 12));
        boutique.ajouterProduit(
                new Vetement("V1", "Pull", "Vetement", 2, 200, "M", true));

        Panier panier = new Panier();
        ArrayList<Panier> paniers = new ArrayList<>();
        paniers.add(panier);

        try {
            panier.ajouter(new LignePanier(boutique.chercherProduit("A1"), 3));
            panier.ajouter(new LignePanier(boutique.chercherProduit("E1"), 1));
            for (int i = 0; i < paniers.size(); i++) {
                validerPanier(c2, paniers.get(i));
            }
        } catch (ProduitIntrouvableException | StockInsuffisantException e) {
            System.out.println(e.getMessage());
        }

        try {
            boutique.chercherProduit("Z9");
        } catch (ProduitIntrouvableException e) {
            System.out.println(e.getMessage());
        }

        validerPanier(c1, panier);
    }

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

            Panier panierCommande = new Panier();
            for (int i = 0; i < panier.getNbLignes(); i++) {
                LignePanier ligne = panier.getLigne(i);
                panierCommande.ajouter(
                        new LignePanier(ligne.getProduit(), ligne.getQuantite()));
            }
            Commande commande = new Commande(client, panierCommande);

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
