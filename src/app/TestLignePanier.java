package app;

import exception.QuantiteInvalideException;
import modele.LignePanier;
import modele.Produit;
import modele.Vetement;

public class TestLignePanier {
    public static void main(String[] args) {
        Produit legging = new Vetement("V10", "legging", "vetement de sport", 10, 199, "L", true);
        LignePanier ligne1 = new LignePanier(legging, 10);
        System.out.println(ligne1.getSousTotal());
        System.out.println(ligne1.getProduit().getPrix());

        try {
            new LignePanier(legging, 0);
        } catch (QuantiteInvalideException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
