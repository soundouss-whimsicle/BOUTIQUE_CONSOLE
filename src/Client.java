import java.util.Objects;

// Représente un client de la boutique.
public class Client {

    private static int compteurClients = 0;

    private final int id;
    private String nom;
    private String prenom;
    private String email;

    public Client(String nom, String prenom, String email) {
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);
        // on compte après les vérifications
        compteurClients++;
        id = compteurClients;
    }

    // la copie reçoit un nouvel id
    public Client(Client autre) {
        this(autre.nom, autre.prenom, autre.email);
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    // les setters sont final car le constructeur les appelle
    public final void setNom(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        }
        this.nom = nom.trim();
    }

    public final void setPrenom(String prenom) {
        if (prenom == null || prenom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le prénom ne peut pas être vide.");
        }
        this.prenom = prenom.trim();
    }

    // private : l'e-mail ne change plus après la création
    private void setEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("Email invalide.");
        }
        String emailNormalise = email.trim();
        int arobase = emailNormalise.indexOf("@");
        if (arobase <= 0 || arobase == emailNormalise.length() - 1) {
            throw new IllegalArgumentException("Email invalide.");
        }
        this.email = emailNormalise;
    }

    public static int getCompteurClients() {
        return compteurClients;
    }

    // même e-mail = même client
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Client autre = (Client) obj;
        return Objects.equals(email, autre.email);
    }

    // doit utiliser le même champ que equals
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return "Client n°" + id + " : " + prenom + " " + nom + " (" + email + ")";
    }
}
