public class TestLignePanier {
    public static void main(String[] args) {
        Produit legging = new Vetement("V10", "legging", "vetement de sport", 10, 199, "L", true);
        LignePanier ligne1 = new LignePanier(legging, 10);
        System.out.println(ligne1.getSousTotal());           // prix final x quantité (soldes comprises)
        System.out.println(ligne1.getProduit().getPrix());   // prix de base

        try {
            ligne1.setQuantite(0);
        } catch (QuantiteInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
