
import java.util.Objects;

public class Client {

    private final int id;
    private String nom;
    private String prenom;
    private String email;

    // Compteur pour donner un id différent à chaque client
    private static int compteurClients = 0;

    // Constructeur
    public Client(String nom, String prenom, String email) {

        // On vérifie les informations avant de créer le client
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);

        compteurClients++;
        this.id = compteurClients;
    }

    // Constructeur qui permet de créer une copie d'un client
    public Client(Client autre) {
        if (autre == null) {
            throw new IllegalArgumentException("Le client à copier ne peut pas être null.");
        }
        setNom(autre.nom);
        setPrenom(autre.prenom);
        setEmail(autre.email);
        compteurClients++;
        this.id = compteurClients;
    }

    // Getters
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

    // Setters : final, car ils sont appelés par le constructeur (ch. 4, section 4.4.3).
    public final void setNom(String nom) {
        if (nom != null && !nom.trim().isEmpty()) {
            this.nom = nom.trim();
        } else {
            throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        }
    }

    public final void setPrenom(String prenom) {
        if (prenom != null && !prenom.trim().isEmpty()) {
            this.prenom = prenom.trim();
        } else {
            throw new IllegalArgumentException("Le prénom ne peut pas être vide.");
        }
    }

    private final void setEmail(String email) {
        if (email != null && !email.trim().isEmpty() && email.contains("@")) {
            this.email = email.trim();
        } else {
            throw new IllegalArgumentException("Email invalide.");
        }
    }

    // Retourne le nombre de clients créés
    public static int getCompteurClients() {
        return compteurClients;
    }

    // Affiche les informations du client
    @Override
    public String toString() {
        return "Client {" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    // On considère deux clients comme identiques s'ils ont le même email
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Client autre = (Client) obj;
        return Objects.equals(email, autre.email);
    }

    // Utilise l'email comme référence pour le HashSet
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}

