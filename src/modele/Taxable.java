package modele;

public interface Taxable {
    double TAUX_TVA = 0.20;

    double getPrixHT();

    default double calculerTVA() {
        return getPrixHT() * TAUX_TVA;
    }

    default double getPrixTTC() {
        return getPrixHT() + calculerTVA();
    }
}
