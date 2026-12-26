package modele;

import java.util.Objects;

public class Client {
    private final int id;
    private String nom;
    private String prenom;
    private String email;

    private static int compteurClients = 0;

    public Client(String nom, String prenom, String email) {
        setNom(nom);
        setPrenom(prenom);
        setEmail(email);

        compteurClients++;
        this.id = compteurClients;
    }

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

    // l'e-mail sert a hashCode, on ne le modifie pas apres la creation
    private void setEmail(String email) {
        if (email != null && !email.trim().isEmpty() && email.contains("@")) {
            this.email = email.trim();
        } else {
            throw new IllegalArgumentException("Email invalide.");
        }
    }

    public static int getCompteurClients() {
        return compteurClients;
    }

    @Override
    public String toString() {
        return "Client {" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Client autre = (Client) obj;
        return Objects.equals(email, autre.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}
