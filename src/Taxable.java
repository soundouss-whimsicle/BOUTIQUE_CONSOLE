//=====================================================================
public interface Taxable {
    double TAUX_TVA = 0.20; // 20 %, implicitement public static final

    // Le seul element que la classe doit fournir
    double getPrixHT();

    default double calculerTVA() {
        return getPrixHT() * TAUX_TVA;
    }

    default double getPrixTTC() {
        return getPrixHT() + calculerTVA();
    }
}
//=====================================================================