package service;

import java.util.Comparator;
import modele.Produit;

public class ParNom implements Comparator<Produit> {

    @Override
    public int compare(Produit a, Produit b) {
        return a.getNom().compareToIgnoreCase(b.getNom());
    }
}
