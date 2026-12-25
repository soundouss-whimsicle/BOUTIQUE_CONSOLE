/**
 * Capacité « être soumis à la TVA ».
 * L'interface ne connaît pas Produit : elle pourrait s'appliquer à n'importe quelle classe.
 */
// CONSIGNE (ch. 6, jour 7) : interface avec une constante (taux de TVA) et des méthodes default.
public interface Taxable {

    // Dans une interface, un attribut est implicitement public static final.
    double TAUX_TVA = 0.20; // 20 %

    // Seul élément que la classe doit fournir.
    double getPrixHT();

    // CONSIGNE (ch. 6) : méthodes default, héritées gratuitement par les classes qui implémentent l'interface.
    default double calculerTVA() {
        return getPrixHT() * TAUX_TVA;
    }

    default double getPrixTTC() {
        return getPrixHT() + calculerTVA();
    }
}
