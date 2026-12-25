public class TestProduit {
    public static void main(String[] args) {
        Vetement p1 = new Vetement("R1", "tricot", "vetement", 120, 180, "XL", true);
        Produit p2 = new Vetement("R2", "pantalon", "vetement", 50, 120, "S", true);

        try {
            Produit p3 = new Vetement("R3", "collier", "accessoires", 50, -130, "XL", true);
            System.out.println(p3); // jamais atteint : le prix négatif lance une exception
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        Produit p4 = new Vetement("R4", "sac", "accessoires", 20, 200, "XL", true);
        System.out.println(p4.getId()); // doit afficher 3 : le produit refusé n'a pas consommé d'id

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

        System.out.println(p1); // println appelle automatiquement toString()
        System.out.println(p2);

        System.out.println("_____Constructeur de copie_____");
        Vetement copie = new Vetement(p1);
        System.out.println(p1);
        System.out.println(copie); // mêmes valeurs, id différent

        copie.setPrix(150);
        System.out.println(p1.getPrix());    // 180.0 : l'original n'a pas changé
        System.out.println(copie.getPrix()); // 150.0

        System.out.println("_____Démo == contre equals_____");

        Produit a = new Vetement("R10", "tricot", "vetement", 10, 120, "L", true);
        Produit b = new Vetement("R11", "tricot", "vetement", 10, 120, "XS", true); // même nom, autre référence
        Produit c = a; // même objet que a (deux références)

        System.out.println(a == b);      // false : deux objets différents en mémoire
        System.out.println(a.equals(b)); // false : références différentes
        System.out.println(a == c);      // true : même objet
        System.out.println(a.equals(c)); // true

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
            new Vetement("R20", "sac", "accessoires", 10, -50, "XL", true);
        } catch (IllegalArgumentException e) {
            System.out.println("Prix négatif : " + e.getMessage());
        }

        try {
            new Vetement("R21", "", "accessoires", 10, 50, "XL", true);
        } catch (IllegalArgumentException e) {
            System.out.println("Nom vide : " + e.getMessage());
        }

        try {
            new Vetement("R22", "sac", "accessoires", -3, 50, "L", true);
        } catch (IllegalArgumentException e) {
            System.out.println("Stock négatif : " + e.getMessage());
        }
    }
}
