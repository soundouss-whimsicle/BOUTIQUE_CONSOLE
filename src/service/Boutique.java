package service;

import exception.ProduitIntrouvableException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import modele.Client;
import modele.Produit;
import modele.ProduitAlimentaire;

// Gère le catalogue ainsi que les clients de la boutique.
public class Boutique {
    private final String nom;

    // cle = reference du produit
    private final HashMap<String, Produit> catalogue = new HashMap<>();

    // pas deux clients avec le meme e-mail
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

    public void ajouterProduit(Produit produit) {
        if (produit == null) {
            throw new IllegalArgumentException("Produit null");
        }
        if (catalogue.containsKey(produit.getReference())) {
            throw new IllegalArgumentException("Référence déjà présente : " + produit.getReference());
        }
        catalogue.put(produit.getReference(), produit);
    }

    public Produit chercherProduit(String reference) throws ProduitIntrouvableException {
        Produit p = catalogue.get(reference);
        if (p == null) {
            throw new ProduitIntrouvableException(reference);
        }
        return p;
    }

    public int getNombreProduits() {
        return catalogue.size();
    }

    public boolean inscrireClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client null");
        }
        return clients.add(client);
    }

    public int getNombreClients() {
        return clients.size();
    }

    public ArrayList<Produit> getProduitsTries() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        Collections.sort(liste);
        return liste;
    }

    public ArrayList<Produit> getProduitsTriesParPrixEtNom() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        liste.sort(new ParPrixPuisNom());
        return liste;
    }

    public ArrayList<Produit> getProduitsTriesParNom() {
        ArrayList<Produit> liste = new ArrayList<>(catalogue.values());
        liste.sort(new ParNom());
        return liste;
    }

    public int supprimerPerimes() {
        int supprimes = 0;
        // Iterator obligatoire pour supprimer pendant le parcours
        Iterator<Produit> it = catalogue.values().iterator();
        while (it.hasNext()) {
            Produit p = it.next();

            if (p instanceof ProduitAlimentaire) {
                ProduitAlimentaire pa = (ProduitAlimentaire) p;
                if (pa.estPerime()) {
                    it.remove();
                    supprimes++;
                }
            }
        }
        return supprimes;
    }

    @Override
    public String toString() {
        return "Boutique {nom='" + nom + "'}";
    }
}
