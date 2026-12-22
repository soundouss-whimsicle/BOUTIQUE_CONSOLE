// Garde la trace d'un achat validé.
public class Commande {

    private static int compteurCommandes = 0;

    private final int id;
    private final Client client;
    private final Panier panier;

    public Commande(Client client, Panier panier) {
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }
        if (panier == null || panier.estVide()) {
            throw new IllegalArgumentException("Le panier ne peut pas être vide.");
        }
        this.client = client;
        // copie : la commande ne change pas si on vide le panier
        this.panier = new Panier(panier);
        compteurCommandes++;
        id = compteurCommandes;
    }

    public Commande(Commande autre) {
        this(autre.client, autre.panier);
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public Panier getPanier() {
        return new Panier(panier);
    }

    public static int getCompteurCommandes() {
        return compteurCommandes;
    }

    @Override
    public String toString() {
        return "Commande n°" + id + " de " + client.getNom() + "\n" + panier;
    }
}
