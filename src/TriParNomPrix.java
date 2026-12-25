import java.util.Comparator;

public class TriParNomPrix implements Comparator<Produit> {
    @Override
    public int compare(Produit a, Produit b) {
        // on compare d'abord les prix
        int c = Double.compare(a.getPrix(), b.getPrix());
        // si les prix sont differents, ils suffisent a decider
        if (c != 0) {
            return c;
        }
        // prix egaux : on departage par ordre alphabetique du nom
        return a.getNom().compareTo(b.getNom());
    }
}
