import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public class Boutique {
    private final String nom;
    // cle = reference du produit : acces direct, unicite garantie par la structure
    private final HashMap<String, Produit> catalogue = new HashMap<>();

    public Boutique(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Nom de boutique invalide");
        }
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            throw new IllegalArgumentException("Produit null");
        }
        if (catalogue.containsKey(produit.getReference())) {
            throw new IllegalArgumentException(
                    "Reference deja presente : " + produit.getReference());
        }
        catalogue.put(produit.getReference(), produit);
    }

    public Produit chercherProduit(String reference) throws ProduitIntrouvableException {
        Produit p = catalogue.get(reference);//Donne-moi le produit dont l'étiquette est reference, et appelle-le p
        if (p == null) {
            throw new ProduitIntrouvableException(reference);
        }
        return p;
    }

    public int getNombreProduits() {
        return catalogue.size();
    }

    // Copie triee par l'ordre naturel (prix croissant) : le catalogue reste intact
    public ArrayList<Produit> getProduitsTries() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        Collections.sort(liste);
        return liste;
    }
    // Copie triee par l'ordre par prix et puis par nom
    public ArrayList<Produit> ParPrixEtNom() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        liste.sort(new ParPrixPuisNom());
        return liste;
    }
    public int supprimerPerimes() {
        int supprimes = 0;
        Iterator<Produit> it = catalogue.values().iterator();
        while (it.hasNext()) {
            Produit e = it.next();                     //  on recupere le produit
            if (e instanceof ProduitAlimentaire) {     //  on teste son type reel
                ProduitAlimentaire pa = (ProduitAlimentaire) e; // cast sur
                if (pa.estPerime()) {                  //  perime : on le retire
                    it.remove();
                    supprimes++;
                }
            }
        }
        return supprimes;
    }
}