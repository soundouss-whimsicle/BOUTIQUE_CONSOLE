public class Commande {

    private int id;
    private Client client;
    private Panier panier;

    // Compteur des commandes
    private static int compteurCommandes = 0;

    // Constructeur
    public Commande(Client client, Panier panier) {

        if (client == null) {
            throw new IllegalArgumentException("Le client ne peut pas être null.");
        }

        if (panier == null || panier.estVide()) {
            throw new IllegalArgumentException("Le panier ne peut pas être vide.");
        }

        this.client = client;
        this.panier = new Panier(panier);

        compteurCommandes++;
        this.id = compteurCommandes;
    }

    // Constructeur de copie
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

    // Retourne le nombre de commandes créées
    public static int getCompteurCommandes() {
        return compteurCommandes;
    }

    // Afficher les informations de la commande
    @Override
    public String toString() {
        return "Commande {" +
                "id=" + id +
                ", client=" + client.getNom() +
                ", total=" + panier.calculerTotal() +
                '}';
    }
}
