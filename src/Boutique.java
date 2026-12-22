import java.util.HashMap;
import java.util.HashSet;

// Gère le catalogue et les clients.
public class Boutique {

    private final String nom;
    private final HashMap<String, Produit> catalogue = new HashMap<>();
    private final HashSet<Client> clients = new HashSet<>();

    public Boutique(String nom) {
        this.nom = nom;
    }

    public void ajouterProduit(String cle, Produit produit) {
        if (cle == null || cle.isEmpty() || produit == null) {
            throw new IllegalArgumentException("Produit ou cle invalide");
        }
        if (catalogue.containsKey(cle)) {
            throw new IllegalArgumentException("Cle deja presente : " + cle);
        }
        catalogue.put(cle, produit);
    }

    public Produit chercherProduit(String cle) throws ProduitIntrouvableException {
        Produit p = catalogue.get(cle);
        if (p == null) {
            throw new ProduitIntrouvableException(cle);
        }
        return p;
    }

    // renvoie false si l'e-mail est déjà inscrit
    public boolean ajouterClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client manquant");
        }
        for (Client inscrit : clients) {
            if (inscrit.equals(client)) {
                return false;
            }
        }
        return clients.add(client);
    }

    public int getNombreClients() {
        return clients.size();
    }

    @Override
    public String toString() {
        return nom + " : " + catalogue.size() + " produits, " + clients.size() + " clients";
    }
}
