public class testLignePanier {
    public static void main(String[] args){
        Produit veste=new Produit("veste","clothes", 10,199);
        lignePanier Ligne1=new lignePanier(veste,10);
        System.out.println(Ligne1.getSousTotal());
        System.out.println(Ligne1.getProduit().getPrix());
        Ligne1.setQuantite(0);
    }
}
