import java.util.Comparator;

/**
 * Deuxième ordre de tri des produits : par prix croissant, puis par nom (ordre alphabétique)
 * en cas de prix égaux.
 */
// CONSIGNE (ch. 8, jour 10) : Comparator écrit dans une classe séparée (ordre naturel = Comparable).
public class ParPrixPuisNom implements Comparator<Produit> {

    @Override
    public int compare(Produit a, Produit b) {
        // 1. On compare d'abord les prix (Double.compare, jamais une soustraction).
        int c = Double.compare(a.getPrix(), b.getPrix());
        // 2. Si les prix sont différents, ils suffisent à décider.
        if (c != 0) {
            return c;
        }
        // 3. Prix égaux : on départage par ordre alphabétique du nom.
        return a.getNom().compareTo(b.getNom());
    }
}
