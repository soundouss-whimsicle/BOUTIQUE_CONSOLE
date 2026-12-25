public class TestPanier {

 public static void main(String[] args) throws StockInsuffisantException {

  // 1. Créer les produits
  Produit veste = new Vetement("V01", "Veste", "Vetement", 10, 250, "M", false);
  Produit pantalon = new Vetement("V02", "Pantalon", "Vetement", 5, 180, "XL", true);

  // 2. Créer un panier vide
  Panier monPanier = new Panier();

  System.out.println("===== TEST 1 : PANIER VIDE =====");
  System.out.println("Panier vide ? " + monPanier.estVide());

  // 3. Ajouter 2 vestes
  LignePanier ligne1 = new LignePanier(veste, 2);
  monPanier.ajouter(ligne1);

  System.out.println("\n===== TEST 2 : AJOUTER UN PRODUIT =====");
  System.out.println("Nombre de lignes : " + monPanier.getNbLignes());

  // 4. Ajouter un pantalon
  LignePanier ligne2 = new LignePanier(pantalon, 1);
  monPanier.ajouter(ligne2);

  // 5. Ajouter encore 3 vestes
  LignePanier ligne3 = new LignePanier(veste, 3);
  monPanier.ajouter(ligne3);

  System.out.println("\n===== TEST 3 : PRODUIT DEJA PRESENT =====");
  System.out.println("Quantité de vestes : "
          + monPanier.getLigne(0).getQuantite());

  // 6. Calculer le total
  System.out.println("\n===== TEST 4 : CALCUL DU TOTAL =====");
  System.out.println("Total : " + monPanier.calculerTotal() + " DH");

  // 7. Augmenter la quantité
  System.out.println("\n===== TEST 5 : AUGMENTER LA QUANTITE =====");
  monPanier.ajouterQuantite(monPanier.getLigne(0), 2);
  System.out.println("Nouvelle quantité de vestes : "
          + monPanier.getLigne(0).getQuantite());

  // 8. Diminuer la quantité
  System.out.println("\n===== TEST 6 : DIMINUER LA QUANTITE =====");
  monPanier.retirerQuantite(monPanier.getLigne(0), 1);
  System.out.println("Nouvelle quantité de vestes : "
          + monPanier.getLigne(0).getQuantite());

  // 9. Supprimer une ligne
  System.out.println("\n===== TEST 7 : SUPPRIMER UNE LIGNE =====");
  monPanier.retirer(ligne2);
  System.out.println("Nombre de lignes : " + monPanier.getNbLignes());

  // 10. Tester le stock insuffisant
  System.out.println("\n===== TEST 8 : STOCK INSUFFISANT =====");

  try {
   LignePanier ligne4 = new LignePanier(veste, 20);
   monPanier.ajouter(ligne4);
  } catch (StockInsuffisantException e) {
   System.out.println("Erreur détectée : " + e.getMessage());
  }

  // 11. Afficher le résultat final
  System.out.println("\n===== PANIER FINAL =====");

  for (int i = 0; i < monPanier.getNbLignes(); i++) {

   LignePanier ligne = monPanier.getLigne(i);

   System.out.println(
           ligne.getProduit().getNom()
                   + " | Quantité : " + ligne.getQuantite()
                   + " | Sous-total : " + ligne.getSousTotal() + " DH"
   );
  }

  System.out.println("Total final : " + monPanier.calculerTotal() + " DH");
 }
}