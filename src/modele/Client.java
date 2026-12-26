package modele;

import java.util.Objects;

// Représente un client de la boutique.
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
        if (email == null) {
            throw new IllegalArgumentException("Email invalide.");
        }

        String adresse = email.trim();
        int arobase = adresse.indexOf('@');
        if (arobase <= 0 || arobase != adresse.lastIndexOf('@')
                || arobase == adresse.length() - 1) {
            throw new IllegalArgumentException("Email invalide.");
        }

        String domaine = adresse.substring(arobase + 1);
        boolean pointTrouve = false;
        boolean pointPrecedent = true;
        for (int i = 0; i < adresse.length(); i++) {
            if (Character.isWhitespace(adresse.charAt(i))) {
                throw new IllegalArgumentException("Email invalide.");
            }
        }
        for (int i = 0; i < domaine.length(); i++) {
            char caractere = domaine.charAt(i);
            if (caractere == '.') {
                if (pointPrecedent || i == domaine.length() - 1) {
                    throw new IllegalArgumentException("Email invalide.");
                }
                pointTrouve = true;
                pointPrecedent = true;
            } else {
                pointPrecedent = false;
            }
        }
        if (!pointTrouve) {
            throw new IllegalArgumentException("Email invalide.");
        }
        this.email = adresse;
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
