package service;

import java.util.Comparator;
import modele.Produit;

public class ParPrixPuisNom implements Comparator<Produit> {
    @Override
    public int compare(Produit a, Produit b) {
        // a prix egal on departage par le nom
        int c = Double.compare(a.getPrix(), b.getPrix());

        if (c != 0) {
            return c;
        }

        return a.getNom().compareTo(b.getNom());
    }
}
