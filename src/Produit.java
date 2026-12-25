import java.util.Objects;

/**
 * Classe de base de tous les produits de la boutique.
 * Responsabilité : représenter un produit et garantir la validité de son état.
 * Le calcul du prix final est laissé aux classes filles.
 */
// CONSIGNE (ch. 6, jour 5) : classe abstraite, avec la méthode abstraite calculerPrixFinal().
// CONSIGNE (ch. 6 et 8) : implémente Taxable (TVA) et Comparable<Produit> (ordre naturel).
public abstract class Produit implements Taxable, Comparable<Produit> {

    // CONSIGNE (ch. 3) : constante de classe (static final), pas de nombre magique.
    public static final int STOCK_MINIMAL = 5; // en dessous, le stock est considéré comme bas

    // CONSIGNE (ch. 3) : compteur static, il sert à attribuer un id à chaque produit créé.
    private static int nbProduit = 0;

    // La référence est l'identité métier du produit : clé du catalogue, equals() et hashCode().
    private final String reference;
    // L'id est un numéro d'ordre attribué automatiquement ; il n'a pas de setter.
    private final int id;

    // CONSIGNE (ch. 1) : tous les attributs sont private.
    private String nom;
    private String categorie;
    private int stock; // quantité disponible
    private double prix; // prix de base, avant remise ou majoration

    // ------------------------------------------------------------------
    // Méthode abstraite : chaque type de produit a sa propre règle de prix.
    // ------------------------------------------------------------------
    public abstract double calculerPrixFinal();

    // Taxable : le prix hors taxe d'un produit est son prix final
    // (remise ou majoration comprises).
    @Override
    public double getPrixHT() {
        return calculerPrixFinal();
    }

    // ------------------------------------------------------------------
    // Constructeurs
    // ------------------------------------------------------------------
    // CONSIGNE (ch. 6) : constructeurs protected, car la classe est abstraite
    // et seules les classes filles les appellent, par super(...).
    // CONSIGNE (ch. 2 et 4) : le constructeur passe par les setters final,
    // donc un produit invalide ne peut pas être créé.
    protected Produit(String reference, String nom, String categorie, int stock, double prix) {
        if (reference == null || reference.isEmpty()) {
            throw new IllegalArgumentException("Référence invalide");
        }
        this.reference = reference;
        setNom(nom);
        setCategorie(categorie);
        setStock(stock);
        setPrix(prix);
        // L'id est attribué après les validations communes de Produit.
        nbProduit++;
        this.id = nbProduit;
    }

    // CONSIGNE (ch. 2) : constructeurs surchargés, avec délégation par this(...).
    protected Produit(String reference, String nom, String categorie, double prix) {
        this(reference, nom, categorie, 0, prix);
    }

    // CONSIGNE (ch. 2) : constructeur de copie. La copie reçoit un nouvel id mais garde
    // la même référence : elle est donc égale à l'original pour equals().
    protected Produit(Produit autre) {
        if (autre == null) {
            throw new IllegalArgumentException("Le produit à copier ne peut pas être null.");
        }
        this.reference = autre.reference;
        setNom(autre.nom);
        setCategorie(autre.categorie);
        setStock(autre.stock);
        setPrix(autre.prix);
        nbProduit++;
        this.id = nbProduit;
    }

    // ------------------------------------------------------------------
    // Accesseurs
    // ------------------------------------------------------------------
    public String getReference() {
        return reference;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getCategorie() {
        return categorie;
    }

    public int getStock() {
        return stock;
    }

    public double getPrix() {
        return prix;
    }

    // CONSIGNE (ch. 4, jour 6) : les setters appelés par le constructeur sont final.
    // Une classe fille ne peut donc pas les redéfinir, et la validation ne peut pas
    // être contournée (un constructeur ne doit appeler que des méthodes private ou final).
    // CONSIGNE (ch. 7) : une valeur invalide lance une exception au lieu d'afficher un message.
    public final void setNom(String nom) {
        if (nom != null && !nom.isBlank()) {
            this.nom = nom;
        } else {
            throw new IllegalArgumentException("Le nom ne peut pas être nul ou vide : " + nom);
        }
    }

    public final void setCategorie(String categorie) {
        if (categorie != null && !categorie.isBlank()) {
            this.categorie = categorie;
        } else {
            throw new IllegalArgumentException("La catégorie ne peut pas être nulle ou vide : " + categorie);
        }
    }

    public final void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            throw new IllegalArgumentException("Le stock ne peut pas être négatif : " + stock);
        }
    }

    public final void setPrix(double prix) {
        // La règle de validation est écrite une seule fois, dans estPrixValide.
        if (estPrixValide(prix)) {
            this.prix = prix;
        } else {
            throw new IllegalArgumentException("Le prix doit être strictement positif : " + prix);
        }
    }

    // ------------------------------------------------------------------
    // Méthodes de service
    // ------------------------------------------------------------------
    // CONSIGNE (ch. 7, jour 8) : lance une exception vérifiée si le stock est insuffisant.
    // L'état n'est modifié qu'après les vérifications.
    public void retirerStock(int quantite) throws StockInsuffisantException {
        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantité invalide : " + quantite + " (doit être > 0)");
        }
        if (quantite > stock) {
            throw new StockInsuffisantException(nom, quantite, stock);
        }
        stock -= quantite;
    }

    // Méthode d'instance qui utilise la constante de classe.
    public boolean estStockBas() {
        return stock < STOCK_MINIMAL;
    }

    // CONSIGNE (ch. 3) : méthodes static, appelées par Produit.nomMethode(...) sans objet.
    public static int getNbProduit() {
        return nbProduit;
    }

    public static boolean estPrixValide(double prix) {
        return prix > 0;
    }

    // ------------------------------------------------------------------
    // equals, hashCode, compareTo, toString
    // ------------------------------------------------------------------
    // CONSIGNE (ch. 8, jour 9) : equals() et hashCode() redéfinis ensemble, sur la référence.
    // getClass() est comparé : un produit alimentaire n'est jamais égal à un vêtement.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Produit autre = (Produit) obj;
        return reference.equals(autre.reference); // String : equals compare le contenu, == les références
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference);
    }

    // CONSIGNE (ch. 8, jour 9) : ordre naturel par prix de base croissant.
    // Le Comparator ParPrixPuisNom utilise le même prix, pour que les deux ordres restent cohérents.
    @Override
    public int compareTo(Produit autre) {
        return Double.compare(getPrix(), autre.getPrix());
    }

    // CONSIGNE (ch. 2) : toString() retourne un texte lisible (l'affichage se fait ailleurs).
    @Override
    public String toString() {
        return "#" + id + " " + nom + " | catégorie : " + categorie
                + " | prix : " + prix + " MAD | stock : " + stock;
    }
}
