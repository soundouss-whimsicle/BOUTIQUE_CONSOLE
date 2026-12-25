public class TestLignePanier {
    public static void main(String[] args){
        Produit tricot = new Vetement("S92","leging","vetement de sport", 10, 199, "L", true );
        LignePanier Ligne1 = new LignePanier(tricot,10);
        System.out.println(Ligne1.getSousTotal());
        System.out.println(Ligne1.getProduit().getPrix());
        Ligne1.setQuantite(0);
    }
}
