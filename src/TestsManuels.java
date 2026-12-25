import java.util.ArrayList;
import java.util.HashSet;

/**
 * Tests manuels du projet (chapitre 10, étape 14).
 * Chaque contrôle affiche OK ou ECHEC. Chaque méthode de test reconstruit ses propres données :
 * un test ne dépend jamais d'un autre. Les exceptions se testent avec un indicateur booléen
 * qui passe à true si, et seulement si, l'exception attendue a été levée.
 *
 * Les tests sont regroupés par consigne du projet (jours 1 à 10).
 */
public class TestsManuels {

    private static int total = 0;
    private static int reussis = 0;

    // Un contrôle = une propriété, avec un nom qui dit ce qui est vérifié.
    private static void verifier(String nom, boolean condition) {
        total++;
        if (condition) {
            reussis++;
            System.out.println("OK     " + nom);
        } else {
            System.out.println("ECHEC  " + nom);
        }
    }

    // Comparaison de deux double avec une tolérance (les double ne sont pas exacts).
    private static boolean proche(double a, double b) {
        return Math.abs(a - b) < 1e-9;
    }

    private static void titre(String texte) {
        System.out.println();
        System.out.println("--- " + texte + " ---");
    }

    // ------------------------------------------------------------------
    // Jours 5 à 6 : hiérarchie de produits, prix finals, setters final
    // ------------------------------------------------------------------
    private static void testPrixFinal() {
        // CONSIGNE (ch. 4 et 5) : chaque classe fille redéfinit calculerPrixFinal().
        ProduitAlimentaire frais = new ProduitAlimentaire("A1", "Lait", "Laitier", 10, 10, 10);
        ProduitAlimentaire limite = new ProduitAlimentaire("A2", "Yaourt", "Laitier", 10, 10, 3);
        ProduitAlimentaire dernier = new ProduitAlimentaire("A3", "Pain", "Boulangerie", 10, 10, 0);
        verifier("alimentaire à 10 jours : prix de base", proche(frais.calculerPrixFinal(), 10.0));
        verifier("alimentaire à 3 jours (seuil inclus) : remise de 30 %", proche(limite.calculerPrixFinal(), 7.0));
        verifier("alimentaire à 0 jour : remise de 30 %", proche(dernier.calculerPrixFinal(), 7.0));

        ProduitElectronique tel24 = new ProduitElectronique("E1", "Téléphone", "Mobile", 5, 100, 24);
        ProduitElectronique tel0 = new ProduitElectronique("E2", "Câble", "Accessoire", 5, 100, 0);
        verifier("électronique, 24 mois de garantie : +10 %", proche(tel24.calculerPrixFinal(), 110.0));
        verifier("électronique, 0 mois de garantie : prix de base", proche(tel0.calculerPrixFinal(), 100.0));

        Vetement solde = new Vetement("V1", "Veste", "Mode", 5, 200, "M", true);
        Vetement normal = new Vetement("V2", "Jean", "Mode", 5, 200, "L", false);
        verifier("vêtement en solde : -20 %", proche(solde.calculerPrixFinal(), 160.0));
        verifier("vêtement hors solde : prix de base", proche(normal.calculerPrixFinal(), 200.0));
    }

    private static void testPolymorphisme() {
        // CONSIGNE (ch. 5) : un tableau de type Produit contient des objets de classes différentes.
        Produit[] produits = {
                new ProduitAlimentaire("A1", "Lait", "Laitier", 10, 10, 3),
                new ProduitElectronique("E1", "Téléphone", "Mobile", 5, 100, 24),
                new Vetement("V1", "Veste", "Mode", 5, 200, "M", true)
        };
        double somme = 0;
        for (Produit p : produits) {
            somme += p.calculerPrixFinal(); // la bonne version est choisie à l'exécution
        }
        verifier("polymorphisme : somme des prix finals (7 + 110 + 160)", proche(somme, 277.0));
    }

    private static void testValidationProduit() {
        // CONSIGNE (ch. 2 et 7) : un produit invalide ne peut pas être créé.
        boolean prixNegatif = false;
        try {
            new Vetement("V1", "Veste", "Mode", 5, -10, "M", false);
        } catch (IllegalArgumentException e) {
            prixNegatif = true;
        }
        verifier("prix négatif refusé", prixNegatif);

        boolean prixNul = false;
        try {
            new Vetement("V1", "Veste", "Mode", 5, 0, "M", false);
        } catch (IllegalArgumentException e) {
            prixNul = true;
        }
        verifier("prix nul refusé", prixNul);

        boolean nomVide = false;
        try {
            new Vetement("V1", "", "Mode", 5, 10, "M", false);
        } catch (IllegalArgumentException e) {
            nomVide = true;
        }
        verifier("nom vide refusé", nomVide);

        boolean stockNegatif = false;
        try {
            new Vetement("V1", "Veste", "Mode", -1, 10, "M", false);
        } catch (IllegalArgumentException e) {
            stockNegatif = true;
        }
        verifier("stock négatif refusé", stockNegatif);

        boolean referenceVide = false;
        try {
            new Vetement("", "Veste", "Mode", 5, 10, "M", false);
        } catch (IllegalArgumentException e) {
            referenceVide = true;
        }
        verifier("référence vide refusée", referenceVide);

        boolean tailleVide = false;
        try {
            new Vetement("V1", "Veste", "Mode", 5, 10, "", false);
        } catch (IllegalArgumentException e) {
            tailleVide = true;
        }
        verifier("taille vide refusée", tailleVide);

        boolean garantieNegative = false;
        try {
            new ProduitElectronique("E1", "Téléphone", "Mobile", 5, 100, -5);
        } catch (IllegalArgumentException e) {
            garantieNegative = true;
        }
        verifier("garantie négative refusée", garantieNegative);

        boolean joursNegatifs = false;
        try {
            new ProduitAlimentaire("A1", "Lait", "Laitier", 5, 10, -2);
        } catch (IllegalArgumentException e) {
            joursNegatifs = true;
        }
        verifier("jours restants négatifs refusés", joursNegatifs);
    }

    // ------------------------------------------------------------------
    // Jour 7 : interfaces Taxable et Imprimable
    // ------------------------------------------------------------------
    private static void testTaxable() {
        // CONSIGNE (ch. 6) : méthodes default et constante de l'interface Taxable.
        ProduitAlimentaire frais = new ProduitAlimentaire("A1", "Lait", "Laitier", 10, 10, 10);
        verifier("TVA : prix HT = prix final", proche(frais.getPrixHT(), 10.0));
        verifier("TVA : montant de la taxe à 20 %", proche(frais.calculerTVA(), 2.0));
        verifier("TVA : prix TTC", proche(frais.getPrixTTC(), 12.0));
        verifier("TVA : la constante vaut 0.20", proche(Taxable.TAUX_TVA, 0.20));

        Vetement solde = new Vetement("V1", "Veste", "Mode", 5, 200, "M", true);
        verifier("TVA calculée sur le prix final (160 -> 32)", proche(solde.calculerTVA(), 32.0));
    }

    private static void testImprimable() {
        ProduitAlimentaire pa = new ProduitAlimentaire("A1", "Lait", "Laitier", 10, 10, 10);
        Produit v = new Vetement("V1", "Veste", "Mode", 5, 200, "M", false);
        verifier("l'alimentaire est Imprimable", pa instanceof Imprimable);
        verifier("le vêtement n'est pas Imprimable", !(v instanceof Imprimable));
        verifier("versTexte() contient le nom du produit", pa.versTexte().contains("Lait"));
    }

    // ------------------------------------------------------------------
    // Jours 1 à 3 : membres static, id, constructeur de copie, == et equals
    // ------------------------------------------------------------------
    private static void testIdentifiant() {
        // CONSIGNE (ch. 3) : compteur static. Un produit refusé ne consomme pas d'id.
        int avant = Produit.getNbProduit();
        Vetement premier = new Vetement("V1", "Veste", "Mode", 5, 100, "M", false);
        try {
            new Vetement("V2", "Jean", "Mode", 5, -1, "M", false); // refusé
        } catch (IllegalArgumentException e) {
            System.out.println("Produit invalide rejeté.");
        }
        Vetement second = new Vetement("V3", "Pull", "Mode", 5, 100, "M", false);
        verifier("le compteur augmente de 2 (le produit refusé n'est pas compté)",
                Produit.getNbProduit() == avant + 2);
        verifier("les id sont consécutifs", second.getId() == premier.getId() + 1);
    }

    private static void testCopie() {
        // CONSIGNE (ch. 2) : constructeur de copie, la copie est indépendante de l'original.
        Vetement original = new Vetement("V1", "Veste", "Mode", 5, 100, "M", true);
        Vetement copie = new Vetement(original);
        verifier("copie : nouvel id", copie.getId() != original.getId());
        verifier("copie : même référence", copie.getReference().equals(original.getReference()));
        copie.setPrix(150);
        verifier("copie : modifier la copie ne change pas l'original", proche(original.getPrix(), 100.0));
    }

    private static void testEgalite() {
        // CONSIGNE (ch. 2 et 8) : == compare les références, equals() compare la référence du produit.
        Produit a = new Vetement("V1", "Veste", "Mode", 5, 100, "M", false);
        Produit alias = a;
        Produit memeReference = new Vetement("V1", "Autre nom", "Mode", 1, 50, "L", true);
        Produit memeNom = new Vetement("V2", "Veste", "Mode", 5, 100, "M", false);
        Produit autreClasse = new ProduitElectronique("V1", "Veste", "Mode", 5, 100, 12);

        verifier("== : un alias désigne le même objet", a == alias);
        verifier("== : deux objets distincts", a != memeReference);
        verifier("equals : même référence = égaux", a.equals(memeReference));
        verifier("equals : même nom mais références différentes = différents", !a.equals(memeNom));
        verifier("equals : même référence mais classes différentes = différents", !a.equals(autreClasse));
        verifier("equals : jamais égal à null", !a.equals(null));
        verifier("hashCode identique pour deux produits égaux", a.hashCode() == memeReference.hashCode());

        HashSet<Produit> ensemble = new HashSet<>();
        ensemble.add(a);
        ensemble.add(memeReference);
        verifier("HashSet : deux produits égaux ne comptent que pour un", ensemble.size() == 1);
    }

    private static void testOrdreNaturel() {
        // CONSIGNE (ch. 8) : Comparable, ordre naturel par prix de base.
        Produit bon = new Vetement("V1", "Veste", "Mode", 5, 50, "M", false);
        Produit cher = new Vetement("V2", "Manteau", "Mode", 5, 300, "M", false);
        verifier("compareTo : le moins cher passe avant", bon.compareTo(cher) < 0);
        verifier("compareTo : le plus cher passe après", cher.compareTo(bon) > 0);
        verifier("compareTo : un produit est égal à lui-même", bon.compareTo(bon) == 0);
    }

    private static void testStock() throws Exception {
        // CONSIGNE (ch. 7, jour 8) : retirerStock lance StockInsuffisantException (vérifiée).
        Produit p = new Vetement("V1", "Veste", "Mode", 10, 100, "M", false);
        p.retirerStock(3);
        verifier("retirerStock(3) sur 10 : le stock passe à 7", p.getStock() == 7);

        boolean refuse = false;
        try {
            p.retirerStock(20);
        } catch (StockInsuffisantException e) {
            refuse = (e.getDemandee() == 20 && e.getDisponible() == 7);
        }
        verifier("retirerStock(20) sur 7 : exception avec les bonnes valeurs", refuse);
        verifier("après un refus, le stock est inchangé", p.getStock() == 7);

        boolean quantiteInvalide = false;
        try {
            p.retirerStock(0);
        } catch (IllegalArgumentException e) {
            quantiteInvalide = true;
        }
        verifier("retirerStock(0) refusé", quantiteInvalide);

        verifier("estStockBas : 7 n'est pas bas (seuil 5)", !p.estStockBas());
        p.retirerStock(3);
        verifier("estStockBas : 4 est bas", p.estStockBas());
        verifier("estPrixValide(-5) est faux", !Produit.estPrixValide(-5));
    }

    // ------------------------------------------------------------------
    // Jours 8 à 10 : Boutique (HashMap, exceptions, Comparator, Iterator)
    // ------------------------------------------------------------------
    private static Boutique preparerBoutique() {
        Boutique b = new Boutique("Test");
        b.ajouterProduit(new Vetement("V1", "Veste", "Mode", 5, 200, "M", false));
        b.ajouterProduit(new ProduitAlimentaire("A1", "Lait", "Laitier", 10, 10, 10));
        b.ajouterProduit(new ProduitAlimentaire("A2", "Pain", "Boulangerie", 10, 10, 0)); // périmé
        b.ajouterProduit(new ProduitElectronique("E1", "Téléphone", "Mobile", 3, 1000, 12));
        return b;
    }

    private static void testCatalogue() throws Exception {
        Boutique b = preparerBoutique();
        verifier("catalogue : 4 produits", b.getNombreProduits() == 4);

        Produit trouve = b.chercherProduit("E1");
        verifier("chercherProduit retrouve le bon produit", trouve.getNom().equals("Téléphone"));

        boolean introuvable = false;
        try {
            b.chercherProduit("Z99");
        } catch (ProduitIntrouvableException e) {
            introuvable = true;
        }
        verifier("référence inconnue : ProduitIntrouvableException", introuvable);

        boolean doublon = false;
        try {
            b.ajouterProduit(new Vetement("V1", "Autre", "Mode", 1, 10, "S", false));
        } catch (IllegalArgumentException e) {
            doublon = true;
        }
        verifier("référence en double refusée", doublon);
        verifier("après un doublon refusé, le catalogue garde 4 produits", b.getNombreProduits() == 4);

        boolean nul = false;
        try {
            b.ajouterProduit(null);
        } catch (IllegalArgumentException e) {
            nul = true;
        }
        verifier("produit null refusé", nul);

        boolean nomVide = false;
        try {
            new Boutique("");
        } catch (IllegalArgumentException e) {
            nomVide = true;
        }
        verifier("boutique sans nom refusée", nomVide);
    }

    private static void testTris() {
        Boutique b = preparerBoutique();
        ArrayList<Produit> parPrix = b.getProduitsTries();
        verifier("ordre naturel : le moins cher en premier", parPrix.get(0).getPrix() <= parPrix.get(1).getPrix());
        verifier("ordre naturel : le plus cher en dernier", parPrix.get(3).getReference().equals("E1"));
        verifier("le tri travaille sur une copie : le catalogue garde 4 produits", b.getNombreProduits() == 4);

        // Deux produits au même prix (10) : A1 « Lait » et A2 « Pain » -> départagés par le nom.
        ArrayList<Produit> parPrixEtNom = b.getProduitsTriesParPrixEtNom();
        verifier("prix égaux : Lait avant Pain (ordre alphabétique)",
                parPrixEtNom.get(0).getNom().equals("Lait") && parPrixEtNom.get(1).getNom().equals("Pain"));
        verifier("Comparator : prix croissants", parPrixEtNom.get(2).getPrix() <= parPrixEtNom.get(3).getPrix());
    }

    private static void testSuppressionPerimes() {
        Boutique b = preparerBoutique();
        int supprimes = b.supprimerPerimes();
        verifier("supprimerPerimes retourne 1", supprimes == 1);
        verifier("le catalogue passe de 4 à 3 produits", b.getNombreProduits() == 3);

        boolean perimeIntrouvable = false;
        try {
            b.chercherProduit("A2");
        } catch (ProduitIntrouvableException e) {
            perimeIntrouvable = true;
        }
        verifier("le produit périmé n'est plus dans le catalogue", perimeIntrouvable);
        verifier("un deuxième appel ne supprime plus rien", b.supprimerPerimes() == 0);

        Boutique vide = new Boutique("Vide");
        verifier("catalogue vide : 0 suppression, pas d'erreur", vide.supprimerPerimes() == 0);
    }

    // ------------------------------------------------------------------
    // Partie panier / client / commande
    // ------------------------------------------------------------------
    private static void testLignePanier() {
        Vetement solde = new Vetement("V1", "Veste", "Mode", 10, 200, "M", true);
        LignePanier ligne = new LignePanier(solde, 2);
        verifier("sous-total = prix final x quantité (160 x 2)", proche(ligne.getSousTotal(), 320.0));

        boolean constructeurQuantiteZero = false;
        try {
            new LignePanier(solde, 0);
        } catch (QuantiteInvalideException e) {
            constructeurQuantiteZero = true;
        }
        verifier("constructeur refuse la quantité 0", constructeurQuantiteZero);

        boolean quantiteZero = false;
        try {
            ligne.setQuantite(0);
        } catch (QuantiteInvalideException e) {
            quantiteZero = true;
        }
        verifier("quantité 0 refusée (QuantiteInvalideException)", quantiteZero);
        verifier("après un refus, la quantité est inchangée", ligne.getQuantite() == 2);

        boolean produitNul = false;
        try {
            new LignePanier(null, 1);
        } catch (IllegalArgumentException e) {
            produitNul = true;
        }
        verifier("ligne sans produit refusée", produitNul);
    }

    private static void testPanier() throws Exception {
        Produit veste = new Vetement("V1", "Veste", "Mode", 10, 250, "M", false);
        Produit jean = new Vetement("V2", "Jean", "Mode", 5, 100, "L", false);
        Panier panier = new Panier();
        verifier("un panier neuf est vide", panier.estVide());

        panier.ajouter(new LignePanier(veste, 2));
        panier.ajouter(new LignePanier(jean, 1));
        panier.ajouter(new LignePanier(veste, 3));
        verifier("même produit ajouté deux fois : une seule ligne", panier.getNbLignes() == 2);
        verifier("les quantités se cumulent (2 + 3)", panier.getLigne(0).getQuantite() == 5);
        verifier("total du panier (5 x 250 + 100)", proche(panier.calculerTotal(), 1350.0));

        boolean stockInsuffisant = false;
        try {
            panier.ajouter(new LignePanier(veste, 20));
        } catch (StockInsuffisantException e) {
            stockInsuffisant = true;
        }
        verifier("quantité au-delà du stock : StockInsuffisantException", stockInsuffisant);

        panier.retirerQuantite(panier.getLigne(0), 1);
        verifier("retirerQuantite diminue la quantité", panier.getLigne(0).getQuantite() == 4);

        boolean tropRetire = false;
        try {
            panier.retirerQuantite(panier.getLigne(0), 10);
        } catch (QuantiteInvalideException e) {
            tropRetire = true;
        }
        verifier("retirer plus que la quantité : QuantiteInvalideException", tropRetire);

        panier.retirerQuantite(panier.getLigne(1), 1);
        verifier("retirer toute la quantité supprime la ligne", panier.getNbLignes() == 1);

        panier.retirerQuantite(panier.getLigne(0), panier.getLigne(0).getQuantite());
        verifier("retirer la dernière ligne vide le panier", panier.estVide());
    }

    private static void testCopiesEtEncapsulation() throws Exception {
        Produit produit = new Vetement("V1", "Veste", "Mode", 10, 100, "M", false);
        LignePanier ligneFournie = new LignePanier(produit, 2);
        Panier panier = new Panier();
        panier.ajouter(ligneFournie);

        ligneFournie.setQuantite(8);
        verifier("modifier la ligne fournie ne change pas le panier",
                panier.getLigne(0).getQuantite() == 2);

        LignePanier ligneLue = panier.getLigne(0);
        ligneLue.setQuantite(7);
        verifier("getLigne retourne une copie indépendante",
                panier.getLigne(0).getQuantite() == 2);

        Panier copie = new Panier(panier);
        panier.retirerQuantite(panier.getLigne(0), 1);
        verifier("modifier le panier source ne change pas sa copie",
                panier.getLigne(0).getQuantite() == 1
                        && copie.getLigne(0).getQuantite() == 2);

        Client client = new Client("Amine", "Karim", "amine@gmail.com");
        Commande commande = new Commande(client, copie);
        Panier panierLu = commande.getPanier();
        panierLu.retirerQuantite(panierLu.getLigne(0), 1);
        verifier("getPanier retourne une copie indépendante de la commande",
                commande.getPanier().getLigne(0).getQuantite() == 2);

        boolean ligneEtrangere = false;
        try {
            panier.ajouterQuantite(
                    new LignePanier(new Vetement("V2", "Jean", "Mode", 5, 80, "L", false), 1),
                    1);
        } catch (IllegalArgumentException e) {
            ligneEtrangere = true;
        }
        verifier("une ligne étrangère ne peut pas modifier le panier", ligneEtrangere);

        Produit stockMaximum = new Vetement(
                "V3", "Manteau", "Mode", Integer.MAX_VALUE, 100, "L", false);
        Panier panierMaximum = new Panier();
        panierMaximum.ajouter(new LignePanier(stockMaximum, Integer.MAX_VALUE));
        boolean depassement = false;
        try {
            panierMaximum.ajouter(new LignePanier(stockMaximum, 1));
        } catch (StockInsuffisantException e) {
            depassement = e.getDemandee() == 1 && e.getDisponible() == 0;
        }
        verifier("addition de quantités sans débordement entier", depassement
                && panierMaximum.getLigne(0).getQuantite() == Integer.MAX_VALUE);

        boolean copiePanierNull = false;
        try {
            new Panier(null);
        } catch (IllegalArgumentException e) {
            copiePanierNull = true;
        }
        verifier("constructeur de copie refuse un panier null", copiePanierNull);

        boolean copieCommandeNull = false;
        try {
            new Commande((Commande) null);
        } catch (IllegalArgumentException e) {
            copieCommandeNull = true;
        }
        verifier("constructeur de copie refuse une commande null", copieCommandeNull);

        boolean copieProduitNull = false;
        try {
            new Vetement((Vetement) null);
        } catch (IllegalArgumentException e) {
            copieProduitNull = true;
        }
        verifier("constructeur de copie refuse un produit null", copieProduitNull);
    }

    private static void testClient() {
        Client c1 = new Client("Amine", "Karim", "amine@gmail.com");
        Client c2 = new Client("Autre", "Nom", "amine@gmail.com");
        Client c3 = new Client("Sara", "Ali", "sara@gmail.com");
        verifier("clients : même e-mail = égaux", c1.equals(c2));
        verifier("clients : e-mails différents = différents", !c1.equals(c3));

        HashSet<Client> clients = new HashSet<>();
        clients.add(c1);
        clients.add(c2);
        clients.add(c3);
        verifier("HashSet<Client> : deux clients de même e-mail ne comptent que pour un", clients.size() == 2);

        Boutique boutique = new Boutique("Clients");
        verifier("Boutique accepte le premier client", boutique.ajouterClient(c1));
        verifier("Boutique refuse le doublon d'e-mail", !boutique.ajouterClient(c2));
        verifier("Boutique accepte un autre e-mail", boutique.ajouterClient(c3));

        boolean emailInvalide = false;
        try {
            new Client("Test", "Test", "pas-un-email");
        } catch (IllegalArgumentException e) {
            emailInvalide = true;
        }
        verifier("e-mail sans @ refusé", emailInvalide);

        boolean copieClientNull = false;
        try {
            new Client((Client) null);
        } catch (IllegalArgumentException e) {
            copieClientNull = true;
        }
        verifier("constructeur de copie refuse un client null", copieClientNull);
    }

    private static void testCommande() throws Exception {
        Client client = new Client("Amine", "Karim", "amine@gmail.com");
        Panier vide = new Panier();

        boolean panierVide = false;
        try {
            new Commande(client, vide);
        } catch (IllegalArgumentException e) {
            panierVide = true;
        }
        verifier("commande refusée si le panier est vide", panierVide);

        boolean clientNul = false;
        try {
            new Commande(null, vide);
        } catch (IllegalArgumentException e) {
            clientNul = true;
        }
        verifier("commande refusée sans client", clientNul);

        Panier panier = new Panier();
        panier.ajouter(new LignePanier(new Vetement("V1", "Veste", "Mode", 10, 100, "M", false), 2));
        int avant = Commande.getCompteurCommandes();
        Commande commande = new Commande(client, panier);
        verifier("commande valide : le compteur augmente de 1", Commande.getCompteurCommandes() == avant + 1);
        verifier("la commande garde le client", commande.getClient() == client);
    }

    private static void testValiderPanier() throws Exception {
        Client client = new Client("Sara", "Ali", "sara@gmail.com");

        int commandesAvantNull = Commande.getCompteurCommandes();
        Main.validerPanier(client, null);
        verifier("validerPanier refuse null sans créer de commande",
                Commande.getCompteurCommandes() == commandesAvantNull);

        Main.validerPanier(client, new Panier());
        verifier("validerPanier refuse un panier vide",
                Commande.getCompteurCommandes() == commandesAvantNull);

        Produit disponible = new Vetement("V1", "Veste", "Mode", 5, 100, "M", false);
        Panier valide = new Panier();
        valide.ajouter(new LignePanier(disponible, 2));
        int commandesAvantValidation = Commande.getCompteurCommandes();
        Main.validerPanier(client, valide);
        verifier("validation réussie : stock déduit et panier vidé",
                disponible.getStock() == 3 && valide.estVide()
                        && Commande.getCompteurCommandes() == commandesAvantValidation + 1);

        Produit stockLimite = new Vetement("V2", "Jean", "Mode", 2, 80, "L", false);
        Panier invalide = new Panier();
        invalide.ajouter(new LignePanier(stockLimite, 2));
        stockLimite.retirerStock(1);
        int commandesAvant = Commande.getCompteurCommandes();
        Main.validerPanier(client, invalide);
        verifier("stock devenu insuffisant : aucune modification",
                !invalide.estVide()
                        && invalide.getLigne(0).getQuantite() == 2
                        && Commande.getCompteurCommandes() == commandesAvant
                        && stockLimite.getStock() == 1);
    }

    // ------------------------------------------------------------------
    public static void main(String[] args) throws Exception {
        titre("Hiérarchie de produits (jours 5 et 6)");
        testPrixFinal();
        testPolymorphisme();
        testValidationProduit();

        titre("Interfaces Taxable et Imprimable (jour 7)");
        testTaxable();
        testImprimable();

        titre("Membres static, copie, égalité, tri naturel, stock (jours 1 à 3, 8, 9)");
        testIdentifiant();
        testCopie();
        testEgalite();
        testOrdreNaturel();
        testStock();

        titre("Boutique : HashMap, exceptions, Comparator, Iterator (jours 8 à 10)");
        testCatalogue();
        testTris();
        testSuppressionPerimes();

        titre("Panier, client et commande");
        testLignePanier();
        testPanier();
        testCopiesEtEncapsulation();
        testClient();
        testCommande();
        testValiderPanier();

        System.out.println();
        System.out.println(reussis + " / " + total + " tests réussis");
        if (reussis != total) {
            throw new AssertionError("Certains tests manuels ont échoué.");
        }
    }
}
