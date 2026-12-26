package modele;

import exception.StockInsuffisantException;
import java.util.Objects;

// Classe mere des produits. Abstraite : on vend toujours un type precis.
public abstract class Produit implements Taxable, Comparable<Produit> {
    public static final int STOCK_MINIMAL = 5;

    private static int nbProduit = 0;

    // la reference identifie le produit (equals et cle du catalogue)
    private final String reference;

    private final int id;

    private String nom;
    private String categorie;
    private int stock;
    private double prix;

    public abstract double calculerPrixFinal();

    // la TVA se calcule sur le prix apres remise ou majoration
    @Override
    public double getPrixHT() {
        return calculerPrixFinal();
    }

    // les setters sont final car le constructeur les appelle
    protected Produit(String reference, String nom, String categorie, int stock, double prix) {
        if (reference == null || reference.isEmpty()) {
            throw new IllegalArgumentException("Référence invalide");
        }
        this.reference = reference;
        setNom(nom);
        setCategorie(categorie);
        setStock(stock);
        setPrix(prix);

        // id donne a la fin : un produit refuse n'en consomme pas
        nbProduit++;
        this.id = nbProduit;
    }

    protected Produit(String reference, String nom, String categorie, double prix) {
        this(reference, nom, categorie, 0, prix);
    }

    protected Produit(Produit autre) {
        this(autre.getReference(), autre.getNom(), autre.getCategorie(),
                autre.getStock(), autre.getPrix());
    }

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
        if (estPrixValide(prix)) {
            this.prix = prix;
        } else {
            throw new IllegalArgumentException("Le prix doit être strictement positif : " + prix);
        }
    }

    public void retirerStock(int quantite) throws StockInsuffisantException {
        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantité invalide : " + quantite + " (doit être > 0)");
        }
        if (quantite > stock) {
            throw new StockInsuffisantException(nom, quantite, stock);
        }
        stock -= quantite;
    }

    public boolean estStockBas() {
        return stock < STOCK_MINIMAL;
    }

    public static int getNbProduit() {
        return nbProduit;
    }

    public static boolean estPrixValide(double prix) {
        return prix > 0;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Produit autre = (Produit) obj;
        return reference.equals(autre.reference);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference);
    }

    // ordre naturel : par prix
    @Override
    public int compareTo(Produit autre) {
        return Double.compare(getPrix(), autre.getPrix());
    }

    @Override
    public String toString() {
        return "#" + id + " " + nom + " | catégorie : " + categorie
                + " | prix : " + prix + " MAD | stock : " + stock;
    }
}
