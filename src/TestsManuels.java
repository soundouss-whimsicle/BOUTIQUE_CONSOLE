// Vérifie le comportement des classes avec des cas simples.
public class TestsManuels {

    private static int total = 0;
    private static int reussis = 0;

    private static void verifier(String nom, boolean condition) {
        total++;
        if (condition) {
            reussis++;
            System.out.println("OK     " + nom);
        } else {
            System.out.println("ECHEC  " + nom);
        }
    }

    public static void main(String[] args) throws StockInsuffisantException {
        Client client = new Client("Sara", "Ali", "sara@gmail.com");
        Produit veste = new Vetement("Veste", "Vetement", 10, 250, "M", false);
        Panier panier = new Panier();

        verifier("un nouveau panier est vide", panier.estVide());

        panier.ajouter(new LignePanier(veste, 2));
        panier.ajouter(new LignePanier(veste, 3));
        verifier("même produit sur une seule ligne", panier.getNbLignes() == 1);
        verifier("quantités additionnées", panier.getLigne(0).getQuantite() == 5);
        verifier("total correct", panier.calculerTotal() == 1250);

        // cas limite : tout le stock
        panier.ajouterQuantite(panier.getLigne(0), 5);
        verifier("on peut prendre tout le stock", panier.getLigne(0).getQuantite() == 10);

        boolean refuse = false;
        try {
            panier.ajouterQuantite(panier.getLigne(0), 1);
        } catch (StockInsuffisantException e) {
            refuse = true;
        }
        verifier("une unité de trop refusée", refuse);

        refuse = false;
        try {
            new LignePanier(veste, 0);
        } catch (QuantiteInvalideException e) {
            refuse = true;
        }
        verifier("quantité 0 refusée", refuse);

        refuse = false;
        try {
            new Client("Sara", "Ali", "sara.gmail.com");
        } catch (IllegalArgumentException e) {
            refuse = true;
        }
        verifier("e-mail sans @ refusé", refuse);

        Commande commande = new Commande(client, panier);
        panier.vider();
        verifier("la commande garde son contenu", commande.getPanier().calculerTotal() == 2500);

        refuse = false;
        try {
            new Commande(client, panier);
        } catch (IllegalArgumentException e) {
            refuse = true;
        }
        verifier("panier vide refusé", refuse);

        Client autre = new Client("X", "Y", "sara@gmail.com");
        verifier("même e-mail, clients égaux", client.equals(autre));

        Panier p = new Panier();
        p.ajouter(new LignePanier(veste, 1));
        p.retirerQuantite(p.getLigne(0), 1);
        verifier("retirer la dernière unité vide le panier", p.estVide());

        Produit lait = new ProduitAlimentaire("Lait", "Alimentaire", 20, 10, 2);
        verifier("remise avant péremption",
                Math.abs(new LignePanier(lait, 2).getSousTotal() - 14) < 0.001);

        Boutique boutique = new Boutique("Test");
        boutique.ajouterClient(client);
        verifier("client en double refusé", !boutique.ajouterClient(autre));

        refuse = false;
        try {
            boutique.chercherProduit("Z9");
        } catch (ProduitIntrouvableException e) {
            refuse = true;
        }
        verifier("référence inconnue refusée", refuse);

        System.out.println(reussis + " / " + total + " tests réussis");
    }
}
