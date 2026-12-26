package modele;

// Représente une commande validée par un client.
public class Commande {
    private final int id;
    private final Client client;
    private final Panier panier;
    private final double total;

    private static int compteurCommandes = 0;

    public Commande(Client client, Panier panier) {
        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }

        if (panier == null || panier.estVide()) {
            throw new IllegalArgumentException("Le panier ne peut pas être vide.");
        }

        this.client = client;
        // on copie le panier pour que la commande ne change plus
        this.panier = new Panier(panier);
        this.total = this.panier.calculerTotal();

        compteurCommandes++;
        this.id = compteurCommandes;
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

    public double getTotal() {
        return total;
    }

    public static int getCompteurCommandes() {
        return compteurCommandes;
    }

    @Override
    public String toString() {
        return "Commande {" +
                "id=" + id +
                ", client=" + client.getNom() +
                ", total=" + String.format("%.2f", total) +
                '}';
    }
}
