public class TestProduit{
    public static void main(String[] args){
        Produit p1 = new Produit("tricot", "vetement", 120);
        Produit p2 = new Produit("pantalon", "vetement", 50, 120);

        try {
            Produit p3 = new Produit("collier", "accessoires", 50, -130);
            System.out.println(p3); // n'est jamais atteint si l'exception est lancée
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Produit p4 = new Produit("sac", "accessoires", 20, 200);
        System.out.println(p4.getId()); // doit afficher 3 et non 4

        System.out.println("_____Le produit p1_____");
        System.out.println(p1.getId());
        System.out.println(p1.getNom());
        System.out.println(p1.getCategorie());
        System.out.println(p1.getStock());
        System.out.println(p1.getPrix());

        System.out.println("_____Le produit p2_____");
        System.out.println(p2.getId());
        System.out.println(p2.getNom());
        System.out.println(p2.getCategorie());
        System.out.println(p2.getStock());
        System.out.println(p2.getPrix());

        System.out.println(p1);//println affiche auto avec to string
        System.out.println(p2);



//A REFAIRE
        //test de constructeur de copie
        Produit copie = new Produit(p1);
        System.out.println(p1);
        System.out.println(copie); // mêmes valeurs, id différent

        copie.setPrix(150);
        System.out.println(p1.getPrix());    // 120.0 : l'original n'a pas changé
        System.out.println(copie.getPrix()); // 150.0



        System.out.println("_____Démo == contre equals_____");

        Produit a = new Produit("tricot", "vetement", 10, 120);
        Produit b = new Produit("tricot", "vetement", 10, 120); // mêmes valeurs, objet différent
        Produit c = a;                                           // même objet que a (deux références)

        System.out.println(a == b);        // false : deux objets différents en mémoire
        System.out.println(a.equals(b));   // false : ids différents
        System.out.println(a == c);        // true : même objet
        System.out.println(a.equals(c));   // true

// Même idée avec des String
        String s1 = new String("sac");
        String s2 = new String("sac");
        System.out.println(s1 == s2);      // false : références différentes
        System.out.println(s1.equals(s2)); // true : String redéfinit equals pour comparer le contenu

// Méthodes static et constante
        System.out.println(Produit.getNbProduit());
        System.out.println(Produit.estPrixValide(-5));
        System.out.println(Produit.STOCK_MINIMAL);
        System.out.println(a.estStockBas()); // false : stock 10, seuil 5

        System.out.println("_____Tests de validation_____");

        try {
            new Produit("sac", "accessoires", 10, -50);
        } catch (IllegalArgumentException e) {
            System.out.println("Prix négatif : " + e.getMessage());
        }

        try {
            new Produit("   ", "accessoires", 10, 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Nom vide : " + e.getMessage());
        }

        try {
            new Produit("sac", "accessoires", -3, 50);
        } catch (IllegalArgumentException e) {
            System.out.println("Stock négatif : " + e.getMessage());
        }
    }
}