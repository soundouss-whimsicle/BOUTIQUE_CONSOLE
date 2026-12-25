import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/**
 * Catalogue de la boutique.
 * Responsabilité : regrouper les produits, les retrouver par référence et les trier.
 */
public class Boutique {

    private final String nom;

    // CONSIGNE (ch. 8, jour 9) : HashMap du catalogue. Clé = référence du produit :
    // accès direct, et l'unicité des références est garantie par la structure.
    private final HashMap<String, Produit> catalogue = new HashMap<>();
    private final HashSet<Client> clients = new HashSet<>();

    public Boutique(String nom) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Nom de boutique invalide");
        }
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public boolean ajouterClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client null");
        }
        return clients.add(client);
    }

    // Le produit est rangé sous sa propre référence : l'appelant ne peut pas se tromper de clé.
    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            throw new IllegalArgumentException("Produit null");
        }
        if (catalogue.containsKey(produit.getReference())) {
            throw new IllegalArgumentException("Référence déjà présente : " + produit.getReference());
        }
        catalogue.put(produit.getReference(), produit);
    }

    // CONSIGNE (ch. 7, jour 8) : lance une exception vérifiée si la référence est inconnue,
    // au lieu de retourner null que l'appelant pourrait oublier de tester.
    public Produit chercherProduit(String reference) throws ProduitIntrouvableException {
        Produit p = catalogue.get(reference); // get retourne null si la clé est absente
        if (p == null) {
            throw new ProduitIntrouvableException(reference);
        }
        return p;
    }

    public int getNombreProduits() {
        return catalogue.size();
    }

    // CONSIGNE (ch. 8, jour 9) : copie triée par l'ordre naturel (Comparable, prix croissant).
    // C'est une copie : le catalogue interne reste protégé.
    public ArrayList<Produit> getProduitsTries() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        Collections.sort(liste);
        return liste;
    }

    // CONSIGNE (ch. 8, jour 10) : copie triée avec un Comparator (prix, puis nom).
    public ArrayList<Produit> getProduitsTriesParPrixEtNom() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        liste.sort(new ParPrixPuisNom());
        return liste;
    }

    // CONSIGNE (ch. 8, jour 10) : suppression avec un Iterator.
    // Supprimer pendant un for-each lèverait une ConcurrentModificationException.
    // Retourne le nombre de produits supprimés.
    public int supprimerPerimes() {
        int supprimes = 0;
        Iterator<Produit> it = catalogue.values().iterator();
        while (it.hasNext()) {
            Produit p = it.next();
            // CONSIGNE (ch. 5) : instanceof avant le downcast, estPerime() n'existe que chez l'alimentaire.
            if (p instanceof ProduitAlimentaire) {
                ProduitAlimentaire pa = (ProduitAlimentaire) p;
                if (pa.estPerime()) {
                    it.remove(); // retire aussi l'entrée de la HashMap
                    supprimes++;
                }
            }
        }
        return supprimes;
    }
}
