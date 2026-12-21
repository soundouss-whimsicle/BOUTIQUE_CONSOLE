//=====================================================================
public interface Imprimable {
    String versTexte();

    default void imprimer() {
        System.out.println("[IMPRESSION] " + versTexte());
    }
}
//=====================================================================