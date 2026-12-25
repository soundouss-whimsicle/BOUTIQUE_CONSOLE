import java.util.Comparator;
//Deuxième ordre de tri des produits : par prix croissant, puis par nom (ordre alphabétique) en cas de prix égaux.

//Comparator écrit dans une classe séparée (ordre naturel = Comparable).
public class ParPrixPuisNom implements Comparator<Produit> {

    @Override
    public int compare(Produit a, Produit b) {
        //On compare d'abord les prix (Double jamais une soustraction).
        int c = Double.compare(a.getPrix(), b.getPrix());
        //Si les prix sont différents, ils suffisent à décider.
        if (c != 0) {
            return c;
        }
        //Prix égaux : on départage par ordre alphabétique du nom.
        return a.getNom().compareTo(b.getNom());
    }
}
