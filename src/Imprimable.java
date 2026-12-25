/**
 * Capacité « pouvoir être imprimé sur papier ».
 */
// CONSIGNE (ch. 6, jour 7) : interface avec une méthode abstraite et une méthode default.
public interface Imprimable {

    // Le texte à imprimer : chaque classe décide de son contenu.
    String versTexte();

    // Méthode default : l'impression est écrite une seule fois pour toutes les classes.
    default void imprimer() {
        System.out.println("[IMPRESSION] " + versTexte());
    }
}
